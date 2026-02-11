package defpackage;

import android.database.sqlite.SQLiteConstraintException;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnty {
    public static final cqce a = cqce.g("Bugle", "SyncMessageBatch");
    public static final eksp b = eksp.c("Bugle");
    static final cczv c = cdag.p(132812332);
    static final ejxr d = cdag.v("log_duplicate_rcs_message_id_event_in_sync_message_batch");
    public final fcsu A;
    public final fcsu B;
    public final fcsu C;
    public final ejxr D;
    public final fcsu E;
    public final cnrp F;
    public final fcsu G;
    private final dqsn I;
    private final fcsu J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final bveg N;
    private final fcsu O;
    private final fcsu P;
    private final ejxr Q;
    private final fcsu R;
    private final apth S;
    private final fcsu T;
    private final fcsu U;
    private final fcsu V;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final Set j;
    public final Set l;
    public final fcsu m;
    public final fcsu n;
    public final cldr o;
    public final cmop p;
    public final fcsu q;
    public final fcsu r;
    public final fcsu s;
    public final fcsu t;
    public final fcsu u;
    public final fcsu v;
    public final cmqj w;
    public final cmsk x;
    public final bxlc y;
    public final fcsu z;
    public final HashSet e = new HashSet();
    private final cvw H = new cvw();
    public final HashSet k = new HashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnty(cldr cldrVar, cmop cmopVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, cmqj cmqjVar, cmsk cmskVar, bxlc bxlcVar, fcsu fcsuVar7, bveg bvegVar, dqsn dqsnVar, fcsu fcsuVar8, final crma crmaVar, final crny crnyVar, fcsu fcsuVar9, fcsu fcsuVar10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Set set, Set set2, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, cnrp cnrpVar, apth apthVar, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23) {
        this.o = cldrVar;
        this.p = cmopVar;
        this.q = fcsuVar;
        this.r = fcsuVar2;
        this.t = fcsuVar4;
        this.s = fcsuVar3;
        this.u = fcsuVar5;
        this.v = fcsuVar6;
        this.w = cmqjVar;
        this.x = cmskVar;
        this.y = bxlcVar;
        this.M = fcsuVar7;
        this.N = bvegVar;
        this.I = dqsnVar;
        this.J = fcsuVar8;
        this.z = fcsuVar9;
        this.A = fcsuVar10;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = arrayList4;
        this.j = set;
        this.l = set2;
        this.K = fcsuVar11;
        this.m = fcsuVar12;
        this.L = fcsuVar13;
        this.O = fcsuVar14;
        this.B = cnrpVar.a;
        this.P = fcsuVar15;
        this.C = fcsuVar16;
        this.n = fcsuVar17;
        this.E = fcsuVar18;
        this.R = fcsuVar19;
        this.F = cnrpVar;
        this.S = apthVar;
        this.T = fcsuVar20;
        this.U = fcsuVar21;
        this.V = fcsuVar22;
        this.G = fcsuVar23;
        this.Q = ejxx.a(new ejxr() { // from class: cntn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                if (((Boolean) cnty.c.e()).booleanValue()) {
                    return crmaVar.k() ? crnyVar.j().n() : "default_device_id";
                }
                return null;
            }
        });
        this.D = ejxx.a(new ejxr() { // from class: cnto
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                cqce cqceVar = cnty.a;
                ekfw ekfwVar = new ekfw();
                Iterator it = crnyVar.m().iterator();
                while (it.hasNext()) {
                    Optional optionalK = ((crof) it.next()).k(true);
                    if (!optionalK.isEmpty() && !TextUtils.isEmpty(((alqm) optionalK.get()).n())) {
                        ekfwVar.h(((alqm) optionalK.get()).n());
                    }
                }
                return ekfwVar.g();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(Map map, cmny cmnyVar) {
        return Boolean.TRUE.equals(map.get(cmnyVar.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cnvx g(cnvx cnvxVar) {
        return cnvxVar == null ? new cnvx(bvdk.ARCHIVED, false, false, "", 0, -1L) : new cnvx(bvdk.ARCHIVED, cnvxVar.b, cnvxVar.c, cnvxVar.d, cnvxVar.e, cnvxVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final SelfIdentityId h(final int i) {
        fcsu fcsuVar = new fcsu() { // from class: cntv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                int i2 = bbbd.a;
                int i3 = i;
                cqaz.k(i3 != -2);
                String[] strArr = ParticipantsTable.a;
                brvq brvqVar = new brvq();
                bbbd.s(brvqVar);
                brvqVar.T(i3);
                brvqVar.S(-1);
                brvqVar.R(null);
                brvqVar.I(null);
                brvqVar.q(null);
                brvqVar.u(null);
                brvqVar.t(null);
                brvqVar.N(null);
                brvqVar.l(-1L);
                brvqVar.D(null);
                brvqVar.e(false);
                brvqVar.U(0);
                brvqVar.V(null);
                return ((bbca) this.a.q.b()).i(brvqVar.a());
            }
        };
        cnrp cnrpVar = this.F;
        return aofa.b((String) cnrp.e(cnrpVar, cnrpVar.c, Integer.valueOf(i), fcsuVar, "selfDestinationCache", null, null, 48));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ConversationIdType i(cmny cmnyVar) {
        return j(cmnyVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ConversationIdType j(cmny cmnyVar, boolean z) {
        long j = cmnyVar.i;
        int i = cmnyVar.q;
        cnvx cnvxVarB = b(j);
        String str = cmnyVar.a;
        ejyb.e(str);
        return this.x.d(j, i, cnvxVarB, str, bvdk.b(false), z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String k(int i, alqm alqmVar) {
        String strN = alqmVar.n();
        strN.getClass();
        cvw cvwVar = this.H;
        ParticipantsTable.BindData bindDataA = (ParticipantsTable.BindData) cvwVar.get(strN);
        if (bindDataA == null) {
            cczv cczvVar = alvx.a;
            brvp brvpVarG = ((Boolean) new alvc().get()).booleanValue() ? bbbd.g(i, alqmVar) : bbbd.i(i, strN);
            ((bbca) this.q.b()).k(brvpVarG, true);
            bindDataA = brvpVarG.a();
            cvwVar.put(strN, bindDataA);
        }
        return bindDataA.R();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String l(final int i, final String str) {
        fcsu fcsuVar = new fcsu() { // from class: cntr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                brvp brvpVarI = bbbd.i(i, str);
                ((bbca) this.a.q.b()).k(brvpVarI, true);
                return brvpVarI.a().R();
            }
        };
        str.getClass();
        String str2 = i + "::" + str;
        final cnrp cnrpVar = this.F;
        return (String) cnrp.e(cnrpVar, cnrpVar.d, str2, fcsuVar, "participantCache", new fdap() { // from class: cnro
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str3 = (String) obj;
                str3.getClass();
                return cnrpVar.c(str3);
            }
        }, null, 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(int i) {
        ((ains) this.U.b()).e("Bugle.Telephony.ForwardSync.SyncMessageBatch.ThirdPartyOrLegacyMessageCount", i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean n(chxw chxwVar) {
        Optional optional = ((chul) chxwVar).e;
        return optional.isPresent() && (((chuv) optional.get()).b & 1) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationIdType a(final cmoc cmocVar) {
        final alqm alqmVar;
        alqm alqmVar2 = cmocVar.c;
        if (alqmVar2 == null || alqmVar2.D()) {
            final cnqj cnqjVar = new cnqj(cmocVar.i);
            final cnrp cnrpVar = this.F;
            alqmVar = (alqm) cnrp.e(cnrpVar, cnrpVar.e, cnqjVar, new fcsu() { // from class: cnth
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    final cnty cntyVar = this.a;
                    cmqj cmqjVar = cntyVar.w;
                    cnqj cnqjVar2 = cnqjVar;
                    List listU = cmqjVar.U(ejwk.b(cmqjVar.D(cnqjVar2)));
                    if (listU.size() != 1) {
                        cqbd cqbdVarE = cnty.a.e();
                        cqbdVarE.I("Thread ID had an SMS message but had 0 or multiple recipients");
                        cqbdVarE.A("threadId", cnqjVar2);
                        cqbdVarE.y("recipients.size()", listU.size());
                        cqbdVarE.r();
                    }
                    return (alqm) Collection.EL.stream(listU).findFirst().orElseGet(new Supplier() { // from class: cnta
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return ((alrj) cntyVar.B.b()).f();
                        }
                    });
                }
            }, "firstRecipientForThreadCache", null, new fdap() { // from class: cnri
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    alqm alqmVar3 = (alqm) obj;
                    alqmVar3.getClass();
                    return cnrpVar.c(alqmVar3.toString());
                }
            }, 16);
        } else {
            alqmVar = cmocVar.c;
        }
        cczv cczvVar = alvx.a;
        ((Boolean) new alux().get()).booleanValue();
        alqmVar.p(false);
        return ((avpc) this.K.b()).a(alqmVar, new fcsu() { // from class: cntp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                cnty cntyVar = this.a;
                cmoc cmocVar2 = cmocVar;
                cnvx cnvxVarB = cntyVar.b(cmocVar2.i);
                cnqj cnqjVarB = cnqj.b(cmocVar2.i);
                if (cnqjVarB.c() && cntyVar.w.P(cnqjVarB)) {
                    cnvxVarB = cnty.g(cnvxVarB);
                }
                alqm alqmVar3 = alqmVar;
                return ((cnqt) cntyVar.m.b()).c(cnvxVarB, alqmVar3, cmocVar2.m, new cnqj(cmocVar2.i), true);
            }
        }).C();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cnvx b(long j) {
        if (!((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
            return ((cmqf) this.J.b()).b(j);
        }
        ctz ctzVar = ((cnvy) this.O.b()).a;
        if (ctzVar != null) {
            return (cnvx) ctzVar.d(j);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final cmoc cmocVar, boolean z) {
        final ConversationIdType conversationIdTypeD;
        alqm alqmVar = cmocVar.c;
        if (alqmVar == null || alqmVar.w()) {
            a.r("SMS has no address; using unknown sender");
            cmocVar.c = ((alrj) this.B.b()).f();
            ((ains) this.A.b()).c("Bugle.Telephony.ForwardSync.EmptySmsAddress");
        }
        if (((Boolean) avos.a.e()).booleanValue()) {
            String str = cmocVar.d;
            if (str != null) {
                final cnrp cnrpVar = this.F;
                final fcsu fcsuVar = new fcsu() { // from class: cntg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fcsu
                    public final Object b() {
                        return this.a.a(cmocVar);
                    }
                };
                final ekgb ekgbVarR = ekgb.r(str);
                ekgbVarR.getClass();
                String string = ekgbVarR.toString();
                string.getClass();
                final fdci fdciVar = new fdci();
                fcsu fcsuVar2 = new fcsu() { // from class: cnrf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fcsu
                    public final Object b() {
                        TreeSet treeSet = new TreeSet();
                        fcva.aG(ekgbVarR, treeSet);
                        String string2 = treeSet.toString();
                        fdci fdciVar2 = fdciVar;
                        fdciVar2.a = string2;
                        ConversationIdType conversationIdType = (ConversationIdType) cnrpVar.b.get(fdciVar2.a);
                        return conversationIdType == null ? fcsuVar.b() : conversationIdType;
                    }
                };
                fdap fdapVar = new fdap() { // from class: cnrg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        String str2 = (String) obj;
                        str2.getClass();
                        return cnrpVar.c(str2);
                    }
                };
                LruCache lruCache = cnrpVar.b;
                conversationIdTypeD = (ConversationIdType) cnrp.e(cnrpVar, lruCache, string, fcsuVar2, "conversationIdCache-unsorted", fdapVar, null, 32);
                String str2 = (String) fdciVar.a;
                if (str2 != null) {
                }
            } else {
                conversationIdTypeD = a(cmocVar);
            }
        } else {
            cmsk cmskVar = this.x;
            long j = cmocVar.i;
            conversationIdTypeD = cmskVar.d(j, cmocVar.m, b(j), cmocVar.b, bvdk.b(false), false);
        }
        ConversationIdType conversationIdType = conversationIdTypeD;
        if (conversationIdType.b()) {
            cqbd cqbdVarB = a.b();
            cqbdVarB.I("Failed to create conversation for SMS thread");
            cqbdVarB.H(cmocVar.i);
            cqbdVarB.r();
            return;
        }
        int i = cmocVar.m;
        SelfIdentityId selfIdentityIdH = h(i);
        MessageCoreData messageCoreDataJ = this.N.j(cmocVar.b, z ? ((SelfIdentityIdImpl) selfIdentityIdH).a : !cssr.g(cmocVar.d) ? l(i, cmocVar.d) : k(i, cmocVar.c), selfIdentityIdH, conversationIdType, cmvy.b(z, cmocVar.h, cmocVar.j), cmocVar.l, cmocVar.k, cmocVar.g, cmocVar.f, cmocVar.e);
        try {
            ((bauh) this.z.b()).d(messageCoreDataJ, true, Optional.ofNullable((String) this.Q.get()));
        } catch (SQLiteConstraintException e) {
            if (e.getMessage() != null && e.getMessage().contains("message_persistence_id")) {
                ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "insertNonOtpSms", 886, "SyncMessageBatch.java")).t("SQLiteConstraintException related to SMS message_persistence_id: %s", messageCoreDataJ.ae());
            }
        }
        cqbd cqbdVarD = a.d();
        cqbdVarD.I("Inserted new SMS message.");
        cqbdVarD.d(messageCoreDataJ.C());
        cqbdVarD.A("smsMessageUri", messageCoreDataJ.u());
        cqbdVarD.z("receivedTimeStamp", messageCoreDataJ.o());
        cqbdVarD.A("messagePersistenceId", messageCoreDataJ.ae());
        cqbdVarD.r();
        this.e.add(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v6, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v7, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03e0 A[PHI: r12
      0x03e0: PHI (r12v5 int) = (r12v4 int), (r12v4 int), (r12v4 int), (r12v4 int), (r12v4 int), (r12v13 int) binds: [B:123:0x036e, B:125:0x0381, B:127:0x038d, B:129:0x0399, B:131:0x03c3, B:92:0x0285] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091 A[Catch: cmnw -> 0x00ec, TryCatch #3 {cmnw -> 0x00ec, blocks: (B:19:0x0058, B:23:0x0070, B:25:0x0078, B:27:0x0082, B:29:0x008c, B:30:0x0091, B:34:0x009f, B:36:0x00bc, B:38:0x00cd, B:35:0x00b8, B:22:0x0068), top: B:251:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c2  */
    /* JADX WARN: Type inference failed for: r7v71, types: [java.lang.Object, java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final cmny cmnyVar, boolean z) {
        int i;
        long j;
        ConversationIdType conversationIdTypeI;
        ConversationIdType conversationIdTypeI2;
        String strK;
        int i2;
        int i3;
        final MessageCoreData messageCoreDataS;
        boolean z2;
        cmnz cmnzVar;
        boolean z3;
        MessageCoreData messageCoreDataY;
        ekhx ekhxVarF;
        boolean zK;
        cmqi cmqiVarAi;
        chxw chxwVarC;
        ekhx ekhxVarF2;
        final ekhx ekphVar;
        cmqi cmqiVar;
        cmmn cmmnVar;
        boolean z4;
        cicq cicqVarW;
        chuz chuzVar;
        int i4;
        if (((Boolean) avos.a.e()).booleanValue() && cmnyVar.a != null && !z) {
            chxw chxwVarC2 = chxx.c(cmnyVar.o);
            if (chxwVarC2 != null) {
                Optional optional = ((chul) chxwVarC2).c;
                if (optional.isPresent() && ((chvb) optional.get()).c == 3) {
                    chvb chvbVar = (chvb) optional.get();
                    ekhxVarF = new ekph((chvbVar.c == 3 ? (chux) chvbVar.d : chux.a).b);
                } else {
                    try {
                        zK = cmnyVar.k();
                        Uri uriG = cmnyVar.g();
                        uriG.getClass();
                        cmqiVarAi = cmnyVar.s;
                        if (cmqiVarAi == null) {
                            cmqj cmqjVar = this.w;
                            int i5 = cmnyVar.q;
                            cmqiVarAi = cmqjVar.ai(uriG);
                        }
                        chxwVarC = chxx.c(cmnyVar.o);
                    } catch (cmnw unused) {
                        j = 0;
                    }
                    if (chxwVarC != null) {
                        Optional optional2 = ((chul) chxwVarC).c;
                        if (optional2.isPresent() && ((chvb) optional2.get()).c == 2) {
                            ekhxVarF = cmqiVarAi.f();
                        } else {
                            ekhxVarF = ((cmmn) cmqiVarAi).b;
                            int size = ekhxVarF.size();
                            if (!zK) {
                                if (size <= 1) {
                                    ekhv ekhvVar = new ekhv();
                                    ekhvVar.j(((cmmn) cmqiVarAi).a);
                                    ekhvVar.j(((cmmn) cmqiVarAi).c);
                                    ekhxVarF2 = ekhvVar.g();
                                } else {
                                    ekhxVarF2 = cmqiVarAi.f();
                                }
                                ekhxVarF = ekhxVarF2;
                                ekgb ekgbVar = (ekgb) this.D.get();
                                int size2 = ekgbVar.size();
                                ekhx ekhxVarO = ekhxVarF;
                                for (int i6 = 0; i6 < size2; i6++) {
                                    j = 0;
                                    try {
                                        ekhxVarO = ekhx.o(ceae.d((String) ekgbVar.get(i6), ekhxVarO));
                                    } catch (cmnw unused2) {
                                        ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "createRemoteDestinationsFromMms", 1147, "SyncMessageBatch.java")).q("createRemoteDestinationsFromMms found NULL address in Mms.Addr table");
                                        ekhxVarF = ekon.a;
                                        if (ekhxVarF.isEmpty()) {
                                        }
                                        Stream streamFilter = Collection.EL.stream(ekhxVarF).filter(new Predicate() { // from class: cntm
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
                                                cqce cqceVar = cnty.a;
                                                return !bbcf.c((String) obj);
                                            }
                                        });
                                        Collector collector = ekcv.b;
                                        ekphVar = (ekhx) streamFilter.collect(collector);
                                        if (ekhxVarF.size() != ekphVar.size()) {
                                        }
                                        if (ekphVar.isEmpty()) {
                                        }
                                        if (ekphVar.isEmpty()) {
                                        }
                                    }
                                }
                                j = 0;
                                if (true != ekhxVarO.isEmpty()) {
                                    ekhxVarF = ekhxVarO;
                                }
                                if (ekhxVarF.isEmpty()) {
                                    long j2 = cmnyVar.i;
                                    ejyb.a(j2 >= j);
                                    cqce cqceVar = a;
                                    cqbd cqbdVarE = cqceVar.e();
                                    cqbdVarE.I("Remote participants in MMS is empty. Attempting to recover from canonical addresses table for message");
                                    cqbdVarE.z("threadId", j2);
                                    cqbdVarE.A("messageUri", cmnyVar.a);
                                    cqbdVarE.r();
                                    cmqj cmqjVar2 = this.w;
                                    cnqj cnqjVar = new cnqj(j2);
                                    int i7 = cmnyVar.q;
                                    Optional optionalAj = cmqjVar2.aj(cnqjVar);
                                    if (optionalAj.isPresent()) {
                                        ekhxVarF = (ekhx) Collection.EL.stream(optionalAj.get()).map(new Function() { // from class: cntq
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                cqce cqceVar2 = cnty.a;
                                                return ejwk.b(((alqm) obj).n());
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(ekcv.b);
                                        i4 = true != cmnyVar.k() ? 0 : 2;
                                    } else {
                                        cqbd cqbdVarE2 = cqceVar.e();
                                        cqbdVarE2.I("Thread ID had a MMS message but had 0 recipients");
                                        cqbdVarE2.z("threadId", j2);
                                        cqbdVarE2.z("messageId", cmnyVar.b);
                                        cqbdVarE2.r();
                                        ekhxVarF = new ekph("ʼUNKNOWN_SENDER!ʼ");
                                        i4 = true != cmnyVar.k() ? 1 : 3;
                                    }
                                    ((ains) this.A.b()).e("Bugle.Telephony.ForwardSync.SyncMessageBatch.EmptyMmsDestination", i4);
                                    if (cmnyVar.r == null && cmnyVar.s == null) {
                                        cqbd cqbdVarE3 = cqceVar.e();
                                        cqbdVarE3.I("MMS Sender is null. Updating the sender as UNKNOWN_SENDER");
                                        cqbdVarE3.z("threadId", j2);
                                        cqbdVarE3.z("messageId", cmnyVar.b);
                                        cqbdVarE3.r();
                                        cmnyVar.r = ((alrj) this.B.b()).f();
                                    }
                                }
                                Stream streamFilter2 = Collection.EL.stream(ekhxVarF).filter(new Predicate() { // from class: cntm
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
                                        cqce cqceVar2 = cnty.a;
                                        return !bbcf.c((String) obj);
                                    }
                                });
                                Collector collector2 = ekcv.b;
                                ekphVar = (ekhx) streamFilter2.collect(collector2);
                                if (ekhxVarF.size() != ekphVar.size()) {
                                    cqbd cqbdVarE4 = a.e();
                                    cqbdVarE4.I("Filtered empty or whitespace remote destination during import.");
                                    cqbdVarE4.y("filteredDestinationsCount", ekphVar.size() - ekhxVarF.size());
                                    cqbdVarE4.r();
                                }
                                if (ekphVar.isEmpty()) {
                                    a.r("Filtered destination is empty, returning unknown sender");
                                    ekphVar = new ekph("ʼUNKNOWN_SENDER!ʼ");
                                }
                                if (ekphVar.isEmpty()) {
                                    ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "getOrCreateConversationIdByRecipients", 1110, "SyncMessageBatch.java")).q("getOrCreateConversationIdForMms falling back to conversation lookup by threadId");
                                    conversationIdTypeI2 = i(cmnyVar);
                                    i = 2;
                                } else {
                                    final ekhx ekhxVar = (ekhx) Collection.EL.stream(ekphVar).map(new Function() { // from class: cntt
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            final String str = (String) obj;
                                            final cmny cmnyVar2 = cmnyVar;
                                            int i8 = cmnyVar2.q;
                                            final cnty cntyVar = this.a;
                                            return cntyVar.F.a(str, i8, new fcsu() { // from class: cntk
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fcsu
                                                public final Object b() {
                                                    return ((alrj) cntyVar.B.b()).u(str, cmnyVar2.q);
                                                }
                                            });
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).collect(collector2);
                                    chxw chxwVarC3 = chxx.c(cmnyVar.o);
                                    if (chxwVarC3 == null) {
                                        i = 2;
                                        if (ejwk.c(cmnyVar.o)) {
                                            cmqj cmqjVar3 = this.w;
                                            String strD = cmqjVar3.D(new cnqj(cmnyVar.i));
                                            if (!ejwk.c(strD)) {
                                                strD.getClass();
                                                if (TextUtils.split(strD, " ").length == 1) {
                                                    int i8 = cmnyVar.q;
                                                    List listU = cmqjVar3.U(strD);
                                                    if (listU.size() == 1) {
                                                        chwl chwlVar = (chwl) this.T.b();
                                                        alqm alqmVar = (alqm) listU.get(0);
                                                        cczv cczvVar = alvx.a;
                                                        if (chwlVar.f(alqmVar.i(((Boolean) new alvr().get()).booleanValue()))) {
                                                            ((eksl) b.n().h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "getOrCreateMmsConversation", 1429, "SyncMessageBatch.java")).q("Legacy RCS Group Message detected. Falling back to threadId-based conversation matching.");
                                                            m(1);
                                                            conversationIdTypeI = j(cmnyVar, true);
                                                        } else if (!cmnyVar.k()) {
                                                            cmmnVar = (cmmn) cmqiVar;
                                                            if (cmmnVar.c.isEmpty()) {
                                                                conversationIdTypeI = ((avpc) this.K.b()).c(ekhxVar, new fcsu() { // from class: cntx
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // defpackage.fcsu
                                                                    public final Object b() {
                                                                        cnty cntyVar = this.a;
                                                                        cmny cmnyVar2 = cmnyVar;
                                                                        cnvx cnvxVarB = cntyVar.b(cmnyVar2.i);
                                                                        cnqj cnqjVarB = cnqj.b(cmnyVar2.i);
                                                                        if (cnqjVarB.c() && cntyVar.w.P(cnqjVarB)) {
                                                                            cnvxVarB = cnty.g(cnvxVarB);
                                                                        }
                                                                        ekhx ekhxVar2 = ekhxVar;
                                                                        return ((cnqt) cntyVar.m.b()).b(cnvxVarB, cmnyVar2, ekphVar, ekhxVar2);
                                                                    }
                                                                }).C();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (n(chxwVarC3)) {
                                        z4 = true;
                                        chul chulVar = (chul) chxwVarC3;
                                        boolean zIsPresent = chulVar.b.isPresent();
                                        if (!z4 || zIsPresent) {
                                            bara baraVarB = ((cnqt) this.m.b()).b(null, cmnyVar, ekphVar, ekhxVar);
                                            cicqVarW = cicr.w();
                                            cicqVarW.q(true);
                                            cicqVarW.p(false);
                                            cicqVarW.w(emaf.UNKNOWN_TRIGGER_SOURCE);
                                            cicqVarW.j(true);
                                            cicqVarW.r(baraVarB.g());
                                            ciai ciaiVar = (ciai) cicqVarW;
                                            ciaiVar.d = new cnqj(cmnyVar.i);
                                            cicqVarW.o(true);
                                            ciaiVar.e = 2;
                                            if (z4) {
                                                i = 2;
                                                cmtz cmtzVarB = this.F.b(new cnqj(cmnyVar.i), new fcsu() { // from class: cntw
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fcsu
                                                    public final Object b() {
                                                        cmny cmnyVar2 = cmnyVar;
                                                        return this.a.x.a(cmmo.a, cmnyVar2.i, ejwk.b(cmnyVar2.a), Integer.valueOf(cmnyVar2.q));
                                                    }
                                                });
                                                ciaiVar.c = Optional.ofNullable(cmtzVarB.d);
                                                String str = cmtzVarB.e;
                                                if (str != null) {
                                                    cicqVarW.u(str);
                                                    String str2 = cmtzVarB.c;
                                                    if (str2 != null) {
                                                        cicqVarW.n(str2);
                                                    }
                                                } else {
                                                    ((ains) this.A.b()).e("Bugle.Telephony.ForwardSync.SyncMessageBatch.CouldNotDecodeRcsGroupId", 0);
                                                    conversationIdTypeI = i(cmnyVar);
                                                }
                                            } else {
                                                if (n(chxwVarC3)) {
                                                    chuzVar = ((chuv) chulVar.e.get()).e;
                                                    if (chuzVar == null) {
                                                        chuzVar = chuz.a;
                                                    }
                                                    i = 2;
                                                } else {
                                                    chvb chvbVar2 = (chvb) chulVar.c.get();
                                                    i = 2;
                                                    chuzVar = chvbVar2.c == 2 ? (chuz) chvbVar2.d : chuz.a;
                                                }
                                                cicqVarW.u(chuzVar.b);
                                                cicqVarW.s(chuzVar.d);
                                                cicqVarW.n(chuzVar.c);
                                            }
                                            eieu eieuVarK = eiiy.k("SyncMessageBatch#getOrCreateMmsConversation_dsdrGroupsFlag");
                                            try {
                                                conversationIdTypeI = ((cicm) this.L.b()).a(cicqVarW.D());
                                                ejyb.e(conversationIdTypeI);
                                                eieuVarK.close();
                                                this.k.add(conversationIdTypeI);
                                            } finally {
                                            }
                                        } else {
                                            i = 2;
                                            if (!cmnyVar.k() && (cmqiVar = cmnyVar.s) != null) {
                                                cmmnVar = (cmmn) cmqiVar;
                                                if (cmmnVar.c.isEmpty() || cmmnVar.b.size() <= 1) {
                                                    conversationIdTypeI = ((avpc) this.K.b()).c(ekhxVar, new fcsu() { // from class: cntx
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.fcsu
                                                        public final Object b() {
                                                            cnty cntyVar = this.a;
                                                            cmny cmnyVar2 = cmnyVar;
                                                            cnvx cnvxVarB = cntyVar.b(cmnyVar2.i);
                                                            cnqj cnqjVarB = cnqj.b(cmnyVar2.i);
                                                            if (cnqjVarB.c() && cntyVar.w.P(cnqjVarB)) {
                                                                cnvxVarB = cnty.g(cnvxVarB);
                                                            }
                                                            ekhx ekhxVar2 = ekhxVar;
                                                            return ((cnqt) cntyVar.m.b()).b(cnvxVarB, cmnyVar2, ekphVar, ekhxVar2);
                                                        }
                                                    }).C();
                                                } else {
                                                    ((eksl) b.n().h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "getOrCreateMmsConversation", 1437, "SyncMessageBatch.java")).q("Third-party incoming MMS group message detected. Falling back to threadId-based conversation matching.");
                                                    m(0);
                                                    conversationIdTypeI = j(cmnyVar, true);
                                                }
                                            }
                                        }
                                    } else {
                                        Optional optional3 = ((chul) chxwVarC3).c;
                                        if (!optional3.isPresent() || ((chvb) optional3.get()).c != 2) {
                                            z4 = false;
                                        }
                                        chul chulVar2 = (chul) chxwVarC3;
                                        boolean zIsPresent2 = chulVar2.b.isPresent();
                                        if (z4) {
                                        }
                                        bara baraVarB2 = ((cnqt) this.m.b()).b(null, cmnyVar, ekphVar, ekhxVar);
                                        cicqVarW = cicr.w();
                                        cicqVarW.q(true);
                                        cicqVarW.p(false);
                                        cicqVarW.w(emaf.UNKNOWN_TRIGGER_SOURCE);
                                        cicqVarW.j(true);
                                        cicqVarW.r(baraVarB2.g());
                                        ciai ciaiVar2 = (ciai) cicqVarW;
                                        ciaiVar2.d = new cnqj(cmnyVar.i);
                                        cicqVarW.o(true);
                                        ciaiVar2.e = 2;
                                        if (z4) {
                                        }
                                        eieu eieuVarK2 = eiiy.k("SyncMessageBatch#getOrCreateMmsConversation_dsdrGroupsFlag");
                                        conversationIdTypeI = ((cicm) this.L.b()).a(cicqVarW.D());
                                        ejyb.e(conversationIdTypeI);
                                        eieuVarK2.close();
                                        this.k.add(conversationIdTypeI);
                                    }
                                }
                            }
                        }
                    }
                }
                j = 0;
                if (ekhxVarF.isEmpty()) {
                }
                Stream streamFilter22 = Collection.EL.stream(ekhxVarF).filter(new Predicate() { // from class: cntm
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
                        cqce cqceVar2 = cnty.a;
                        return !bbcf.c((String) obj);
                    }
                });
                Collector collector22 = ekcv.b;
                ekphVar = (ekhx) streamFilter22.collect(collector22);
                if (ekhxVarF.size() != ekphVar.size()) {
                }
                if (ekphVar.isEmpty()) {
                }
                if (ekphVar.isEmpty()) {
                }
            }
            if (!conversationIdTypeI2.b()) {
                cqbd cqbdVarB = a.b();
                cqbdVarB.I("Failed to create conversation for MMS thread");
                cqbdVarB.H(cmnyVar.i);
                cqbdVarB.r();
                return;
            }
            List list = cmnyVar.x;
            if (list.size() <= 0) {
                cqbd cqbdVarE5 = a.e();
                cqbdVarE5.I("MMS has no parts.");
                cqbdVarE5.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmnyVar.a);
                cqbdVarE5.r();
            }
            int i9 = cmnyVar.q;
            SelfIdentityId selfIdentityIdH = h(i9);
            if (cmnyVar.k()) {
                strK = ((SelfIdentityIdImpl) selfIdentityIdH).a;
            } else {
                cmqi cmqiVar2 = cmnyVar.s;
                if (cmqiVar2 != null) {
                    String str3 = (String) Collection.EL.stream(((cmmn) cmqiVar2).a).findFirst().orElse(null);
                    if (cssr.g(str3)) {
                        alqm alqmVar2 = cmnyVar.r;
                        alqmVar2.getClass();
                        strK = k(i9, alqmVar2);
                    } else {
                        strK = l(i9, str3);
                    }
                } else {
                    alqm alqmVar3 = cmnyVar.r;
                    alqmVar3.getClass();
                    strK = k(i9, alqmVar3);
                }
            }
            int iA = cmvy.a(cmnyVar.k(), cmnyVar.j(), cmnyVar.c);
            if (cmnyVar.m() || (((Boolean) ((cczi) cnrt.h.get()).e()).booleanValue() && cmnyVar.l())) {
                boolean z5 = true;
                int i10 = true != cmnyVar.k() ? 3 : 0;
                bveg bvegVar = this.N;
                basd basdVarA = cmnyVar.l() ? basd.a(((chvb) ((chxw) cmnyVar.w.get()).f().get()).e) : basd.a;
                if (cmnyVar.m()) {
                    iA = 100;
                } else {
                    if (iA == 1) {
                        i2 = i;
                    }
                    i3 = i;
                    messageCoreDataS = bvegVar.s(basdVarA, strK, selfIdentityIdH, conversationIdTypeI2, i2, i10, null, cmnyVar.m, cmnyVar.l, cmnyVar.h, cmnyVar.g);
                    messageCoreDataS.bD(Uri.parse(cmnyVar.a));
                    if (cmnyVar.m()) {
                        ((MessageData) messageCoreDataS).j.D(cmnyVar.o);
                        this.p.d(messageCoreDataS, cmnyVar);
                    } else {
                        ayfx ayfxVar = (ayfx) this.M.b();
                        if (list.isEmpty()) {
                            z2 = false;
                            cmnzVar = null;
                        } else {
                            z2 = false;
                            cmnzVar = (cmnz) list.get(0);
                        }
                        ayfxVar.a((cmnzVar == null || !cmnzVar.d()) ? null : cmnzVar.f, messageCoreDataS, z2);
                    }
                    z3 = z5;
                    if (!cmnyVar.k()) {
                        bvdx bvdxVar = bvdx.SENT;
                        messageCoreDataS.bH(bvdxVar);
                        messageCoreDataS.bI(bvdxVar);
                        z3 = z5;
                    }
                }
                i2 = iA;
                i3 = i;
                messageCoreDataS = bvegVar.s(basdVarA, strK, selfIdentityIdH, conversationIdTypeI2, i2, i10, null, cmnyVar.m, cmnyVar.l, cmnyVar.h, cmnyVar.g);
                messageCoreDataS.bD(Uri.parse(cmnyVar.a));
                if (cmnyVar.m()) {
                }
                z3 = z5;
                if (!cmnyVar.k()) {
                }
            } else {
                z3 = 1;
                messageCoreDataS = this.p.a(cmnyVar, conversationIdTypeI2, strK, selfIdentityIdH, iA, bvdz.VERIFICATION_NA, 0L);
                i3 = i;
            }
            chxw chxwVarC4 = chxx.c(cmnyVar.o);
            if (this.S.a()) {
                if (chxwVarC4 != null) {
                    Optional optional4 = ((chul) chxwVarC4).c;
                    Object obj = optional4.isPresent() ? optional4.get() : null;
                    if (obj != null) {
                        chvb chvbVar3 = (chvb) obj;
                        if ((chvbVar3.b & 2) != 0) {
                            ((MessageData) messageCoreDataS).r = new baxt(chvbVar3.g);
                        } else {
                            String strAs = messageCoreDataS.as();
                            MessageData messageData = (MessageData) messageCoreDataS;
                            ArrayList arrayList = messageData.i;
                            if (messageCoreDataS.cX() && strAs != null && arrayList.size() == i3 && Collection.EL.stream(arrayList).anyMatch(new Predicate() { // from class: cnti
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
                                public final boolean test(Object obj2) {
                                    return ((MessagePartCoreData) obj2).bj();
                                }
                            }) && Collection.EL.stream(arrayList).anyMatch(new Predicate() { // from class: cntj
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
                                public final boolean test(Object obj2) {
                                    return ((MessagePartCoreData) obj2).bv();
                                }
                            })) {
                                messageData.r = new baxt(strAs);
                                Collection.EL.removeIf(arrayList, new Predicate() { // from class: cntj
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
                                    public final boolean test(Object obj2) {
                                        return ((MessagePartCoreData) obj2).bv();
                                    }
                                });
                            }
                        }
                    }
                }
            } else if (chxwVarC4 != null) {
                ((chul) chxwVarC4).c.ifPresent(new Consumer() { // from class: cntl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        chvb chvbVar4 = (chvb) obj2;
                        cqce cqceVar2 = cnty.a;
                        if ((chvbVar4.b & 2) != 0) {
                            ((MessageData) messageCoreDataS).r = new baxt(chvbVar4.g);
                        }
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            if (messageCoreDataS.o() == j) {
                ((ains) this.A.b()).e("Bugle.Telephony.ForwardSync.StoringMessageWithTimestampZero", messageCoreDataS.d());
            }
            if (((Boolean) ((cczi) d.get()).e()).booleanValue() && messageCoreDataS.F().k() && (messageCoreDataY = ((baxe) this.C.b()).y(messageCoreDataS.F())) != null) {
                cnpp cnppVar = (cnpp) this.P.b();
                ejwl.a(messageCoreDataY.F().equals(messageCoreDataS.F()));
                aill aillVar = (aill) cnppVar.b.b();
                ellg ellgVar = (ellg) ellh.a.createBuilder();
                ellf ellfVar = ellf.DUPLICATE_RCS_MESSAGE_ID_EVENT;
                ellgVar.copyOnWrite();
                ellh ellhVar = (ellh) ellgVar.instance;
                ellhVar.j = ellfVar.f11do;
                ellhVar.b |= z3;
                enpb enpbVarA = cnpp.a(messageCoreDataY, messageCoreDataS);
                enpbVarA.copyOnWrite();
                enpf enpfVar = (enpf) enpbVarA.instance;
                enpf enpfVar2 = enpf.a;
                enpfVar.g = 3;
                enpfVar.b |= 16;
                ellgVar.copyOnWrite();
                ellh ellhVar2 = (ellh) ellgVar.instance;
                enpf enpfVar3 = (enpf) enpbVarA.build();
                enpfVar3.getClass();
                ellhVar2.bk = enpfVar3;
                ellhVar2.f |= 131072;
                aillVar.j(ellgVar);
            }
            try {
                ((bauh) this.z.b()).d(messageCoreDataS, z3, Optional.ofNullable((String) this.Q.get()));
            } catch (SQLiteConstraintException e) {
                if (e.getMessage() != null && e.getMessage().contains("message_persistence_id")) {
                    ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "insertRemoteMms", 1035, "SyncMessageBatch.java")).t("SQLiteConstraintException related to MMS message_persistence_id: %s", messageCoreDataS.ae());
                }
            }
            cqbd cqbdVarD = a.d();
            cqbdVarD.I("Inserted new MMS message");
            cqbdVarD.d(messageCoreDataS.C());
            cqbdVarD.A("smsMessageUri", messageCoreDataS.u());
            cqbdVarD.z("receivedTimeStamp", messageCoreDataS.o());
            cqbdVarD.r();
            this.e.add(conversationIdTypeI2);
            return;
        }
        i = 2;
        j = 0;
        conversationIdTypeI = i(cmnyVar);
        conversationIdTypeI2 = conversationIdTypeI;
        if (!conversationIdTypeI2.b()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8 A[PHI: r10
      0x00d8: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v6 java.lang.String) binds: [B:16:0x00b8, B:18:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() throws Throwable {
        Throwable th;
        eieu eieuVarK = eiiy.k("SyncMessageBatch#updateLocalDatabase");
        try {
            try {
                fcsu fcsuVar = this.R;
                dzub dzubVarD = ((dzuc) fcsuVar.b()).d();
                dzua dzuaVar = dzua.ERROR;
                try {
                    cqce cqceVar = a;
                    cqbd cqbdVarC = cqceVar.c();
                    cqbdVarC.I("synchronizing.");
                    cqbdVarC.O("threadsToMerge", this.l);
                    ArrayList arrayList = this.f;
                    cqbdVarC.O("smsToAdd", arrayList);
                    ArrayList arrayList2 = this.g;
                    cqbdVarC.O("mmsToAdd", arrayList2);
                    ArrayList arrayList3 = this.i;
                    cqbdVarC.O("messagesToDelete", arrayList3);
                    cqbdVarC.r();
                    fcsu fcsuVar2 = this.E;
                    if (cqceVar.t(2)) {
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            cmnv cmnvVar = (cmnv) arrayList3.get(i);
                            eieu eieuVar = eieuVarK;
                            try {
                                cqbd cqbdVarD = cqceVar.d();
                                cqbdVarD.I("Deleted message.");
                                cqbdVarD.A("localId", cmnvVar.d);
                                cqbdVarD.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmnvVar.b);
                                cqbdVarD.z("timestamp", cmnvVar.c);
                                cqbdVarD.r();
                                i++;
                                eieuVarK = eieuVar;
                                fcsuVar = fcsuVar;
                                cqceVar = cqceVar;
                            } catch (Throwable th2) {
                                th = th2;
                                if (this.f.size() + this.g.size() + this.h.size() + this.i.size() + this.j.size() >= ((Integer) cnrt.g.e()).intValue()) {
                                    ((dzuc) this.R.b()).f(dzubVarD, new dzfh("ForwardSync::SyncOneBatch::Full"), null, dzuaVar);
                                } else {
                                    ((dzuc) this.R.b()).f(dzubVarD, new dzfh("ForwardSync::SyncOneBatch::Partial"), null, dzuaVar);
                                }
                                throw th;
                            }
                        }
                    }
                    eieu eieuVar2 = eieuVarK;
                    fcsu fcsuVar3 = fcsuVar;
                    final HashMap map = new HashMap();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        cmny cmnyVar = (cmny) arrayList2.get(i2);
                        String str = cmnyVar.a;
                        if (str != null) {
                            if (TextUtils.isEmpty(cmnyVar.o)) {
                                cmtz cmtzVarA = this.x.a(cmmo.a, cmnyVar.i, str, Integer.valueOf(cmnyVar.q));
                                str = str;
                                boolean z = cmtzVarA.h != null;
                                map.put(str, Boolean.valueOf(z));
                            }
                        }
                    }
                    this.I.d("SyncMessageBatch#updateLocalDatabase", new Runnable() { // from class: cntf
                        /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z2;
                            Map map2;
                            boolean z3;
                            String str2;
                            boolean z4;
                            String str3;
                            final cnty cntyVar = this.a;
                            for (cnrw cnrwVar : cntyVar.l) {
                                long jA = cnrwVar.a();
                                cmtz cmtzVarB = cnrwVar.b();
                                fcsu fcsuVar4 = cntyVar.r;
                                ConversationIdType conversationIdTypeM = ((bakt) fcsuVar4.b()).m(jA);
                                bvdk bvdkVarS = ((bakt) fcsuVar4.b()).s(conversationIdTypeM);
                                if (bvdkVarS == null) {
                                    bvdkVarS = bvdk.UNARCHIVED;
                                }
                                bvdk bvdkVar = bvdkVarS;
                                ConversationIdType conversationIdTypeA = barn.a;
                                try {
                                    conversationIdTypeA = ((baqy) cntyVar.u.b()).c(cmol.a, cmtzVarB, bvdkVar, -1).a();
                                } catch (cmua e) {
                                    cnty.a.o("Mismatched threads", e);
                                }
                                cntyVar.w.X(jA, cmtzVarB.a);
                                if (!conversationIdTypeM.b()) {
                                    cqbd cqbdVarE = cnty.a.e();
                                    cqbdVarE.I("Moving messages from");
                                    cqbdVarE.c(conversationIdTypeM);
                                    cqbdVarE.I("to");
                                    cqbdVarE.c(conversationIdTypeA);
                                    cqbdVarE.r();
                                    ((bapp) cntyVar.t.b()).a(conversationIdTypeM, conversationIdTypeA, bvdkVar);
                                }
                                cntyVar.e.add(conversationIdTypeA);
                            }
                            ArrayList arrayList4 = cntyVar.f;
                            int size3 = arrayList4.size();
                            boolean z5 = false;
                            int i3 = 0;
                            while (true) {
                                z2 = true;
                                if (i3 >= size3) {
                                    break;
                                }
                                cmoc cmocVar = (cmoc) arrayList4.get(i3);
                                if (cmocVar.e == null) {
                                    cqbd cqbdVarE2 = cnty.a.e();
                                    cqbdVarE2.I("SMS message has no body; add empty one.");
                                    cqbdVarE2.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmocVar.b);
                                    cqbdVarE2.r();
                                    cmocVar.e = "";
                                }
                                boolean z6 = cmocVar.h != 1;
                                if (cmocVar.b == null || z6) {
                                    cntyVar.c(cmocVar, z6);
                                } else {
                                    cldr cldrVar = cntyVar.o;
                                    String str4 = cmocVar.e;
                                    if (TextUtils.isEmpty(str4)) {
                                        cntyVar.c(cmocVar, false);
                                    } else {
                                        ekgb ekgbVar = cldrVar.b;
                                        int size4 = ekgbVar.size();
                                        int i4 = 0;
                                        while (i4 < size4) {
                                            boolean zF = ((cldq) ekgbVar.get(i4)).f(str4);
                                            i4++;
                                            if (zF) {
                                                cmqj cmqjVar = cntyVar.w;
                                                cmqjVar.a(Uri.parse(cmocVar.b), "Bugle.Telephony.Delete.Message.Latency");
                                                String str5 = cmocVar.b;
                                                int iA = cmqjVar.a(Uri.parse(str5), "Bugle.Telephony.Delete.Message.Latency");
                                                cqbd cqbdVarC2 = cnty.a.c();
                                                cqbdVarC2.I("Ignored SMS message deleted.");
                                                cqbdVarC2.y("count", iA);
                                                cqbdVarC2.A("messageUri", str5);
                                                cqbdVarC2.r();
                                                break;
                                            }
                                        }
                                        cntyVar.c(cmocVar, false);
                                    }
                                }
                                i3++;
                            }
                            for (cnrv cnrvVar : cntyVar.j) {
                                final cmnv cmnvVarA = cnrvVar.a();
                                cmoa cmoaVarB = cnrvVar.b();
                                String strD = cmoaVarB.d();
                                if (!ejwk.c(strD)) {
                                    String[] strArr = MessagesTable.a;
                                    brdu brduVar = new brdu();
                                    brduVar.ap("associateMessages");
                                    brduVar.S(Uri.parse(strD));
                                    brec brecVar = new brec();
                                    brecVar.p(cmnvVarA.d);
                                    brduVar.W(brecVar);
                                    brduVar.b().e();
                                }
                                if (((asfc) cntyVar.G.b()).a() && (cmoaVarB instanceof cmny)) {
                                    List<cmnz> list = ((cmny) cmoaVarB).x;
                                    if (list.isEmpty()) {
                                        ((eksl) ((eksl) cnty.b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 653, "SyncMessageBatch.java")).t("No parts found in Telephony for dup message with id = %s", cmnvVarA.d);
                                    } else if (list.size() <= 1 || cmnvVarA.a != 1) {
                                        int i5 = 0;
                                        cmnz cmnzVar = null;
                                        for (cmnz cmnzVar2 : list) {
                                            if (le.p(cmnzVar2.e)) {
                                                i5++;
                                                cmnzVar = cmnzVar2;
                                            }
                                        }
                                        if (i5 != 1) {
                                            ((eksl) ((eksl) cnty.b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 730, "SyncMessageBatch.java")).B("No media part or more than 1 media parts found for message_id = %s, media part count = %d", cmnvVarA.d, i5);
                                        } else {
                                            cmnzVar.getClass();
                                            String[] strArr2 = PartsTable.a;
                                            bsjh bsjhVar = new bsjh();
                                            bsjhVar.ap("associateMessages::contentUri");
                                            bsjhVar.z(cmnzVar.a());
                                            bsjl bsjlVar = new bsjl();
                                            MessageIdType messageIdType = cmnvVarA.d;
                                            bsjlVar.n(messageIdType);
                                            bsjlVar.b(new Function() { // from class: cnte
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj) {
                                                    bsjl bsjlVar2 = (bsjl) obj;
                                                    cqce cqceVar2 = cnty.a;
                                                    bsjlVar2.v(Uri.EMPTY);
                                                    return bsjlVar2;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }, new Function() { // from class: cntc
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj) {
                                                    bsjl bsjlVar2 = (bsjl) obj;
                                                    bsjlVar2.y();
                                                    return bsjlVar2;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            bsjhVar.C(bsjlVar);
                                            if (bsjhVar.b().e() == 1) {
                                                cntyVar.e.add(cmnvVarA.e);
                                                ((eksl) cnty.b.n().h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 752, "SyncMessageBatch.java")).t("Updated media part uri for message_id = %s", messageIdType);
                                            } else {
                                                ((eksl) ((eksl) cnty.b.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 755, "SyncMessageBatch.java")).t("Updated incorrect number of parts for message_id = %s", messageIdType);
                                            }
                                        }
                                    } else {
                                        bsje bsjeVarC = PartsTable.c();
                                        bsjeVarC.A("associateMessages#numOfPartsWithNoUri");
                                        bsjl bsjlVar2 = new bsjl();
                                        MessageIdType messageIdType2 = cmnvVarA.d;
                                        bsjlVar2.n(messageIdType2);
                                        bsjlVar2.b(new Function() { // from class: cntb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                bsjl bsjlVar3 = (bsjl) obj;
                                                cqce cqceVar2 = cnty.a;
                                                bsjlVar3.v(Uri.EMPTY);
                                                return bsjlVar3;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }, new Function() { // from class: cntc
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                bsjl bsjlVar22 = (bsjl) obj;
                                                bsjlVar22.y();
                                                return bsjlVar22;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        bsjeVarC.g(bsjlVar2);
                                        if (bsjeVarC.b().h() == list.size()) {
                                            eksp ekspVar = cnty.b;
                                            ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 688, "SyncMessageBatch.java")).t("Associating multi parts MMS for message_id = %s", messageIdType2);
                                            bsix bsixVar = new bsix();
                                            bsixVar.f("associateMessages#numOfPartsDeleted");
                                            bsixVar.a(new Function() { // from class: cntd
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj) {
                                                    bsjl bsjlVar3 = (bsjl) obj;
                                                    cqce cqceVar2 = cnty.a;
                                                    bsjlVar3.n(cmnvVarA.d);
                                                    return bsjlVar3;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 695, "SyncMessageBatch.java")).w("Deleted %d parts in BugleDB for message_id = %s", bsixVar.d(), messageIdType2);
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                MessagePartCoreData messagePartCoreDataB = cntyVar.p.b((cmnz) it.next());
                                                if (messagePartCoreDataB != null) {
                                                    messagePartCoreDataB.aO(messageIdType2);
                                                    ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncMessageBatch", "associateMessages", 706, "SyncMessageBatch.java")).D("Inserted new row = %s for message_id = %s", ((bauh) cntyVar.z.b()).b(messagePartCoreDataB, cmnvVarA.e), messageIdType2);
                                                }
                                            }
                                        }
                                        cntyVar.e.add(cmnvVarA.e);
                                    }
                                }
                            }
                            ArrayList arrayList5 = cntyVar.h;
                            int size5 = arrayList5.size();
                            int i6 = 0;
                            while (true) {
                                map2 = map;
                                if (i6 >= size5) {
                                    break;
                                }
                                cmny cmnyVar2 = (cmny) arrayList5.get(i6);
                                cntyVar.d(cmnyVar2, cnty.f(map2, cmnyVar2));
                                i6++;
                            }
                            ArrayList arrayList6 = cntyVar.g;
                            int size6 = arrayList6.size();
                            for (int i7 = 0; i7 < size6; i7++) {
                                cmny cmnyVar3 = (cmny) arrayList6.get(i7);
                                cntyVar.d(cmnyVar3, cnty.f(map2, cmnyVar3));
                            }
                            ArrayList arrayList7 = cntyVar.i;
                            int size7 = arrayList7.size();
                            for (int i8 = 0; i8 < size7; i8++) {
                                cmnv cmnvVar2 = (cmnv) arrayList7.get(i8);
                                bxlc bxlcVar = cntyVar.y;
                                ConversationIdType conversationIdType = cmnvVar2.e;
                                bxlcVar.l(conversationIdType, cmnvVar2.d, new String[0]);
                                cntyVar.e.add(conversationIdType);
                            }
                            int size8 = arrayList7.size();
                            final MessageIdType[] messageIdTypeArr = new MessageIdType[size8];
                            for (int i9 = 0; i9 < size8; i9++) {
                                messageIdTypeArr[i9] = ((cmnv) arrayList7.get(i9)).d;
                            }
                            final int i10 = 0;
                            while (i10 < size8) {
                                final int iMin = Math.min(size8, i10 + 128);
                                String[] strArr3 = MessagesTable.a;
                                brdk brdkVar = new brdk();
                                brdkVar.f("batchDeleteMessages");
                                brdkVar.c(new Function() { // from class: cnts
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        brec brecVar2 = (brec) obj;
                                        cqce cqceVar2 = cnty.a;
                                        brecVar2.u((MessageIdType[]) Arrays.copyOfRange(messageIdTypeArr, i10, iMin));
                                        return brecVar2;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                brdkVar.d();
                                i10 = iMin + 1;
                            }
                            cqce cqceVar2 = cnty.a;
                            if (cqceVar2.t(2)) {
                                int size9 = arrayList7.size();
                                for (int i11 = 0; i11 < size9; i11++) {
                                    cmnv cmnvVar3 = (cmnv) arrayList7.get(i11);
                                    cqbd cqbdVarD2 = cqceVar2.d();
                                    cqbdVarD2.I("Deleted message.");
                                    cqbdVarD2.A("localId", cmnvVar3.d);
                                    cqbdVarD2.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmnvVar3.b);
                                    cqbdVarD2.z("timestamp", cmnvVar3.c);
                                    cqbdVarD2.r();
                                }
                            }
                            Iterator it2 = cntyVar.e.iterator();
                            while (it2.hasNext()) {
                                ConversationIdType conversationIdType2 = (ConversationIdType) it2.next();
                                if (!((cdww) cntyVar.v.b()).g(conversationIdType2)) {
                                    bvdk bvdkVarB = bvdk.b(z5);
                                    cczi ccziVar = avos.a;
                                    if (!((Boolean) ccziVar.e()).booleanValue() || cntyVar.k.contains(conversationIdType2)) {
                                        if (((Boolean) ccziVar.e()).booleanValue()) {
                                            final cnqj cnqjVarA = ((avmr) cntyVar.n.b()).a(conversationIdType2);
                                            final AtomicBoolean atomicBoolean = new AtomicBoolean(z5);
                                            cnrp cnrpVar = cntyVar.F;
                                            fcsu fcsuVar5 = new fcsu() { // from class: cntu
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fcsu
                                                public final Object b() {
                                                    atomicBoolean.set(true);
                                                    return bvdk.b(cntyVar.w.P(cnqjVarA));
                                                }
                                            };
                                            cnqjVarA.getClass();
                                            bvdkVarB = z2 != atomicBoolean.get() ? null : (bvdk) cnrp.e(cnrpVar, cnrpVar.f, cnqjVarA, fcsuVar5, "threadArchiveStatusCache", null, null, 48);
                                        } else {
                                            bvdkVarB = bvdk.b(cntyVar.x.c(conversationIdType2));
                                        }
                                        z3 = z2 ? 1 : 0;
                                    } else {
                                        z3 = z5;
                                    }
                                    baqi baqiVar = (baqi) cntyVar.s.b();
                                    if (z2 != z3) {
                                        bvdkVarB = null;
                                    }
                                    baqiVar.a(conversationIdType2, z2, bvdkVarB);
                                    if (((Boolean) ((cczi) chxx.a.get()).e()).booleanValue()) {
                                        eieu eieuVarK2 = eiiy.k("SyncMessageBatch#updateConversationMmsOrRcs");
                                        try {
                                            ecem.b();
                                            fcsu fcsuVar6 = cntyVar.r;
                                            boolean z7 = z5;
                                            bojh bojhVarR = ((bakt) fcsuVar6.b()).r(conversationIdType2);
                                            if (bojhVarR != null) {
                                                int i12 = z2 ? 1 : 0;
                                                if (bojhVarR.k() == 2) {
                                                    MessageCoreData messageCoreDataO = ((baxe) cntyVar.C.b()).o(conversationIdType2);
                                                    eieu eieuVarK3 = eiiy.k("SyncMessageBatch#updateConversationRcsConferenceUri");
                                                    try {
                                                        ecem.b();
                                                        ConversationIdType conversationIdTypeC = bojhVarR.C();
                                                        if (!TextUtils.isEmpty(bojhVarR.ad())) {
                                                            String strAd = bojhVarR.ad();
                                                            Object[] objArr = new Object[2];
                                                            objArr[z7 ? 1 : 0] = conversationIdTypeC;
                                                            objArr[i12] = strAd;
                                                            cqceVar2.m(String.format("Skipping updating RCS conference URI for conversation %s. Conference URI is already present: %s", objArr));
                                                        } else if (messageCoreDataO == null) {
                                                            Object[] objArr2 = new Object[i12];
                                                            objArr2[z7 ? 1 : 0] = conversationIdTypeC;
                                                            cqceVar2.m(String.format("Skipping updating RCS conference URI for conversation %s. No messages in the conversation", objArr2));
                                                        } else {
                                                            String strAw = messageCoreDataO.aw();
                                                            if (TextUtils.isEmpty(strAw)) {
                                                                cqbd cqbdVarA = cqceVar2.a();
                                                                cqbdVarA.I("Skipping updating RCS conference URI, last message has empty transaction ID");
                                                                cqbdVarA.c(conversationIdTypeC);
                                                                cqbdVarA.r();
                                                            } else {
                                                                chxw chxwVarC = chxx.c(strAw);
                                                                if (chxwVarC == null) {
                                                                    cqbd cqbdVarA2 = cqceVar2.a();
                                                                    cqbdVarA2.I("Skipping updating RCS conference URI, parsed transaction ID is null");
                                                                    cqbdVarA2.c(conversationIdTypeC);
                                                                    cqbdVarA2.r();
                                                                } else {
                                                                    Optional optional = ((chul) chxwVarC).c;
                                                                    if (optional.isPresent() && ((chvb) optional.get()).c == 2) {
                                                                        Object obj = optional.get();
                                                                        str2 = (((chvb) obj).c == 2 ? (chuz) ((chvb) obj).d : chuz.a).d;
                                                                    } else {
                                                                        Optional optional2 = ((chul) chxwVarC).b;
                                                                        if (optional2.isPresent()) {
                                                                            str2 = ((chui) optional2.get()).a;
                                                                        } else {
                                                                            cqbd cqbdVarA3 = cqceVar2.a();
                                                                            cqbdVarA3.I("Skipping updating RCS conference URI, not present in parsed transaction ID");
                                                                            cqbdVarA3.c(conversationIdTypeC);
                                                                            cqbdVarA3.r();
                                                                        }
                                                                    }
                                                                    String[] strArr4 = botm.a;
                                                                    bote boteVar = new bote();
                                                                    boteVar.ap("updateConversationRcsConferenceUri2");
                                                                    boteVar.N(str2);
                                                                    boteVar.f(conversationIdTypeC);
                                                                }
                                                            }
                                                        }
                                                        eieuVarK3.close();
                                                    } finally {
                                                    }
                                                } else if (bojhVarR.k() == 1) {
                                                    MessageCoreData messageCoreDataQ = ((baxe) cntyVar.C.b()).q(conversationIdType2);
                                                    eieu eieuVarK4 = eiiy.k("SyncMessageBatch#updateConversationMmsGroupName");
                                                    try {
                                                        ecem.b();
                                                        ConversationIdType conversationIdTypeC2 = bojhVarR.C();
                                                        if (messageCoreDataQ == null) {
                                                            Object[] objArr3 = new Object[1];
                                                            objArr3[z7 ? 1 : 0] = conversationIdTypeC2;
                                                            cqceVar2.m(String.format("Skipping updating MMS group name for conversation %s. No messages in the conversation", objArr3));
                                                        } else {
                                                            String strAw2 = messageCoreDataQ.aw();
                                                            if (TextUtils.isEmpty(strAw2)) {
                                                                cqbd cqbdVarA4 = cqceVar2.a();
                                                                cqbdVarA4.I("Skipping updating MMS group name, last message has empty transaction ID");
                                                                cqbdVarA4.c(conversationIdTypeC2);
                                                                cqbdVarA4.r();
                                                            } else {
                                                                chxw chxwVarC2 = chxx.c(strAw2);
                                                                if (chxwVarC2 == null) {
                                                                    cqbd cqbdVarD3 = cqceVar2.d();
                                                                    cqbdVarD3.I("Skipping updating MMS group name, parsed transaction ID is null");
                                                                    cqbdVarD3.c(conversationIdTypeC2);
                                                                    cqbdVarD3.r();
                                                                } else {
                                                                    Optional optional3 = ((chul) chxwVarC2).e;
                                                                    if (optional3.isPresent() && !((chuv) optional3.get()).d.isEmpty() && bojhVarR.H() == bvdp.NAME_IS_AUTOMATIC) {
                                                                        ((bakt) fcsuVar6.b()).V(conversationIdTypeC2, ((chuv) optional3.get()).d, 1, z7);
                                                                        ((ains) cntyVar.A.b()).e("Bugle.Telephony.ForwardSync.MmsGroupNameRestore", messageCoreDataQ.d());
                                                                    } else {
                                                                        cqbd cqbdVarA5 = cqceVar2.a();
                                                                        cqbdVarA5.I("Skipping updating MMS group name, not present in parsed transaction ID");
                                                                        cqbdVarA5.c(conversationIdTypeC2);
                                                                        cqbdVarA5.r();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        eieuVarK4.close();
                                                    } finally {
                                                    }
                                                }
                                            } else {
                                                cqceVar2.n(String.format("Skip updating conversation %s. Conversation is null", conversationIdType2));
                                            }
                                            eieuVarK2.close();
                                        } finally {
                                        }
                                    } else {
                                        eieu eieuVarK5 = eiiy.k("SyncMessageBatch#updateConversationRcsConferenceUri");
                                        try {
                                            ecem.b();
                                            bojh bojhVarR2 = ((bakt) cntyVar.r.b()).r(conversationIdType2);
                                            if (bojhVarR2 == null) {
                                                cqceVar2.n(String.format("Skipping updating RCS conference URI for conversation %s. Conversation is null", conversationIdType2));
                                            } else if (bojhVarR2.k() != 2) {
                                                cqceVar2.m(String.format("Skipping updating RCS conference URI for conversation %s. Conversation is not RCS group", conversationIdType2));
                                            } else if (TextUtils.isEmpty(bojhVarR2.ad())) {
                                                MessageCoreData messageCoreDataO2 = ((baxe) cntyVar.C.b()).o(conversationIdType2);
                                                if (messageCoreDataO2 == null) {
                                                    z2 = true;
                                                    z4 = false;
                                                    cqceVar2.m(String.format("Skipping updating RCS conference URI for conversation %s. No messages in the conversation", conversationIdType2));
                                                } else {
                                                    z2 = true;
                                                    z2 = true;
                                                    z2 = true;
                                                    z2 = true;
                                                    z4 = false;
                                                    String strAw3 = messageCoreDataO2.aw();
                                                    if (TextUtils.isEmpty(strAw3)) {
                                                        cqbd cqbdVarA6 = cqceVar2.a();
                                                        cqbdVarA6.I("Skipping updating RCS conference URI, last message has empty transaction ID");
                                                        cqbdVarA6.c(conversationIdType2);
                                                        cqbdVarA6.r();
                                                    } else {
                                                        chxw chxwVarC3 = chxx.c(strAw3);
                                                        if (chxwVarC3 == null) {
                                                            cqbd cqbdVarA7 = cqceVar2.a();
                                                            cqbdVarA7.I("Skipping updating RCS conference URI, parsed transaction ID is null");
                                                            cqbdVarA7.c(conversationIdType2);
                                                            cqbdVarA7.r();
                                                        } else {
                                                            Optional optional4 = ((chul) chxwVarC3).c;
                                                            if (optional4.isPresent() && ((chvb) optional4.get()).c == 2) {
                                                                Object obj2 = optional4.get();
                                                                str3 = (((chvb) obj2).c == 2 ? (chuz) ((chvb) obj2).d : chuz.a).d;
                                                            } else {
                                                                Optional optional5 = ((chul) chxwVarC3).b;
                                                                if (optional5.isPresent()) {
                                                                    str3 = ((chui) optional5.get()).a;
                                                                } else {
                                                                    cqbd cqbdVarA8 = cqceVar2.a();
                                                                    cqbdVarA8.I("Skipping updating RCS conference URI, not present in parsed transaction ID");
                                                                    cqbdVarA8.c(conversationIdType2);
                                                                    cqbdVarA8.r();
                                                                }
                                                            }
                                                            String[] strArr5 = botm.a;
                                                            bote boteVar2 = new bote();
                                                            boteVar2.ap("updateConversationRcsConferenceUri1");
                                                            boteVar2.N(str3);
                                                            boteVar2.f(conversationIdType2);
                                                        }
                                                    }
                                                }
                                                eieuVarK5.close();
                                                z5 = z4;
                                            } else {
                                                cqceVar2.m(String.format("Skipping updating RCS conference URI for conversation %s. Conference URI is already present: %s", conversationIdType2, bojhVarR2.ad()));
                                            }
                                            eieuVarK5.close();
                                        } finally {
                                        }
                                    }
                                    z5 = false;
                                    z2 = true;
                                }
                            }
                        }
                    });
                    Iterator it = this.e.iterator();
                    while (it.hasNext()) {
                        this.y.k((ConversationIdType) it.next());
                    }
                    this.y.c();
                    dzua dzuaVar2 = dzua.SUCCESS;
                    if (arrayList.size() + arrayList2.size() + this.h.size() + arrayList3.size() + this.j.size() >= ((Integer) cnrt.g.e()).intValue()) {
                        ((dzuc) fcsuVar3.b()).f(dzubVarD, new dzfh("ForwardSync::SyncOneBatch::Full"), null, dzuaVar2);
                    } else {
                        ((dzuc) fcsuVar3.b()).f(dzubVarD, new dzfh("ForwardSync::SyncOneBatch::Partial"), null, dzuaVar2);
                    }
                    eieuVar2.close();
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                try {
                    eieuVarK.close();
                    throw th;
                } catch (Throwable th5) {
                    th.addSuppressed(th5);
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            th = th;
            eieuVarK.close();
            throw th;
        }
    }
}
