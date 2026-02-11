package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atue implements atru {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor");
    public final fcsu b;
    public final fcsu c;
    public final dqsn d;
    public final bxlc e;
    public final ains f;
    public final atrt g;
    public final cmqj h;
    public final ciuv i;
    public final Context j;
    private final fcsu k;
    private final fcsu l;
    private final attm m;
    private final bbdl n;
    private final bxkp o;
    private final cogw p;
    private final eosc q;
    private final ardl r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atue(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, dqsn dqsnVar, fcsu fcsuVar4, attm attmVar, bbdl bbdlVar, bxkp bxkpVar, cogw cogwVar, bxlc bxlcVar, eosc eoscVar, ains ainsVar, atrt atrtVar, cmqj cmqjVar, ciuv ciuvVar, Context context, ardl ardlVar) {
        this.k = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = dqsnVar;
        this.l = fcsuVar4;
        this.m = attmVar;
        this.n = bbdlVar;
        this.o = bxkpVar;
        this.p = cogwVar;
        this.e = bxlcVar;
        this.q = eoscVar;
        this.f = ainsVar;
        this.g = atrtVar;
        this.h = cmqjVar;
        this.i = ciuvVar;
        this.j = context;
        this.r = ardlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final axcy e(atrj atrjVar, auer auerVar) {
        if (!auerVar.f.isEmpty()) {
            Optional optionalFilter = Optional.of(auerVar.f).map(new Function() { // from class: attz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return aofa.c((String) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).filter(new Predicate() { // from class: atua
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
                public final boolean test(Object obj) {
                    return Objects.nonNull((SelfIdentityId) obj);
                }
            });
            final bbdl bbdlVar = this.n;
            bbdlVar.getClass();
            Optional map = optionalFilter.map(new Function() { // from class: atub
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return bbdlVar.e((SelfIdentityId) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            if (map.isPresent()) {
                return (axcy) map.get();
            }
        }
        axcy axcyVarE = this.n.e(atrjVar.b());
        axcyVarE.getClass();
        return axcyVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atru
    public final eiju a(final ConversationIdType conversationIdType, auey aueyVar) {
        final auer auerVar = aueyVar.i;
        if (auerVar == null) {
            auerVar = auer.a;
        }
        return this.m.h(conversationIdType).h(new ejvr() { // from class: atty
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                final atrj atrjVar = (atrj) obj;
                final auer auerVar2 = auerVar;
                aueq aueqVarB = aueq.b(auerVar2.c);
                ConversationIdType conversationIdType2 = conversationIdType;
                if (aueqVarB == null) {
                    aueqVarB = aueq.UNKNOWN_STATE;
                }
                final atue atueVar = this.a;
                if (aueqVarB == aueq.KICKED_OUT) {
                    aubq aubqVar = aubq.a;
                    aufb aufbVar = auerVar2.d;
                    if (aufbVar == null) {
                        aufbVar = aufb.a;
                    }
                    atrt atrtVar = atueVar.g;
                    aubq aubqVar2 = aufbVar.c;
                    if (aubqVar2 == null) {
                        aubqVar2 = aubqVar;
                    }
                    if (!aubqVar.equals(aubqVar2)) {
                        aubq aubqVarC = atrjVar.c();
                        aufb aufbVar2 = auerVar2.d;
                        if (aufbVar2 == null) {
                            aufbVar2 = aufb.a;
                        }
                        aubq aubqVar3 = aufbVar2.c;
                        if (aubqVar3 != null) {
                            aubqVar = aubqVar3;
                        }
                        if (aubqVarC.equals(aubqVar)) {
                            atrtVar.a.b(atrjVar.o(), 4);
                        } else {
                            atrtVar.a.b(atrjVar.o(), 3);
                        }
                    }
                }
                aubq aubqVar4 = auerVar2.e;
                if (aubqVar4 == null) {
                    aubqVar4 = aubq.a;
                }
                if (!aubqVar4.d.isEmpty()) {
                    aubq aubqVar5 = auerVar2.e;
                    if (aubqVar5 == null) {
                        aubqVar5 = aubq.a;
                    }
                    String[] strArr = botm.a;
                    bote boteVar = new bote();
                    boteVar.ap("updateRcsGroupSelfMsisdnColumn");
                    boteVar.S(aubqVar5.d);
                    boteVar.f(atrjVar.f());
                    cmqj cmqjVar = atueVar.h;
                    String strD = cmqjVar.D(atrjVar.i());
                    if (strD == null) {
                        ekrw ekrwVarJ = atue.a.j();
                        ekrwVarJ.X(eksq.a, "BugleGroupManagement");
                        ekrd ekrdVar = (ekrd) ekrwVarJ;
                        ekrdVar.X(cqnc.s, atrjVar.f());
                        ekrdVar.X(cqnc.N, atrjVar.o());
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "updateTelephonyCanonicalAddress", 197, "SelfMembershipGroupMetadataProcessor.java")).q("Skipping group canonical address changed because thread not found");
                    } else {
                        int iC = cmqjVar.c(atueVar.j.getContentResolver(), strD, atueVar.i.a(aubqVar5.d, atrjVar.o(), atrjVar.g().equals(bvdp.NAME_IS_AUTOMATIC) ? "" : atrjVar.m()));
                        ekrw ekrwVarH = atue.a.h();
                        ekrwVarH.X(eksq.a, "BugleGroupManagement");
                        ekrd ekrdVar2 = (ekrd) ekrwVarH;
                        ekrdVar2.X(cqnc.s, atrjVar.f());
                        ekrdVar2.X(cqnc.N, atrjVar.o());
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "updateTelephonyCanonicalAddress", 215, "SelfMembershipGroupMetadataProcessor.java")).r("%s canonical address changed because of self change in group", iC);
                    }
                }
                aueq aueqVarB2 = aueq.b(auerVar2.c);
                if (aueqVarB2 == null) {
                    aueqVarB2 = aueq.UNKNOWN_STATE;
                }
                int iOrdinal = aueqVarB2.ordinal();
                if (iOrdinal != 1) {
                    if ((iOrdinal == 2 || iOrdinal == 3) && atrjVar.a() != 2) {
                        ekrw ekrwVarE = atue.a.e();
                        ekrwVarE.X(eksq.a, "BugleGroupManagement");
                        ekrd ekrdVar3 = (ekrd) ekrwVarE;
                        ekrdVar3.X(cqnc.s, atrjVar.f());
                        ekrdVar3.X(cqnc.N, atrjVar.o());
                        ekrdVar3.X(cqnc.K, bvdh.a(atrjVar.a()));
                        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "processSelfLeftGroup", 296, "SelfMembershipGroupMetadataProcessor.java")).q("Self left the group");
                        final ParticipantsTable.BindData bindDataB = atueVar.b(atrjVar, auerVar2);
                        atueVar.d.d("SelfMembershipGroupMetadataProcessor#processSelfRejoinedGroup", new Runnable() { // from class: attw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                atue atueVar2 = atueVar;
                                atrj atrjVar2 = atrjVar;
                                auer auerVar3 = auerVar2;
                                if (atueVar2.d(atrjVar2, auerVar3) && atueVar2.c(atrjVar2, auerVar3, bindDataB).isEmpty()) {
                                    ekrw ekrwVarJ2 = atue.a.j();
                                    ekrwVarJ2.X(eksq.a, "BugleGroupManagement");
                                    ekrd ekrdVar4 = (ekrd) ekrwVarJ2;
                                    ekrdVar4.X(cqnc.s, atrjVar2.f());
                                    ekrdVar4.X(cqnc.N, atrjVar2.o());
                                    ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "processSelfLeftGroup", 310, "SelfMembershipGroupMetadataProcessor.java")).q("Failed to insert tombstones for self left the group");
                                }
                                if (auerVar3.f.isEmpty()) {
                                    ((bakt) atueVar2.b.b()).N(atrjVar2.f());
                                }
                            }
                        });
                        atueVar.e.d(atrjVar.f());
                    }
                } else if (atrjVar.a() != 0 && atrjVar.a() != 1) {
                    ekrw ekrwVarE2 = atue.a.e();
                    ekrwVarE2.X(eksq.a, "BugleGroupManagement");
                    ekrd ekrdVar4 = (ekrd) ekrwVarE2;
                    ekrdVar4.X(cqnc.s, atrjVar.f());
                    ekrdVar4.X(cqnc.N, atrjVar.o());
                    ekrdVar4.X(cqnc.K, bvdh.a(atrjVar.a()));
                    ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "processSelfRejoinedGroup", 232, "SelfMembershipGroupMetadataProcessor.java")).q("Self rejoined the group");
                    final ParticipantsTable.BindData bindDataB2 = atueVar.b(atrjVar, auerVar2);
                    atueVar.d.d("SelfMembershipGroupMetadataProcessor#processSelfRejoinedGroup", new Runnable() { // from class: attx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            atue atueVar2 = atueVar;
                            atrj atrjVar2 = atrjVar;
                            Optional optionalEmpty = Optional.empty();
                            if (atrjVar2.a() == 2) {
                                auer auerVar3 = auerVar2;
                                if (atueVar2.d(atrjVar2, auerVar3)) {
                                    optionalEmpty = atueVar2.c(atrjVar2, auerVar3, bindDataB2);
                                    if (optionalEmpty.isEmpty()) {
                                        ekrw ekrwVarJ2 = atue.a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleGroupManagement");
                                        ekrd ekrdVar5 = (ekrd) ekrwVarJ2;
                                        ekrdVar5.X(cqnc.s, atrjVar2.f());
                                        ekrdVar5.X(cqnc.N, atrjVar2.o());
                                        ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "processSelfRejoinedGroup", 247, "SelfMembershipGroupMetadataProcessor.java")).q("Failed to insert tombstones for self rejoined the group");
                                    }
                                }
                            }
                            ((baqi) atueVar2.c.b()).f(atrjVar2.f(), (MessageIdType) optionalEmpty.map(new Function() { // from class: atuc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    return ((MessageCoreData) obj2).C();
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse(bary.a), (Long) optionalEmpty.map(new Function() { // from class: atud
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    return Long.valueOf(((MessageCoreData) obj2).o());
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse(null), bvdk.UNARCHIVED, -1L, 0);
                        }
                    });
                    bxlc bxlcVar = atueVar.e;
                    bxlcVar.c();
                    bxlcVar.d(atrjVar.f());
                    if (atrjVar.a() == 4) {
                        atueVar.f.c("Bugle.Rcs.Groups.Recovery.ConversationRecoveredFromTelephony.Enabled.Counts");
                    } else if (atrjVar.a() == 7) {
                        atueVar.f.c("Bugle.Rcs.Groups.Recovery.ConversationDowngradedFromChatApiToVanillaRcs.Enabled.Counts");
                    }
                }
                eieu eieuVarK = eiiy.k("SelfMembershipGroupMetadataProcessor::process_dsdrGroupsFlag");
                try {
                    if (!auerVar2.f.isEmpty()) {
                        ((bakt) atueVar.b.b()).ak(conversationIdType2, aofa.b(auerVar2.f));
                    }
                    cbcw cbcwVarI = cbcw.i();
                    eieuVarK.close();
                    return cbcwVarI;
                } finally {
                }
            }
        }, this.q);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData b(atrj atrjVar, auer auerVar) {
        axcy axcyVarE = e(atrjVar, auerVar);
        aubq aubqVar = aubq.a;
        aufb aufbVar = auerVar.d;
        if (aufbVar == null) {
            aufbVar = aufb.a;
        }
        aubq aubqVar2 = aufbVar.c;
        if (aubqVar2 == null) {
            aubqVar2 = aubqVar;
        }
        if (!aubqVar.equals(aubqVar2)) {
            aubq aubqVarC = atrjVar.c();
            aufb aufbVar2 = auerVar.d;
            if (aufbVar2 == null) {
                aufbVar2 = aufb.a;
            }
            aubq aubqVar3 = aufbVar2.c;
            if (aubqVar3 == null) {
                aubqVar3 = aubqVar;
            }
            if (!aubqVarC.equals(aubqVar3)) {
                aufb aufbVar3 = auerVar.d;
                if (aufbVar3 == null) {
                    aufbVar3 = aufb.a;
                }
                aubq aubqVar4 = aufbVar3.c;
                if (aubqVar4 != null) {
                    aubqVar = aubqVar4;
                }
                brvp brvpVarF = bbbd.f(aubqVar.d);
                brvpVarF.v(((bbca) this.k.b()).j(brvpVarF));
                this.o.e(brvpVarF, 3);
                return brvpVarF.a();
            }
        }
        return axcyVarE.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional c(atrj atrjVar, auer auerVar, ParticipantsTable.BindData bindData) {
        axcy axcyVarE = e(atrjVar, auerVar);
        aueq aueqVarB = aueq.b(auerVar.c);
        if (aueqVarB == null) {
            aueqVarB = aueq.UNKNOWN_STATE;
        }
        int iOrdinal = aueqVarB.ordinal();
        return Optional.ofNullable(((byeb) this.l.b()).l(Optional.empty(), atrjVar.f(), axcyVarE, bindData, ekgb.r(axcyVarE.a()), iOrdinal != 1 ? iOrdinal != 2 ? 220 : BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED : BasePaymentResult.ERROR_REQUEST_FAILED, this.p.f().toEpochMilli(), -1L, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(atrj atrjVar, auer auerVar) {
        if (!this.r.a()) {
            return true;
        }
        aueq aueqVarB = aueq.b(auerVar.c);
        if (aueqVarB == null) {
            aueqVarB = aueq.UNKNOWN_STATE;
        }
        if (!aueqVarB.equals(aueq.KICKED_OUT)) {
            aueq aueqVarB2 = aueq.b(auerVar.c);
            if (aueqVarB2 == null) {
                aueqVarB2 = aueq.UNKNOWN_STATE;
            }
            if (!aueqVarB2.equals(aueq.MEMBERSHIP_CONFIRMED)) {
                return true;
            }
        }
        aufb aufbVar = auerVar.d;
        if (aufbVar == null) {
            aufbVar = aufb.a;
        }
        if (!aufbVar.equals(aufb.a)) {
            return true;
        }
        if (!atrjVar.j().isEmpty() && atrjVar.a() != 4) {
            return true;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGroupManagement");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.s, atrjVar.f());
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/SelfMembershipGroupMetadataProcessor", "shouldInsertTombstone", 344, "SelfMembershipGroupMetadataProcessor.java")).q("Skipping inserting tombstone for out-of-sync state.");
        return false;
    }
}
