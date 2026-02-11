package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvvn implements bvva {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl");
    private static final ekrz k = new ekrz("e2ee_update_reason", bwvi.class, false, false);
    public final fdjx b;
    public final fcyh c;
    public final fcsu d;
    public final fcsu e;
    public final aubq f;
    public final ConversationIdType g;
    public final bagx h;
    public final bade i;
    public final AtomicReference j;
    private final cogw l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final bvus r;
    private final fcsu s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvvn(cogw cogwVar, fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, bvus bvusVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, aubq aubqVar, ConversationIdType conversationIdType) {
        cogwVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        bvusVar.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        aubqVar.getClass();
        conversationIdType.getClass();
        this.l = cogwVar;
        this.b = fdjxVar;
        this.c = fcyhVar;
        this.m = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.n = fcsuVar4;
        this.o = fcsuVar5;
        this.p = fcsuVar6;
        this.q = fcsuVar7;
        this.r = bvusVar;
        this.s = fcsuVar10;
        this.f = aubqVar;
        this.g = conversationIdType;
        this.h = ((bagy) fcsuVar8.b()).a(aubqVar, conversationIdType);
        this.i = ((badf) fcsuVar9.b()).a(aubqVar);
        this.j = new AtomicReference();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    private final Object k(aubq aubqVar, bkvw bkvwVar, fcxy fcxyVar) throws Throwable {
        String strH;
        if (!bkvwVar.j() || (strH = bkvwVar.h()) == null) {
            Object objJ = j(bwvi.DOWNGRADE_REMOTE_REGISTRATION_MISSING, fcxyVar);
            if (objJ == fcyl.a) {
                return objJ;
            }
        } else {
            ekhy ekhyVar = new ekhy();
            ekhyVar.b(aubqVar, strH);
            ekib ekibVarA = ekhyVar.a();
            ekibVarA.getClass();
            Object objH = h(ekibVarA, fcxyVar);
            if (objH == fcyl.a) {
                return objH;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(int i, ConversationIdType conversationIdType) {
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
        ((ekrd) d((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "startTimerForRemoteInstanceProcessing", 531, "ConversationE2eeStatusImpl.kt")).r("starting etouffee action timer, remoteInstancesToDownload: %d", i);
        this.j.set(((aipo) this.o.b()).j(i, conversationIdType.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvva
    public final eiju a() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new bvvm(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvva
    public final eiju b(ekgb ekgbVar) {
        ekgbVar.getClass();
        if (((bvur) this.e.b()).h() && !ekgbVar.isEmpty()) {
            this.r.f(ekgbVar, this.g);
        }
        return a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekib c(final Set set) {
        final ekhy ekhyVar = new ekhy();
        if (set.isEmpty()) {
            return null;
        }
        final ekgp ekgpVar = (ekgp) Collection.EL.stream(set).collect(ekcv.a(new celm(), Function$CC.identity()));
        final HashSet hashSet = new HashSet();
        bkwz bkwzVarA = bkxc.a();
        bkwzVarA.A("RemoteInstanceDatabaseOperations#verifyAllParticipantsSupportGroupE2eeAndSetDevicesForScytaleSetupChatEndpoint");
        bkwzVarA.c(new Function() { // from class: celk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bkxb bkxbVar = (bkxb) obj;
                bkxbVar.c((Iterable) Collection.EL.stream(set).map(new celm()).collect(ekcv.b));
                return bkxbVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bkwzVarA.b().E().forEach(new Consumer() { // from class: cell
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                bkvw bkvwVar = (bkvw) obj;
                aubq aubqVar = (aubq) ekgpVar.get(bkvwVar.g());
                if (bkvwVar.k() && bkvwVar.j() && aubqVar != null) {
                    ekhy ekhyVar2 = ekhyVar;
                    hashSet.add(aubqVar);
                    ekhyVar2.b(aubqVar, bkvwVar.h());
                } else {
                    cqbd cqbdVarC = celq.a.c();
                    cqbdVarC.I("No group encryption support for at least one participant.");
                    cqbdVarC.M("participant", bkvwVar.g());
                    cqbdVarC.r();
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        if (hashSet.equals(set)) {
            return ekhyVar.a();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekrd d(ekrd ekrdVar) {
        ekrdVar.X(cqnc.I, this.f.d);
        ekrdVar.X(cqnc.s, this.g);
        return ekrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        if (k(r9, r10, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d4, code lost:
    
        if (j(r9, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(aubq aubqVar, elyd elydVar, fcxy fcxyVar) throws Throwable {
        bvvf bvvfVar;
        if (fcxyVar instanceof bvvf) {
            bvvfVar = (bvvf) fcxyVar;
            int i = bvvfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvvfVar.c = i - Integer.MIN_VALUE;
            } else {
                bvvfVar = new bvvf(this, fcxyVar);
            }
        }
        Object objA = bvvfVar.a;
        Object obj = fcyl.a;
        int i2 = bvvfVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            l(1, this.g);
            bagx bagxVar = this.h;
            ekph ekphVar = new ekph(aubqVar);
            bvvfVar.d = aubqVar;
            bvvfVar.c = 1;
            objA = bagxVar.a(ekphVar, elydVar, bvvfVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objA);
                return fctx.a;
            }
            if (i2 != 3 && i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        aubqVar = bvvfVar.d;
        fctl.b(objA);
        if (fdbq.f((qap) objA, new qam())) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) d((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "downloadAndProcessRemoteInstanceData", 286, "ConversationE2eeStatusImpl.kt")).q("Failure when downloading fresh remote instance data, using existing instead");
        }
        bkvw bkvwVarA = bvvd.a(aubqVar);
        if (bkvwVarA != null) {
            bvvfVar.d = null;
            bvvfVar.c = 3;
        } else {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) d((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "downloadAndProcessRemoteInstanceData", 298, "ConversationE2eeStatusImpl.kt")).q("No remote registrations, taking down encryption");
            bwvi bwviVar = bwvi.DOWNGRADE_REMOTE_REGISTRATION_MISSING;
            bvvfVar.d = null;
            bvvfVar.c = 4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f2, code lost:
    
        if (e(r14, r2, r0) == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0141, code lost:
    
        if (e(r14, r2, r0) == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0178, code lost:
    
        if (k(r14, r2, r0) == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0185, code lost:
    
        if (j(r14, r0) == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0265, code lost:
    
        if (r14 == r1) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        bvvg bvvgVar;
        bacx bacxVar;
        Object objJ;
        if (fcxyVar instanceof bvvg) {
            bvvgVar = (bvvg) fcxyVar;
            int i = bvvgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvvgVar.c = i - Integer.MIN_VALUE;
            } else {
                bvvgVar = new bvvg(this, fcxyVar);
            }
        }
        Object objC = bvvgVar.a;
        Object obj = fcyl.a;
        switch (bvvgVar.c) {
            case 0:
                fctl.b(objC);
                bade badeVar = this.i;
                ConversationIdType conversationIdType = this.g;
                bvvgVar.c = 1;
                objC = badeVar.c(conversationIdType, bvvgVar);
                if (objC != obj) {
                    bacxVar = (bacx) objC;
                    if (!bacxVar.a) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                        ((ekrd) d((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstance", 175, "ConversationE2eeStatusImpl.kt")).q("No conversation participants to establish E2EE session with, skipping.");
                        return fctx.a;
                    }
                    axgh axghVar = (axgh) this.m.b();
                    ConversationIdType conversationIdType2 = this.g;
                    bajf bajfVarA = axghVar.a(conversationIdType2);
                    if (bajfVarA != null) {
                        Set set = bacxVar.b;
                        if (set.size() <= 1 && !bajfVarA.Q()) {
                            aubq aubqVar = (aubq) fcva.O(set);
                            if (aubqVar != null) {
                                btmj btmjVarA = btnj.a(aubqVar.d);
                                if (btmjVarA != null) {
                                    Instant instantK = btmjVarA.k();
                                    Object objE = ccze.O.e();
                                    objE.getClass();
                                    Instant instantPlus = instantK.plus(Duration.ofMillis(((Number) objE).longValue()));
                                    instantPlus.getClass();
                                    if (!this.l.f().isAfter(instantPlus)) {
                                        ekrw ekrwVarE = a.e();
                                        ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
                                        ((ekrd) d((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstance", 216, "ConversationE2eeStatusImpl.kt")).q("Remote instance data is still fresh. Not refreshing.");
                                        bkvw bkvwVarA = bvvd.a(aubqVar);
                                        if (bkvwVarA == null) {
                                            bwvi bwviVar = bwvi.DOWNGRADE_REMOTE_REGISTRATION_MISSING;
                                            bvvgVar.c = 7;
                                            break;
                                        } else {
                                            bvvgVar.c = 6;
                                            break;
                                        }
                                    } else {
                                        ekrw ekrwVarE2 = a.e();
                                        ekrwVarE2.X(eksq.a, "BugleE2eeEtouffee");
                                        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstance", 209, "ConversationE2eeStatusImpl.kt")).q("Refreshing remote instance data that is stale");
                                        elyd elydVar = elyd.STALE_CONVERSATION_OPEN;
                                        bvvgVar.c = 4;
                                        break;
                                    }
                                } else {
                                    elyd elydVar2 = elyd.FIRST_CONVERSATION_OPEN;
                                    bvvgVar.c = 3;
                                    break;
                                }
                            } else {
                                ekrw ekrwVarJ2 = a.j();
                                ekrwVarJ2.X(eksq.a, "BugleE2eeEtouffee");
                                ((ekrd) d((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstance", 196, "ConversationE2eeStatusImpl.kt")).q("No valid remote participant to establish E2EE session with, skipping.");
                                return fctx.a;
                            }
                        } else {
                            bvvgVar.c = 2;
                            ekrg ekrgVar = a;
                            ekrw ekrwVarE3 = ekrgVar.e();
                            ekrz ekrzVar = eksq.a;
                            ekrwVarE3.X(ekrzVar, "BugleE2eeEtouffee");
                            ((ekrd) d((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstancesForGroup", 233, "ConversationE2eeStatusImpl.kt")).q("Found group conversation");
                            fcsu fcsuVar = this.e;
                            boolean zH = ((bvur) fcsuVar.b()).h();
                            int iB = ((bvur) fcsuVar.b()).b();
                            if (!zH) {
                                if (bajfVarA.D()) {
                                    ekrw ekrwVarH = ekrgVar.h();
                                    ekrwVarH.X(ekrzVar, "BugleE2eeEtouffee");
                                    ((ekrd) d((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstancesForGroup", 247, "ConversationE2eeStatusImpl.kt")).q("Downgrading a conversation");
                                    ((ains) this.n.b()).e("Bugle.Etouffee.Conversation.Encryption.Update", bwvi.DOWNGRADE_GROUP_E2EE_FLAG_OFF.u);
                                    objJ = j(bwvi.DEFAULT, bvvgVar);
                                    if (objJ != obj) {
                                    }
                                }
                                objJ = fctx.a;
                                break;
                            } else if (set.size() <= iB) {
                                objJ = g(conversationIdType2, bajfVarA, set, bvvgVar);
                                if (objJ != obj) {
                                    objJ = fctx.a;
                                    break;
                                }
                            } else {
                                if (bajfVarA.D()) {
                                    ekrw ekrwVarH2 = ekrgVar.h();
                                    ekrwVarH2.X(ekrzVar, "BugleE2eeEtouffee");
                                    ((ekrd) d((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processForLargeGroup", 261, "ConversationE2eeStatusImpl.kt")).q("Downgrading a large conversation");
                                    ((ains) this.n.b()).e("Bugle.Etouffee.Conversation.Encryption.Update", bwvi.DOWNGRADE_GROUP_TOO_LARGE.u);
                                    objJ = j(bwvi.DEFAULT, bvvgVar);
                                    if (objJ != obj) {
                                        objJ = fctx.a;
                                    }
                                } else {
                                    ekrw ekrwVarE4 = ekrgVar.e();
                                    ekrwVarE4.X(ekrzVar, "BugleE2eeEtouffee");
                                    ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processForLargeGroup", 270, "ConversationE2eeStatusImpl.kt")).q("Skip the large group.");
                                    objJ = fctx.a;
                                }
                                if (objJ != obj) {
                                    objJ = fctx.a;
                                    break;
                                }
                            }
                        }
                    } else {
                        ekrw ekrwVarJ3 = a.j();
                        ekrwVarJ3.X(eksq.a, "BugleE2eeEtouffee");
                        ((ekrd) d((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "processRemoteInstance", 181, "ConversationE2eeStatusImpl.kt")).q("Conversation doesn't exist");
                        return fctx.a;
                    }
                }
                return obj;
            case 1:
                fctl.b(objC);
                bacxVar = (bacx) objC;
                if (!bacxVar.a) {
                }
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
                fctl.b(objC);
                return fctx.a;
            case 5:
                fctl.b(objC);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (j(r0, r1) == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0132, code lost:
    
        if (i(r0, r1) == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0152, code lost:
    
        if (j(r0, r1) == r2) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ConversationIdType conversationIdType, bajf bajfVar, Set set, fcxy fcxyVar) throws Throwable {
        bvvh bvvhVar;
        boolean zD;
        Set set2;
        if (fcxyVar instanceof bvvh) {
            bvvhVar = (bvvh) fcxyVar;
            int i = bvvhVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvvhVar.e = i - Integer.MIN_VALUE;
            } else {
                bvvhVar = new bvvh(this, fcxyVar);
            }
        }
        Object objA = bvvhVar.c;
        Object obj = fcyl.a;
        int i2 = bvvhVar.e;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    zD = bvvhVar.b;
                    Object obj2 = bvvhVar.a;
                    fctl.b(objA);
                    set2 = obj2;
                    if (((qap) objA).equals(new qao())) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                        ((ekrd) d((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "setupOrTakedownEncryptionFutureForGroups", 339, "ConversationE2eeStatusImpl.kt")).r("downloadRemoteInstances failed, participants#size=%d", set2.size());
                        return fctx.a;
                    }
                    ekib ekibVarC = c(set2);
                    if (ekibVarC == null) {
                        if (zD) {
                            ((ains) this.n.b()).e("Bugle.Etouffee.Conversation.Encryption.Update", bwvi.DOWNGRADE_INVALID_PARTICIPANTS_IN_GROUP.u);
                            bwvi bwviVar = bwvi.DEFAULT;
                            bvvhVar.a = null;
                            bvvhVar.e = 4;
                        }
                        return fctx.a;
                    }
                    bvvhVar.a = null;
                    bvvhVar.e = 3;
                } else if (i2 != 3 && i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            fctl.b(objA);
            return fctx.a;
        }
        fctl.b(objA);
        zD = bajfVar.D();
        if (set.isEmpty()) {
            if (zD) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
                ((ekrd) d((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "setupOrTakedownEncryptionFutureForGroups", 315, "ConversationE2eeStatusImpl.kt")).q("Taking down encryption for conversation because not all participants are valid.");
                bwvi bwviVar2 = bwvi.DOWNGRADE_GROUP_NOT_ALL_MEMBERS_VALID_ID;
                bvvhVar.e = 1;
            }
            return fctx.a;
        }
        celq celqVar = (celq) this.p.b();
        ekgb ekgbVarA = ekfv.a(set);
        Stream map = Collection.EL.stream(celqVar.d((ekgb) Collection.EL.stream(ekgbVarA).map(new celm()).collect(ekcv.a))).map(new Function() { // from class: cekw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return ((btmj) obj3).m();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        Collector collector = ekcv.b;
        final ekhx ekhxVar = (ekhx) map.collect(collector);
        ekhx ekhxVar2 = (ekhx) Collection.EL.stream(ekgbVarA).filter(new Predicate() { // from class: celh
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
                return !ekhxVar.contains(((aubq) obj3).d);
            }
        }).collect(collector);
        ekhxVar2.getClass();
        l(ekhxVar2.size(), conversationIdType);
        bagx bagxVar = this.h;
        elyd elydVar = elyd.FIRST_CONVERSATION_OPEN;
        set2 = set;
        bvvhVar.a = set2;
        bvvhVar.b = zD;
        bvvhVar.e = 2;
        objA = bagxVar.a(ekhxVar2, elydVar, bvvhVar);
        if (objA != obj) {
            if (((qap) objA).equals(new qao())) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ekib ekibVar, fcxy fcxyVar) throws Throwable {
        bvvi bvviVar;
        boolean z;
        Object objA;
        if (fcxyVar instanceof bvvi) {
            bvviVar = (bvvi) fcxyVar;
            int i = bvviVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvviVar.c = i - Integer.MIN_VALUE;
            } else {
                bvviVar = new bvvi(this, fcxyVar);
            }
        }
        Object obj = bvviVar.a;
        Object obj2 = fcyl.a;
        int i2 = bvviVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                bagx bagxVar = this.h;
                bvviVar.c = 1;
                if (ekibVar.A()) {
                    ekrw ekrwVarJ = bwfq.a.j();
                    ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.H, ((bwfq) bagxVar).l.d);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl", "setupScytaleSessions", 115, "EtouffeeSessionSetupImpl.kt")).q("No remote user registrations to set up.");
                    objA = fctx.a;
                } else {
                    objA = fdin.a(eicg.a(((bwfq) bagxVar).i), new bwfk(null, (bwfq) bagxVar, ekibVar), bvviVar);
                    if (objA != obj2) {
                        objA = fctx.a;
                    }
                    if (objA != obj2) {
                        objA = fctx.a;
                    }
                }
                if (objA == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } finally {
            if (z) {
            }
            return fctx.a;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
    
        if (h((defpackage.ekib) r9, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(ekib ekibVar, fcxy fcxyVar) throws Throwable {
        bvvk bvvkVar;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof bvvk) {
            bvvkVar = (bvvk) fcxyVar;
            int i = bvvkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvvkVar.d = i - Integer.MIN_VALUE;
            } else {
                bvvkVar = new bvvk(this, fcxyVar);
            }
        }
        Object objC = bvvkVar.b;
        Object obj3 = fcyl.a;
        int i2 = bvvkVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarH = ((cexn) this.q.b()).a(this.f.d).b.h().h(new ejvr() { // from class: cexd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj4) {
                    cevr cevrVar = (cevr) obj4;
                    if ((cevrVar.b & 32) == 0) {
                        return Optional.empty();
                    }
                    ezuu ezuuVar = cevrVar.t;
                    if (ezuuVar == null) {
                        ezuuVar = ezuu.a;
                    }
                    return Optional.of(ezuuVar);
                }
            }, eoqg.a);
            bvvkVar.a = ekibVar;
            bvvkVar.d = 1;
            objC = fdxs.c(eijuVarH, bvvkVar);
            obj = ekibVar;
            if (objC != obj3) {
            }
            return obj3;
        }
        if (i2 == 1) {
            Object obj4 = bvvkVar.a;
            fctl.b(objC);
            obj = obj4;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            Object obj5 = bvvkVar.a;
            fctl.b(objC);
            obj2 = obj5;
            if (((Boolean) objC).booleanValue()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
                ((ekrd) d((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "skipEtouffeeSetupIfCapsNotSynced", 394, "ConversationE2eeStatusImpl.kt")).q("etouffee configs not in sync, skipping etouffee setup");
                ((ains) this.n.b()).e("Bugle.Etouffee.Conversation.Encryption.Update", bwvi.SKIP_UPGRADE_FLAG_AND_BACKEND_NOT_SYNCED.u);
                return fctx.a;
            }
            bvvkVar.a = null;
            bvvkVar.d = 3;
        }
        fcyh fcyhVarA = eicg.a(this.c);
        bvvj bvvjVar = new bvvj(null, (Optional) objC, this);
        bvvkVar.a = obj;
        bvvkVar.d = 2;
        objC = fdin.a(fcyhVarA, bvvjVar, bvvkVar);
        obj2 = obj;
        if (objC != obj3) {
            if (((Boolean) objC).booleanValue()) {
            }
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object j(bwvi bwviVar, fcxy fcxyVar) {
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
        ekrd ekrdVarD = d((ekrd) ekrwVarE);
        ekrdVarD.X(k, bwviVar);
        ((ekrd) ekrdVarD.h("com/google/android/apps/messaging/shared/datamodel/etouffee/conversationencryptionstatus/ConversationE2eeStatusImpl", "takedownEncryptionForConversation", 519, "ConversationE2eeStatusImpl.kt")).q("Disabling Etouffee for conversation draft");
        Object objB = this.h.b(0, bwviVar, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }
}
