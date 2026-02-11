package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cihb extends cayv {
    public static final eksp a = eksp.c("BugleGroupManagement");
    static final ejxr b = cdag.w(195615977, "enable_rcs_group_identifiers_telephony_batch_migration");
    public final eosc c;
    public final cigo d;
    public final eoqr e = new eoqr();
    private final eosc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cihb(eosc eoscVar, eosc eoscVar2, cigo cigoVar) {
        this.c = eoscVar;
        this.f = eoscVar2;
        this.d = cigoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("RcsGroupIdentifiersTelephonyMigrationHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cihd.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        if (!((Boolean) ((cczi) b.get()).e()).booleanValue()) {
            ((eksl) a.n().h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationHandler", "processPendingWorkItemAsync", 93, "RcsGroupIdentifiersTelephonyMigrationHandler.java")).q("Returning failed no retry in RcsGroupIdentifiersTelephonyMigrationHandler because allowswitch is disabled.");
            return eijx.e(cbcw.k());
        }
        Callable callable = new Callable() { // from class: cigz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eksp ekspVar = cihb.a;
                botb botbVarE = botm.e();
                botbVarE.A("getConversationIdsThatRequireMigration");
                botbVarE.i(new Function() { // from class: cigr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        botl botlVar = (botl) obj;
                        eksp ekspVar2 = cihb.a;
                        botlVar.j(2);
                        botlVar.b(new Function() { // from class: cigp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                eksp ekspVar3 = cihb.a;
                                botlVar2.E("");
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: cigs
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                botlVar2.G();
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: cigt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                eksp ekspVar3 = cihb.a;
                                botlVar2.D("");
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: cigu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                int iIntValue = botm.g().intValue();
                                if (iIntValue < 40050) {
                                    dqru.x("rcs_conference_uri", iIntValue);
                                }
                                botlVar2.ap(new dqpn("conversations.rcs_conference_uri", 5));
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: cigv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                eksp ekspVar3 = cihb.a;
                                botlVar2.I("");
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: cigw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                int iIntValue = botm.g().intValue();
                                if (iIntValue < 58540) {
                                    dqru.x("rcs_group_self_msisdn", iIntValue);
                                }
                                botlVar2.ap(new dqpn("conversations.rcs_group_self_msisdn", 5));
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                botbVarE.s();
                ekgb ekgbVarG = botbVarE.b().g();
                ((eksl) cihb.a.n().h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationHandler", "getConversationIdsThatRequireMigration", 168, "RcsGroupIdentifiersTelephonyMigrationHandler.java")).r("Attempting RCS group identifiers Telephony data batch migration. Conversations needed to migrate: %d", ((ekoe) ekgbVarG).c);
                return ekgbVarG;
            }
        };
        eosc eoscVar = this.f;
        return eijx.g(callable, eoscVar).h(new ejvr() { // from class: ciha
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekgb ekgbVar = (ekgb) obj;
                int i = ekgb.d;
                ekfw ekfwVar = new ekfw();
                int size = ekgbVar.size();
                for (int i2 = 0; i2 < size; i2++) {
                    final cihb cihbVar = this.a;
                    final ConversationIdType conversationIdType = (ConversationIdType) ekgbVar.get(i2);
                    ekfwVar.h(eiju.g(cihbVar.e.b(eiid.c(new eooy() { // from class: cigx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooy
                        public final ListenableFuture a() {
                            final cigo cigoVar = cihbVar.d;
                            final ConversationIdType conversationIdType2 = conversationIdType;
                            return eijx.g(new Callable() { // from class: cign
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    final cigo cigoVar2 = cigoVar;
                                    final ConversationIdType conversationIdType3 = conversationIdType2;
                                    return (Boolean) cigoVar2.f.c("RcsGroupIdentifiersTelephonyMigrationHelper#migrateRcsGroupIdentifiersFromTelephony", new ejxr() { // from class: cigm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejxr
                                        public final Object get() {
                                            final cigo cigoVar3 = cigoVar2;
                                            Function function = new Function() { // from class: cigk
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function2) {
                                                    return Function$CC.$default$andThen(this, function2);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: E */
                                                /* JADX DEBUG: Multi-variable search result rejected for r17v1, resolved type: E */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Removed duplicated region for block: B:47:0x01f8  */
                                                @Override // java.util.function.Function
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final Object apply(Object obj2) {
                                                    ciuu ciuuVarA;
                                                    char c;
                                                    boolean z;
                                                    String str;
                                                    bojh bojhVar = (bojh) obj2;
                                                    boolean z2 = true;
                                                    if (bojhVar.k() != 2) {
                                                        ekrw ekrwVarN = cigo.a.n();
                                                        ekrwVarN.X(cqnc.r, bojhVar.C().toString());
                                                        ((eksl) ekrwVarN.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "migrateRcsGroupIdentifiersFromTelephony", 132, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("Conversation is not a RCS group. Skipping Telephony RCS group identifiers migration.");
                                                    } else {
                                                        int i3 = ekgb.d;
                                                        ekfw ekfwVar2 = new ekfw();
                                                        if (ejwk.c(bojhVar.ae())) {
                                                            ekrw ekrwVarN2 = cigo.a.n();
                                                            ekrwVarN2.X(cqnc.r, bojhVar.C().toString());
                                                            ((eksl) ekrwVarN2.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersThatNeedMigration", 210, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("RCS group ID is null/empty and needs data migration.");
                                                            ekfwVar2.h(emfl.RCS_GROUP_ID);
                                                        }
                                                        if (ejwk.c(bojhVar.ad())) {
                                                            ekrw ekrwVarN3 = cigo.a.n();
                                                            ekrwVarN3.X(cqnc.r, bojhVar.C().toString());
                                                            ((eksl) ekrwVarN3.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersThatNeedMigration", 218, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("RCS conference URI is null/empty and needs data migration.");
                                                            ekfwVar2.h(emfl.RCS_CONFERENCE_URI);
                                                        }
                                                        if (ejwk.c(bojhVar.af())) {
                                                            ekrw ekrwVarN4 = cigo.a.n();
                                                            ekrwVarN4.X(cqnc.r, bojhVar.C().toString());
                                                            ((eksl) ekrwVarN4.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersThatNeedMigration", 226, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("RCS group self MSISDN is null/empty and needs data migration.");
                                                            ekfwVar2.h(emfl.RCS_GROUP_SELF_MSISDN);
                                                        }
                                                        ekgb ekgbVarG = ekfwVar2.g();
                                                        if (!ekgbVarG.isEmpty()) {
                                                            final emfg emfgVar = (emfg) emfp.a.createBuilder();
                                                            emfgVar.copyOnWrite();
                                                            emfp emfpVar = (emfp) emfgVar.instance;
                                                            evsx evsxVar = emfpVar.d;
                                                            if (!evsxVar.c()) {
                                                                emfpVar.d = evsn.mutableCopy(evsxVar);
                                                            }
                                                            ekqh it = ekgbVarG.iterator();
                                                            while (it.hasNext()) {
                                                                emfpVar.d.h(((emfl) it.next()).e);
                                                            }
                                                            cigo cigoVar4 = cigoVar3;
                                                            emfgVar.copyOnWrite();
                                                            emfp emfpVar2 = (emfp) emfgVar.instance;
                                                            emfpVar2.c = 1;
                                                            emfpVar2.b |= 1;
                                                            eksp ekspVar = cigo.a;
                                                            ekrw ekrwVarN5 = ekspVar.n();
                                                            ekrz ekrzVar = cqnc.r;
                                                            ekrwVarN5.X(ekrzVar, bojhVar.C().toString());
                                                            ((eksl) ekrwVarN5.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "migrateRcsGroupIdentifiersFromTelephony", 158, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).t("Conversation requires RCS group identifiers Telephony migration. Identifier[s] needed to migrate: %s", ekgbVarG);
                                                            emfl emflVar = emfl.RCS_GROUP_ID;
                                                            if (ekgbVarG.contains(emflVar) || ekgbVarG.contains(emfl.RCS_GROUP_SELF_MSISDN)) {
                                                                ciuuVarA = cigoVar4.e.a(bojhVar.N());
                                                                Optional optional = ((ciup) ciuuVarA).b;
                                                                if (optional.isPresent()) {
                                                                    emfo emfoVar = (emfo) new cigi().fM(optional.get());
                                                                    emfgVar.copyOnWrite();
                                                                    emfp emfpVar3 = (emfp) emfgVar.instance;
                                                                    emfpVar3.g = emfoVar.f;
                                                                    emfpVar3.b |= 2;
                                                                }
                                                            } else {
                                                                ciuuVarA = null;
                                                            }
                                                            ekfw ekfwVar3 = new ekfw();
                                                            String[] strArr = botm.a;
                                                            bote boteVar = new bote();
                                                            boteVar.ap("getRcsGroupIdentifiersValidForDatabaseUpdate");
                                                            ekqh it2 = ekgbVarG.iterator();
                                                            while (it2.hasNext()) {
                                                                emfl emflVar2 = (emfl) it2.next();
                                                                int iOrdinal = emflVar2.ordinal();
                                                                bojh bojhVar2 = bojhVar;
                                                                if (iOrdinal == z2) {
                                                                    c = 2;
                                                                    if (ciuuVarA != null) {
                                                                        Optional optional2 = ((ciup) ciuuVarA).a;
                                                                        if (!optional2.isEmpty()) {
                                                                            boteVar.Q(((ciun) optional2.get()).c);
                                                                            ekfwVar3.h(emflVar);
                                                                            z = true;
                                                                        }
                                                                    }
                                                                    emfgVar.a(emflVar);
                                                                    emfgVar.copyOnWrite();
                                                                    emfp emfpVar4 = (emfp) emfgVar.instance;
                                                                    emfpVar4.h = 1;
                                                                    emfpVar4.b |= 4;
                                                                    z = false;
                                                                    ekrw ekrwVarN6 = ekspVar.n();
                                                                    ekrwVarN6.X(ekrzVar, bojhVar2.C().toString());
                                                                    ((eksl) ekrwVarN6.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersValidForDatabaseUpdate", 281, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).E("RCS group identifier: %s valid for a database update: %b.", emflVar2.name(), z);
                                                                    emflVar = emflVar;
                                                                    bojhVar = bojhVar2;
                                                                    z2 = true;
                                                                } else if (iOrdinal == 2) {
                                                                    ConversationIdType conversationIdTypeC = bojhVar2.C();
                                                                    MessageCoreData messageCoreDataO = ((baxe) cigoVar4.c.b()).o(conversationIdTypeC);
                                                                    if (messageCoreDataO == null) {
                                                                        eksl ekslVar = (eksl) ekspVar.j();
                                                                        ekslVar.X(ekrzVar, conversationIdTypeC.toString());
                                                                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsConferenceUriFromLatestMessage", 367, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("Failed to get RCS conference URI from latest message in Telephony. Could not find latest message in Bugle DB.");
                                                                        emfgVar.copyOnWrite();
                                                                        emfp emfpVar5 = (emfp) emfgVar.instance;
                                                                        emfpVar5.j = 1;
                                                                        emfpVar5.b |= 16;
                                                                        str = null;
                                                                        c = 2;
                                                                    } else {
                                                                        Uri uriU = messageCoreDataO.u();
                                                                        if (uriU == null) {
                                                                            eksl ekslVar2 = (eksl) ekspVar.j();
                                                                            ekslVar2.X(ekrzVar, conversationIdTypeC.toString());
                                                                            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsConferenceUriFromLatestMessage", 380, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("Failed to get RCS conference URI from latest message in Telephony. Latest message does not contain a valid SMS message URI.");
                                                                            emfgVar.copyOnWrite();
                                                                            emfp emfpVar6 = (emfp) emfgVar.instance;
                                                                            emfpVar6.j = 2;
                                                                            emfpVar6.b |= 16;
                                                                            c = 2;
                                                                        } else {
                                                                            c = 2;
                                                                            cmny cmnyVarT = cigoVar4.d.t(uriU);
                                                                            if (cmnyVarT == null) {
                                                                                eksl ekslVar3 = (eksl) ekspVar.j();
                                                                                ekslVar3.X(ekrzVar, conversationIdTypeC.toString());
                                                                                ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsConferenceUriFromLatestMessage", 393, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("Failed to get RCS conference URI from latest message in Telephony. Telephony returned null MMS message.");
                                                                                emfgVar.copyOnWrite();
                                                                                emfp emfpVar7 = (emfp) emfgVar.instance;
                                                                                emfpVar7.j = 3;
                                                                                emfpVar7.b |= 16;
                                                                            } else if (ejwk.c(cmnyVarT.o)) {
                                                                                eksl ekslVar4 = (eksl) ekspVar.j();
                                                                                ekslVar4.X(ekrzVar, conversationIdTypeC.toString());
                                                                                ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsConferenceUriFromLatestMessage", 405, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("RCS conference URI is null in the latest message's transaction ID field.");
                                                                                emfgVar.copyOnWrite();
                                                                                emfp emfpVar8 = (emfp) emfgVar.instance;
                                                                                emfpVar8.j = 4;
                                                                                emfpVar8.b |= 16;
                                                                            } else {
                                                                                str = cmnyVarT.o;
                                                                            }
                                                                        }
                                                                        str = null;
                                                                    }
                                                                    if (ejwk.c(str)) {
                                                                        emfgVar.a(emfl.RCS_CONFERENCE_URI);
                                                                        z = false;
                                                                    } else {
                                                                        boteVar.N(str);
                                                                        ekfwVar3.h(emfl.RCS_CONFERENCE_URI);
                                                                        z = true;
                                                                    }
                                                                } else {
                                                                    if (iOrdinal != 3) {
                                                                        throw new IllegalStateException(String.format("Unknown RcsGroupIdentifier (%s) when queuing database updates during RCS group identifiers Telephony data migration.", emflVar2.name()));
                                                                    }
                                                                    if (ciuuVarA != null) {
                                                                        Optional optional3 = ((ciup) ciuuVarA).a;
                                                                        if (optional3.isEmpty()) {
                                                                            emfgVar.a(emfl.RCS_GROUP_SELF_MSISDN);
                                                                            emfgVar.copyOnWrite();
                                                                            emfp emfpVar9 = (emfp) emfgVar.instance;
                                                                            emfpVar9.i = 1;
                                                                            emfpVar9.b |= 8;
                                                                            z = false;
                                                                        } else {
                                                                            boteVar.S(((ciun) optional3.get()).b);
                                                                            ekfwVar3.h(emfl.RCS_GROUP_SELF_MSISDN);
                                                                            z = true;
                                                                        }
                                                                        c = 2;
                                                                    }
                                                                    ekrw ekrwVarN62 = ekspVar.n();
                                                                    ekrwVarN62.X(ekrzVar, bojhVar2.C().toString());
                                                                    ((eksl) ekrwVarN62.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersValidForDatabaseUpdate", 281, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).E("RCS group identifier: %s valid for a database update: %b.", emflVar2.name(), z);
                                                                    emflVar = emflVar;
                                                                    bojhVar = bojhVar2;
                                                                    z2 = true;
                                                                }
                                                                ekrw ekrwVarN622 = ekspVar.n();
                                                                ekrwVarN622.X(ekrzVar, bojhVar2.C().toString());
                                                                ((eksl) ekrwVarN622.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersValidForDatabaseUpdate", 281, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).E("RCS group identifier: %s valid for a database update: %b.", emflVar2.name(), z);
                                                                emflVar = emflVar;
                                                                bojhVar = bojhVar2;
                                                                z2 = true;
                                                            }
                                                            bojh bojhVar3 = bojhVar;
                                                            final ekgb ekgbVarG2 = ekfwVar3.g();
                                                            if (!ekgbVarG2.isEmpty() && !boteVar.f(bojhVar3.C())) {
                                                                eksl ekslVar5 = (eksl) ekspVar.j();
                                                                ekslVar5.X(ekrzVar, bojhVar3.C().toString());
                                                                ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "getRcsGroupIdentifiersValidForDatabaseUpdate", 298, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("Failed to update database rows during RCS group identifiers Telephony migration.");
                                                            }
                                                            z2 = !ekgbVarG2.isEmpty() && ((Boolean) botm.k(bojhVar3.C(), new Function() { // from class: cigj
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function2) {
                                                                    return Function$CC.$default$andThen(this, function2);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: E */
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj3) {
                                                                    bojh bojhVar4 = (bojh) obj3;
                                                                    eksp ekspVar2 = cigo.a;
                                                                    ekqh it3 = ((ekgb) ekgbVarG2).iterator();
                                                                    boolean z3 = true;
                                                                    while (it3.hasNext()) {
                                                                        emfg emfgVar2 = emfgVar;
                                                                        emfl emflVar3 = (emfl) it3.next();
                                                                        int iOrdinal2 = emflVar3.ordinal();
                                                                        boolean z4 = false;
                                                                        if (iOrdinal2 != 1) {
                                                                            if (iOrdinal2 != 2) {
                                                                                if (iOrdinal2 != 3) {
                                                                                    throw new IllegalStateException(String.format("Unknown RcsGroupIdentifier (%s) when checking is RCS group identifiers Telephony data migration successful.", emflVar3.name()));
                                                                                }
                                                                                if (ejwk.c(bojhVar4.af())) {
                                                                                    emfgVar2.a(emfl.RCS_GROUP_SELF_MSISDN);
                                                                                    emfgVar2.copyOnWrite();
                                                                                    emfp emfpVar10 = (emfp) emfgVar2.instance;
                                                                                    emfp emfpVar11 = emfp.a;
                                                                                    emfpVar10.i = 2;
                                                                                    emfpVar10.b |= 8;
                                                                                } else {
                                                                                    emfgVar2.b(emfl.RCS_GROUP_SELF_MSISDN);
                                                                                    z4 = true;
                                                                                }
                                                                            } else if (ejwk.c(bojhVar4.ad())) {
                                                                                emfgVar2.a(emfl.RCS_CONFERENCE_URI);
                                                                                emfgVar2.copyOnWrite();
                                                                                emfp emfpVar12 = (emfp) emfgVar2.instance;
                                                                                emfp emfpVar13 = emfp.a;
                                                                                emfpVar12.j = 5;
                                                                                emfpVar12.b |= 16;
                                                                            } else {
                                                                                emfgVar2.b(emfl.RCS_CONFERENCE_URI);
                                                                                z4 = true;
                                                                            }
                                                                        } else if (ejwk.c(bojhVar4.ae())) {
                                                                            emfgVar2.a(emfl.RCS_GROUP_ID);
                                                                            emfgVar2.copyOnWrite();
                                                                            emfp emfpVar14 = (emfp) emfgVar2.instance;
                                                                            emfp emfpVar15 = emfp.a;
                                                                            emfpVar14.h = 2;
                                                                            emfpVar14.b |= 4;
                                                                        } else {
                                                                            emfgVar2.b(emfl.RCS_GROUP_ID);
                                                                            z4 = true;
                                                                        }
                                                                        eksl ekslVar6 = (eksl) cigo.a.j();
                                                                        ekslVar6.X(cqnc.r, bojhVar4.C().toString());
                                                                        ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "isRcsGroupIdentifierValidAfterDatabaseUpdate", 459, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).E("RCS group identifier: %s valid after migration: %b.", emflVar3.name(), z4);
                                                                        z3 &= z4;
                                                                    }
                                                                    return Boolean.valueOf(z3);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function2) {
                                                                    return Function$CC.$default$compose(this, function2);
                                                                }
                                                            })).booleanValue() && ekgbVarG2.containsAll(ekgbVarG);
                                                            return Boolean.valueOf(z2);
                                                        }
                                                        ekrw ekrwVarN7 = cigo.a.n();
                                                        ekrwVarN7.X(cqnc.r, bojhVar.C().toString());
                                                        ((eksl) ekrwVarN7.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "migrateRcsGroupIdentifiersFromTelephony", 144, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("Conversation RCS group identifiers are all valid. No need for Telephony data migration.");
                                                    }
                                                    return Boolean.valueOf(z2);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function2) {
                                                    return Function$CC.$default$compose(this, function2);
                                                }
                                            };
                                            final ConversationIdType conversationIdType4 = conversationIdType3;
                                            return (Boolean) botm.i(conversationIdType4, function, new Supplier() { // from class: cigl
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Supplier
                                                public final Object get() {
                                                    eksl ekslVar = (eksl) cigo.a.j();
                                                    ekslVar.X(cqnc.r, conversationIdType4.toString());
                                                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationActuator", "migrateRcsGroupIdentifiersFromTelephony", 116, "RcsGroupIdentifiersTelephonyMigrationActuator.java")).q("No conversation data found while attempting to migrate RCS group identifiers from Telephony.");
                                                    return false;
                                                }
                                            });
                                        }
                                    });
                                }
                            }, cigoVar.b);
                        }
                    }), cihbVar.c)));
                }
                return ekfwVar.g();
            }
        }, this.c).i(new eooz() { // from class: cigq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final ekgb ekgbVar = (ekgb) obj;
                return eijx.j(ekgbVar).a(new Callable() { // from class: cigy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        eksp ekspVar = cihb.a;
                        ekgb ekgbVar2 = ekgbVar;
                        int size = ekgbVar2.size();
                        int i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            if (!((Boolean) eork.q((eiju) ekgbVar2.get(i2))).booleanValue()) {
                                i++;
                            }
                        }
                        ((eksl) cihb.a.n().h("com/google/android/apps/messaging/shared/rcs/groups/datamigration/RcsGroupIdentifiersTelephonyMigrationHandler", "processPendingWorkItemAsync", 131, "RcsGroupIdentifiersTelephonyMigrationHandler.java")).I("Finished RCS group identifiers Telephony data batch migration. Migration attempted count: %d. Success count: %d. Failed count: %d", Integer.valueOf(ekgbVar2.size()), Integer.valueOf(ekgbVar2.size() - i), Integer.valueOf(i));
                        return i == 0 ? cbcw.i() : cbcw.k();
                    }
                }, this.a.c);
            }
        }, eoscVar);
    }
}
