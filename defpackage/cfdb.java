package defpackage;

import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.action.UpdateParticipantColorAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsDataImpl;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.crypto.NoSuchPaddingException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfdb {
    public final fcsu A;
    public final cfis B;
    public final eygg C;
    public final cqzo D;
    public final crmx E;
    public final fcsu F;
    public final fcsu G;
    public final bacs H;
    public final aypj I;
    public final cfga J;
    public final cfdf K;
    public final cexq L;
    public final aixq M;
    public final crtn N;
    public final fcsu O;
    public final alrj P;
    public final fcsu Q;
    public final bael R;
    public final baes S;
    public final fcsu T;
    public final fcsu U;
    public final fcsu V;
    public final fcsu W;
    public final fcsu X;
    public final awhr Y;
    public final awhr Z;
    public final fcsu aa;
    public final fcsu ab;
    public final appk ac;
    public final fcsu ad;
    public final fcsu ae;
    public final fcsu af;
    public final aqmq ag;
    public final cfad ah;
    public final aykj ai;
    private final cpkk ak;
    private final fcsu al;
    private final ayox am;
    private final avnh an;
    private final fcsu ao;
    private final Map ap;
    private final fcsu aq;
    private final fcsu ar;
    private final fcsu as;
    private final fcsu at;
    private final cfeh au;
    public final fcsu d;
    public final aypp e;
    public final cpgf f;
    public final fcsu g;
    public final aypm h;
    public final aypl i;
    public final cdys j;
    public final fcsu k;
    public final cqiz l;
    public final ayqp m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final bvin q;
    public final fcsu r;
    public final fcsu s;
    public final fcsu t;
    public final bvkr u;
    public final fcsu v;
    public final ScheduledExecutorService w;
    public final eosc x;
    public final baeb y;
    public final ains z;
    public static final ejxr a = cdag.v("populate_is_etouffee_rcs_group_eligible");
    public static final ejxr b = cdag.v("catch_status_errors_from_ditto_request_handlers");
    public static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2");
    private static final long aj = TimeUnit.DAYS.toMicros(1);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfdb(fcsu fcsuVar, aypp ayppVar, cpgf cpgfVar, fcsu fcsuVar2, cpkk cpkkVar, fcsu fcsuVar3, ayox ayoxVar, cfad cfadVar, aypm aypmVar, aypl ayplVar, cdys cdysVar, avnh avnhVar, fcsu fcsuVar4, cqiz cqizVar, ayqp ayqpVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, bvin bvinVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, bvkr bvkrVar, fcsu fcsuVar11, fcsu fcsuVar12, ScheduledExecutorService scheduledExecutorService, eosc eoscVar, baeb baebVar, Map map, ains ainsVar, fcsu fcsuVar13, cfis cfisVar, eygg eyggVar, cqzo cqzoVar, crmx crmxVar, fcsu fcsuVar14, fcsu fcsuVar15, bacs bacsVar, aypj aypjVar, cfga cfgaVar, cfdf cfdfVar, cfeh cfehVar, cexq cexqVar, aixq aixqVar, crtn crtnVar, aykj aykjVar, fcsu fcsuVar16, alrj alrjVar, fcsu fcsuVar17, bael baelVar, baes baesVar, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, awhr awhrVar, awhr awhrVar2, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, appk appkVar, fcsu fcsuVar27, fcsu fcsuVar28, fcsu fcsuVar29, fcsu fcsuVar30, fcsu fcsuVar31, aqmq aqmqVar) {
        this.d = fcsuVar;
        this.e = ayppVar;
        this.f = cpgfVar;
        this.g = fcsuVar2;
        this.ak = cpkkVar;
        this.al = fcsuVar3;
        this.am = ayoxVar;
        this.ah = cfadVar;
        this.h = aypmVar;
        this.i = ayplVar;
        this.j = cdysVar;
        this.an = avnhVar;
        this.k = fcsuVar4;
        this.l = cqizVar;
        this.m = ayqpVar;
        this.n = fcsuVar5;
        this.o = fcsuVar6;
        this.p = fcsuVar7;
        this.q = bvinVar;
        this.r = fcsuVar8;
        this.s = fcsuVar9;
        this.t = fcsuVar10;
        this.u = bvkrVar;
        this.v = fcsuVar11;
        this.ao = fcsuVar12;
        this.w = scheduledExecutorService;
        this.x = eoscVar;
        this.y = baebVar;
        this.ap = map;
        this.z = ainsVar;
        this.A = fcsuVar13;
        this.B = cfisVar;
        this.C = eyggVar;
        this.D = cqzoVar;
        this.E = crmxVar;
        this.F = fcsuVar14;
        this.G = fcsuVar15;
        this.H = bacsVar;
        this.I = aypjVar;
        this.J = cfgaVar;
        this.K = cfdfVar;
        this.au = cfehVar;
        this.L = cexqVar;
        this.M = aixqVar;
        this.N = crtnVar;
        this.ai = aykjVar;
        this.O = fcsuVar16;
        this.P = alrjVar;
        this.Q = fcsuVar17;
        this.R = baelVar;
        this.S = baesVar;
        this.T = fcsuVar18;
        this.U = fcsuVar19;
        this.V = fcsuVar20;
        this.W = fcsuVar21;
        this.X = fcsuVar22;
        this.Y = awhrVar;
        this.Z = awhrVar2;
        this.aa = fcsuVar23;
        this.aq = fcsuVar24;
        this.ar = fcsuVar25;
        this.ab = fcsuVar26;
        this.ac = appkVar;
        this.ad = fcsuVar27;
        this.as = fcsuVar28;
        this.ae = fcsuVar30;
        for (epby epbyVar : epby.values()) {
            switch (epbyVar.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 11:
                case 14:
                case 15:
                case 16:
                case 17:
                case 21:
                case 22:
                case 23:
                case 24:
                case 33:
                case 36:
                case 37:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                case 50:
                    ejwl.l(map.containsKey(epbyVar));
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 12:
                case 13:
                case 18:
                case 19:
                case 20:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 34:
                case 35:
                case 38:
                case Maneuver.TYPE_DESTINATION /* 39 */:
                case 40:
                    ejwl.l(!map.containsKey(epbyVar));
                    break;
            }
        }
        this.at = fcsuVar29;
        this.af = fcsuVar31;
        this.ag = aqmqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static epby l(eoxe eoxeVar) {
        int i = eoxeVar.c;
        epby epbyVarB = epby.b(i);
        if (epbyVarB == null) {
            epbyVarB = epby.UNRECOGNIZED;
        }
        epby epbyVar = epby.UNRECOGNIZED;
        if (epbyVarB == epbyVar) {
            return epby.MESSAGE_TYPE_UNSPECIFIED;
        }
        epby epbyVarB2 = epby.b(i);
        return epbyVarB2 == null ? epbyVar : epbyVarB2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static epfx m(ParticipantsTable.BindData bindData, bvdk bvdkVar, Boolean bool, cpkr cpkrVar) {
        epej epejVar;
        if (bindData == null || bvdkVar == null || cpkrVar == null) {
            epejVar = epej.a;
        } else {
            ekfk ekfkVar = cehg.g;
            if (ekfkVar.containsKey(bvdkVar)) {
                epeh epehVar = (epeh) epej.a.createBuilder();
                eowr eowrVar = (eowr) ekfkVar.get(bvdkVar);
                epehVar.copyOnWrite();
                ((epej) epehVar.instance).e = eowrVar.a();
                epci epciVar = (epci) epcj.a.createBuilder();
                epck epckVar = (epck) epcm.a.createBuilder();
                String strR = bindData.R();
                epckVar.copyOnWrite();
                epcm epcmVar = (epcm) epckVar.instance;
                strR.getClass();
                epcmVar.d = strR;
                epciVar.copyOnWrite();
                epcj epcjVar = (epcj) epciVar.instance;
                epcm epcmVar2 = (epcm) epckVar.build();
                epcmVar2.getClass();
                epcjVar.c = epcmVar2;
                epcjVar.b |= 1;
                boolean zX = bindData.X();
                epciVar.copyOnWrite();
                ((epcj) epciVar.instance).p = zX;
                boolean zAa = bindData.aa();
                epciVar.copyOnWrite();
                ((epcj) epciVar.instance).l = zAa;
                int iO = bindData.o();
                epciVar.copyOnWrite();
                ((epcj) epciVar.instance).m = iO;
                epcj epcjVar2 = (epcj) epciVar.build();
                epehVar.copyOnWrite();
                epej epejVar2 = (epej) epehVar.instance;
                epcjVar2.getClass();
                epejVar2.c = epcjVar2;
                epejVar2.b |= 1;
                epehVar.copyOnWrite();
                epej epejVar3 = (epej) epehVar.instance;
                epejVar3.f = cpkrVar;
                epejVar3.b |= 2;
                epejVar = (epej) epehVar.build();
            }
        }
        epfw epfwVar = (epfw) epfx.a.createBuilder();
        boolean zEquals = Boolean.TRUE.equals(bool);
        epfwVar.copyOnWrite();
        ((epfx) epfwVar.instance).d = zEquals;
        epfwVar.copyOnWrite();
        epfx epfxVar = (epfx) epfwVar.instance;
        epejVar.getClass();
        epfxVar.c = epejVar;
        epfxVar.b = 3;
        return (epfx) epfwVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static epfx n(Boolean bool) {
        epfw epfwVar = (epfw) epfx.a.createBuilder();
        boolean zEquals = Boolean.TRUE.equals(bool);
        epfwVar.copyOnWrite();
        ((epfx) epfwVar.instance).d = zEquals;
        return (epfx) epfwVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean r(eoxe eoxeVar) {
        epby epbyVarB = epby.b(eoxeVar.c);
        if (epbyVarB == null) {
            epbyVarB = epby.UNRECOGNIZED;
        }
        if (epbyVarB.equals(epby.CREATE_GAIA_PAIRING_CLIENT_INIT)) {
            return true;
        }
        epby epbyVarB2 = epby.b(eoxeVar.c);
        if (epbyVarB2 == null) {
            epbyVarB2 = epby.UNRECOGNIZED;
        }
        if (epbyVarB2.equals(epby.CREATE_GAIA_PAIRING_CLIENT_FINISHED)) {
            return true;
        }
        epby epbyVarB3 = epby.b(eoxeVar.c);
        if (epbyVarB3 == null) {
            epbyVarB3 = epby.UNRECOGNIZED;
        }
        if (epbyVarB3.equals(epby.CANCEL_GAIA_PAIRING)) {
            return true;
        }
        epby epbyVarB4 = epby.b(eoxeVar.c);
        if (epbyVarB4 == null) {
            epbyVarB4 = epby.UNRECOGNIZED;
        }
        return epbyVarB4.equals(epby.PREWARM);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final alqm u(eoxx eoxxVar) {
        eowf eowfVar = eoxxVar.c;
        if (eowfVar == null) {
            eowfVar = eowf.a;
        }
        alrj alrjVar = this.P;
        String str = eowfVar.c;
        epes epesVar = eoxxVar.d;
        if (epesVar == null) {
            epesVar = epes.a;
        }
        return alrjVar.u(str, epesVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eiju v(eoxx eoxxVar, Executor executor) {
        return g(u(eoxxVar)).e(Throwable.class, new ejvr() { // from class: cfct
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekrw ekrwVarI = cfdb.c.i();
                ekrwVarI.X(eksq.a, "BugleNetwork");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g((Throwable) obj)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "isRcsEligibleFuture", (char) 3112, "DittoChannelRequestHandlerV2.java")).q("Failed to get RCS capabilities of all users");
                return false;
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eiju w(final ConversationIdType conversationIdType, final bvdk bvdkVar) {
        return eijx.g(new Callable() { // from class: cfci
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.a.f.a(conversationIdType, bvdkVar, elka.CONVERSATION_FROM_WEB_ACTION));
            }
        }, this.x);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(Cursor cursor, Collection collection, Collection collection2) throws NumberFormatException {
        bacr bacrVarA = this.H.a();
        while (cursor.moveToNext()) {
            bacrVarA.e(cursor);
            eozk eozkVarM = ((cehg) this.k.b()).m(bacrVarA.f());
            if (eozkVarM != null) {
                eowg eowgVar = (eowg) eowh.a.createBuilder();
                eowgVar.copyOnWrite();
                eowh eowhVar = (eowh) eowgVar.instance;
                eowhVar.d = eozkVarM;
                eowhVar.b |= 1;
                String str = bacrVarA.c;
                if (str != null) {
                    eowgVar.copyOnWrite();
                    ((eowh) eowgVar.instance).c = str;
                }
                collection2.add((eowh) eowgVar.build());
                collection.remove(bacrVarA.c);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eiju y(final ConversationIdType conversationIdType, final int i, epej epejVar, final boolean z) {
        epcj epcjVar;
        if ((epejVar.b & 1) != 0) {
            epcjVar = epejVar.c;
            if (epcjVar == null) {
                epcjVar = epcj.a;
            }
        } else {
            epcjVar = null;
        }
        final epcj epcjVar2 = epcjVar;
        return epcjVar2 == null ? eijx.e(n(false)) : eijx.h(new eooy() { // from class: cfaf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final String str;
                epcj epcjVar3 = epcjVar2;
                if ((epcjVar3.b & 1) != 0) {
                    epcm epcmVar = epcjVar3.c;
                    if (epcmVar == null) {
                        epcmVar = epcm.a;
                    }
                    str = epcmVar.d;
                } else {
                    str = null;
                }
                if (str == null) {
                    return eijx.e(false);
                }
                final ConversationIdType conversationIdType2 = conversationIdType;
                boolean z2 = z;
                final cfdb cfdbVar = this.a;
                eiju eijuVarE = eijx.e(true);
                if (z2) {
                    cpki cpkiVarQ = cpkj.q();
                    cpju cpjuVar = (cpju) cpkiVarQ;
                    cpjuVar.d = new BugleConversationId(conversationIdType2);
                    cpjuVar.a = true;
                    cpjuVar.g = elka.CONVERSATION_FROM_WEB_ACTION;
                    cpjuVar.i = 3;
                    cpjuVar.j = 10;
                    eijuVarE = ((cpjw) cfdbVar.g.b()).a(cpkiVarQ.a().p()).h(new ejvr() { // from class: cfcb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            boolean z3 = ((cpkr) obj) != null;
                            ejxr ejxrVar = cfdb.a;
                            return Boolean.valueOf(z3);
                        }
                    }, eoqg.a);
                }
                final int i2 = i;
                return eijuVarE.h(new ejvr() { // from class: cfcc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        boolean z3 = false;
                        if (((Boolean) obj).booleanValue()) {
                            int i3 = i2;
                            cfdb cfdbVar2 = cfdbVar;
                            eodx eodxVar = (eodx) eodz.a.createBuilder();
                            eodxVar.copyOnWrite();
                            eodz eodzVar = (eodz) eodxVar.instance;
                            ConversationIdType conversationIdType3 = conversationIdType2;
                            eodzVar.c = i3 - 1;
                            eodzVar.b |= 1;
                            eodxVar.copyOnWrite();
                            eodz eodzVar2 = (eodz) eodxVar.instance;
                            eodzVar2.d = 2;
                            eodzVar2.b |= 2;
                            eodz eodzVar3 = (eodz) eodxVar.build();
                            elka elkaVar = elka.CONVERSATION_FROM_WEB_ACTION;
                            conversationIdType3.getClass();
                            eodzVar3.getClass();
                            elkaVar.getClass();
                            ecem.b();
                            int i4 = eodzVar3.c;
                            int iA = eodw.a(i4);
                            eofr eofrVar = null;
                            if (iA != 0 && iA == 4) {
                                eofrVar = eofr.DISMISSED_WARNING_BANNER;
                            }
                            eofr eofrVar2 = eofrVar;
                            int iA2 = eodw.a(i4);
                            boolean z4 = iA2 != 0 && iA2 == 2;
                            csdl csdlVar = csdl.b;
                            int i5 = eodzVar3.c;
                            int iA3 = eodw.a(i5);
                            boolean z5 = iA3 == 0 || iA3 != 4;
                            int iA4 = eodw.a(i5);
                            if (iA4 == 0) {
                                iA4 = 1;
                            }
                            crtn crtnVar = cfdbVar2.N;
                            if (crtnVar.c.b(cruh.b(z4, conversationIdType3, str, csdlVar, z5, iA4 == 2, elkaVar, null, eofrVar2, 3, 10, 2, 532)) != null && ((csea) crtnVar.b.b()).g(csof.a(conversationIdType3))) {
                                z3 = true;
                            }
                        }
                        return Boolean.valueOf(z3);
                    }
                }, cfdbVar.x);
            }
        }, this.x).h(new cfaq(), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final cfef a(epby epbyVar, ezol ezolVar, String str, ezjj ezjjVar, boolean z, int i, bvks bvksVar) {
        if (((cdio) this.X.b()).a() && ezolVar.d.equals("GDitto")) {
            cfef cfefVarA = this.au.a(bvksVar, epbyVar);
            cfefVarA.c = str;
            cfefVarA.l = z;
            cfefVarA.k = i;
            cfefVarA.j = aj;
            cfefVarA.m = ezjjVar.c;
            ezol ezolVar2 = ezjjVar.i;
            if (ezolVar2 == null) {
                ezolVar2 = ezol.a;
            }
            cfefVarA.n = ezolVar2;
            return cfefVarA;
        }
        cfef cfefVarC = this.au.c(ezolVar, Optional.empty(), epbyVar);
        cfefVarC.c = str;
        cfefVarC.l = z;
        cfefVarC.k = i;
        cfefVarC.j = aj;
        cfefVarC.m = ezjjVar.c;
        ezol ezolVar3 = ezjjVar.i;
        if (ezolVar3 == null) {
            ezolVar3 = ezol.a;
        }
        cfefVarC.n = ezolVar3;
        return cfefVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju b(final ConversationIdType conversationIdType, epfv epfvVar, final boolean z) {
        if (epfvVar.c != 5) {
            return eijx.e(n(false));
        }
        epej epejVar = (epej) epfvVar.d;
        int iA = epei.a(epejVar.d);
        if (iA == 0) {
            iA = 1;
        }
        int i = iA - 2;
        return i != 1 ? i != 2 ? eijx.e(n(false)) : y(conversationIdType, 2, epejVar, true) : ((cpkp) this.al.b()).a(conversationIdType).i(new eooz() { // from class: cfar
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                cfdb cfdbVar = this.a;
                bakt baktVar = (bakt) cfdbVar.r.b();
                ConversationIdType conversationIdType2 = conversationIdType;
                final bvdk bvdkVarS = baktVar.s(conversationIdType2);
                cpki cpkiVarQ = cpkj.q();
                BugleConversationId bugleConversationId = new BugleConversationId(conversationIdType2);
                cpju cpjuVar = (cpju) cpkiVarQ;
                cpjuVar.d = bugleConversationId;
                cpjuVar.a = bool;
                cpjuVar.b = true != z ? null : true;
                cpjuVar.g = elka.CONVERSATION_FROM_WEB_ACTION;
                cpjuVar.i = 3;
                cpjuVar.j = 10;
                return ((cpjw) cfdbVar.g.b()).a(cpkiVarQ.a().p()).h(new ejvr() { // from class: cfbo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cpkr cpkrVar = (cpkr) obj2;
                        boolean z2 = cpkrVar != null;
                        bvdk bvdkVar = bvdkVarS;
                        ParticipantsTable.BindData bindData2 = bindData;
                        ejxr ejxrVar = cfdb.a;
                        return cfdb.m(bindData2, bvdkVar, Boolean.valueOf(z2), cpkrVar);
                    }
                }, cfdbVar.w);
            }
        }, this.x);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(evuh evuhVar, ezol ezolVar, String str, ezjj ezjjVar, boolean z, int i, epby epbyVar, bvks bvksVar) {
        ezol ezolVar2;
        ezol ezolVar3;
        cfdb cfdbVar;
        String str2;
        ezjj ezjjVar2;
        boolean z2;
        int i2;
        epby epbyVar2;
        if (((cdio) this.X.b()).a()) {
            ezolVar2 = ezolVar;
            ezolVar3 = bvksVar.d;
            str2 = str;
            ezjjVar2 = ezjjVar;
            z2 = z;
            i2 = i;
            epbyVar2 = epbyVar;
            cfdbVar = this;
        } else {
            ezolVar2 = ezolVar;
            ezolVar3 = ezolVar2;
            cfdbVar = this;
            str2 = str;
            ezjjVar2 = ezjjVar;
            z2 = z;
            i2 = i;
            epbyVar2 = epbyVar;
        }
        cfef cfefVarA = cfdbVar.a(epbyVar2, ezolVar2, str2, ezjjVar2, z2, i2, bvksVar);
        cfefVarA.b(evuhVar);
        cfeg cfegVarA = cfefVarA.a();
        ekrw ekrwVarE = c.e();
        ekrwVarE.X(eksq.a, "BugleNetwork");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "buildHandlerAndSendResponse", 1442, "DittoChannelRequestHandlerV2.java")).D("Preparing response for request of type %s %s", epbyVar, ((cehg) this.k.b()).A(str, cfegVarA.c, ezolVar3));
        return j(cfegVarA, str, ezolVar, bvksVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju d(ConversationIdType conversationIdType, boolean z) {
        Action actionA = this.am.a(conversationIdType, Boolean.valueOf(z), null, null, null);
        SettableFuture settableFutureCreate = SettableFuture.create();
        actionA.G(new ayow(settableFutureCreate));
        return eiju.g(settableFutureCreate);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final eiju e(final eoxx eoxxVar) {
        final eiju eijuVarE;
        final eiju eijuVarE2;
        if (!((bvur) this.W.b()).h() || !((Boolean) ((cczi) a.get()).e()).booleanValue()) {
            eiju eijuVarE3 = eijx.e(false);
            if ((1 & eoxxVar.b) != 0) {
                eijuVarE3 = v(eoxxVar, eoqg.a);
            }
            return eijuVarE3.h(new ejvr() { // from class: cfcw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ejxr ejxrVar = cfdb.a;
                    eoxy eoxyVar = (eoxy) eoxz.a.createBuilder();
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    eoxyVar.copyOnWrite();
                    ((eoxz) eoxyVar.instance).b = zBooleanValue;
                    return (eoxz) eoxyVar.build();
                }
            }, eoqg.a);
        }
        if ((eoxxVar.b & 1) != 0) {
            eijuVarE = v(eoxxVar, this.w);
            alqm alqmVarU = u(eoxxVar);
            if (alqmVarU.e().isPresent()) {
                final aubq aubqVar = (aubq) alqmVarU.e().get();
                if ((eoxxVar.b & 2) != 0) {
                    eijuVarE2 = h(eoxxVar, aubqVar);
                } else {
                    ekrw ekrwVarJ = c.j();
                    ekrwVarJ.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "isE2eeRcsGroupEligibleFuture", 3060, "DittoChannelRequestHandlerV2.java")).q("Ditto has not provided subscription id.");
                    ((ains) this.A.b()).c("Bugle.Ditto.AddParticipantToGroup.SubscriptionNotProvided.Counts");
                    eijuVarE2 = (eiju) ((cqle) this.at.b()).a(epes.a).map(new Function() { // from class: cfbj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            epeq epeqVar = (epeq) epes.a.createBuilder();
                            int iIntValue = ((Integer) obj).intValue();
                            epeqVar.copyOnWrite();
                            ((epes) epeqVar.instance).c = iIntValue;
                            epeqVar.copyOnWrite();
                            ((epes) epeqVar.instance).b = eper.a(4);
                            epes epesVar = (epes) epeqVar.build();
                            eoxw eoxwVar = (eoxw) eoxxVar.toBuilder();
                            eoxwVar.copyOnWrite();
                            eoxx eoxxVar2 = (eoxx) eoxwVar.instance;
                            epesVar.getClass();
                            eoxxVar2.d = epesVar;
                            eoxxVar2.b |= 2;
                            return this.a.h((eoxx) eoxwVar.build(), aubqVar);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse(eijx.e(false));
                }
            } else {
                eijuVarE2 = eijx.e(false);
            }
        } else {
            eijuVarE = eijx.e(false);
            eijuVarE2 = eijx.e(false);
        }
        return eijx.m(eijuVarE, eijuVarE2).a(new Callable() { // from class: cfcx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ejxr ejxrVar = cfdb.a;
                eoxy eoxyVar = (eoxy) eoxz.a.createBuilder();
                boolean zBooleanValue = ((Boolean) eork.q(eijuVarE)).booleanValue();
                eoxyVar.copyOnWrite();
                ((eoxz) eoxyVar.instance).b = zBooleanValue;
                boolean zBooleanValue2 = ((Boolean) eork.q(eijuVarE2)).booleanValue();
                eoxyVar.copyOnWrite();
                ((eoxz) eoxyVar.instance).c = zBooleanValue2;
                return (eoxz) eoxyVar.build();
            }
        }, this.w);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(final eoxe eoxeVar, final ezjj ezjjVar, final ezol ezolVar, final bvks bvksVar) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        ezol ezolVar2;
        Object obj;
        eiju eijuVarE;
        final eoxe eoxeVar2 = eoxeVar;
        fcsu fcsuVar = this.X;
        ezol ezolVar3 = ((cdio) fcsuVar.b()).a() ? bvksVar.d : ezolVar;
        ekrg ekrgVar = c;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "BugleNetwork");
        ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getResponseForRequest", 869, "DittoChannelRequestHandlerV2.java");
        epby epbyVarB = epby.b(eoxeVar2.c);
        if (epbyVarB == null) {
            epbyVarB = epby.UNRECOGNIZED;
        }
        fcsu fcsuVar2 = this.k;
        ekrdVar.D("Received DittoRequest: %s %s", epbyVarB, ((cehg) fcsuVar2.b()).B(eoxeVar2.b, ezolVar3));
        if (!((cdio) fcsuVar.b()).a() || !r(eoxeVar2)) {
            if (this.u.C(ezolVar3) || this.B.b(ezolVar3)) {
                ezolVar2 = ezolVar;
                q(eoxeVar);
                ekrw ekrwVarH = ekrgVar.h();
                ekrwVarH.X(ekrzVar, "BugleNetwork");
                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getResponseForRequest", 890, "DittoChannelRequestHandlerV2.java");
                epby epbyVarB2 = epby.b(eoxeVar2.c);
                if (epbyVarB2 == null) {
                    epbyVarB2 = epby.UNRECOGNIZED;
                }
                ekrdVar2.w("Handling DittoRequest: %s %s", epbyVarB2.a(), ((cehg) fcsuVar2.b()).B(eoxeVar2.b, ezolVar3));
                Optional optionalY = ((cehg) fcsuVar2.b()).y(eoxeVar2.e, eoxeVar2.b, ezolVar3);
                if (optionalY.isEmpty()) {
                    eijuVarE = eijx.e(Optional.empty());
                } else {
                    obj = optionalY.get();
                }
            } else {
                t(ezolVar, bvksVar);
                eijuVarE = eijx.e(Optional.empty());
            }
            return eijuVarE.i(new eooz() { // from class: cfca
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj2) {
                    Optional optional = (Optional) obj2;
                    if (!optional.isPresent() || evrl.a.equals(optional.get())) {
                        return eijx.e(true);
                    }
                    bvks bvksVar2 = bvksVar;
                    ezjj ezjjVar2 = ezjjVar;
                    ezol ezolVar4 = ezolVar;
                    return this.a.i((evuh) optional.get(), eoxeVar, ezolVar4, ezjjVar2, true, 1, bvksVar2);
                }
            }, this.x);
        }
        obj = eoxeVar2.d;
        ezolVar2 = ezolVar;
        Map map = this.ap;
        epby epbyVarB3 = epby.b(eoxeVar2.c);
        if (epbyVarB3 == null) {
            epbyVarB3 = epby.UNRECOGNIZED;
        }
        if (map.containsKey(epbyVarB3)) {
            epby epbyVarB4 = epby.b(eoxeVar2.c);
            if (epbyVarB4 == null) {
                epbyVarB4 = epby.UNRECOGNIZED;
            }
            fcsu fcsuVar3 = (fcsu) map.get(epbyVarB4);
            fcsuVar3.getClass();
            try {
                try {
                } catch (evtj e) {
                    e = e;
                    eoxeVar2 = eoxeVar;
                }
                try {
                    eoxeVar2 = eoxeVar;
                    eijuVarE = ((cfmz) fcsuVar3.b()).a(new cfjg(eoxeVar, ezolVar2, bvksVar, this.x, (evqs) obj, ezjjVar.h, ezjjVar));
                } catch (evtj e2) {
                    e = e2;
                    eoxeVar2 = eoxeVar;
                    ekrw ekrwVarI = c.i();
                    ekrwVarI.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getResponseForRequest", 921, "DittoChannelRequestHandlerV2.java")).t("Exception parsing ditto channel request %s", ((cehg) this.k.b()).B(eoxeVar2.b, ezolVar3));
                    eijuVarE = eijx.d(e);
                    return eijuVarE.i(new eooz() { // from class: cfca
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            Optional optional = (Optional) obj2;
                            if (!optional.isPresent() || evrl.a.equals(optional.get())) {
                                return eijx.e(true);
                            }
                            bvks bvksVar2 = bvksVar;
                            ezjj ezjjVar2 = ezjjVar;
                            ezol ezolVar4 = ezolVar;
                            return this.a.i((evuh) optional.get(), eoxeVar, ezolVar4, ezjjVar2, true, 1, bvksVar2);
                        }
                    }, this.x);
                }
            } catch (evtj e3) {
                e = e3;
            }
        } else {
            final ezol ezolVar4 = ((cdio) fcsuVar.b()).a() ? bvksVar.d : ezolVar;
            final evqs evqsVar = (evqs) obj;
            eijuVarE = eijx.h(new eooy() { // from class: cfcs
                /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                /* JADX WARN: Removed duplicated region for block: B:149:0x04b0  */
                /* JADX WARN: Removed duplicated region for block: B:301:0x0986  */
                /* JADX WARN: Removed duplicated region for block: B:304:0x098f  */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() throws NumberFormatException {
                    epen epenVar;
                    bacf cqjfVar;
                    int i;
                    int i2;
                    int i3;
                    epbt epbtVar;
                    eoyq eoyqVar;
                    eiju eijuVarE2 = eijx.e(evrl.a);
                    final eoxe eoxeVar3 = eoxeVar2;
                    epby epbyVarB5 = epby.b(eoxeVar3.c);
                    if (epbyVarB5 == null) {
                        epbyVarB5 = epby.UNRECOGNIZED;
                    }
                    final bvks bvksVar2 = bvksVar;
                    final ezol ezolVar5 = ezolVar;
                    final ezjj ezjjVar2 = ezjjVar;
                    final ezol ezolVar6 = ezolVar4;
                    evqs evqsVar2 = evqsVar;
                    epby epbyVar = epbyVarB5;
                    final cfdb cfdbVar = this.a;
                    int i4 = 4;
                    int i5 = 1;
                    switch (epbyVar.ordinal()) {
                        case 4:
                            epdk epdkVar = (epdk) evsn.parseFrom(epdk.a, evqsVar2);
                            if (epdkVar.c) {
                                auvh.h(((anpp) cfdbVar.ad.b()).b(bary.b(epdkVar.b), eljx.DITTO_CHANNEL_RESEND));
                            } else if (((bvur) cfdbVar.W.b()).h() && epdkVar.d) {
                                final bwqr bwqrVar = (bwqr) cfdbVar.V.b();
                                final MessageIdType messageIdTypeB = bary.b(epdkVar.b);
                                eijx.f(new Runnable() { // from class: bwqq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        bwqr bwqrVar2 = bwqrVar;
                                        MessageIdType messageIdType = messageIdTypeB;
                                        if (!bwbv.g()) {
                                            if (!bwqrVar2.c.k(messageIdType)) {
                                                cqbd cqbdVarC = bwqr.a.c();
                                                cqbdVarC.I("Failed to update etouffee status, skip resending");
                                                cqbdVarC.A("messageId", messageIdType);
                                                cqbdVarC.r();
                                                return;
                                            }
                                            boolean zJ = ((cokd) bwqrVar2.e.b()).j(messageIdType);
                                            cqbd cqbdVarA = bwqr.a.a();
                                            cqbdVarA.I("Resending as non-etouffee message");
                                            cqbdVarA.A("messageId", messageIdType);
                                            cqbdVarA.B("Chat API file upload response deleted?", zJ);
                                            cqbdVarA.r();
                                            bwqrVar2.d.b(messageIdType, new MessageUsageStatisticsDataImpl());
                                            return;
                                        }
                                        Optional optionalE = bwqrVar2.c.e(messageIdType);
                                        if (!optionalE.isPresent()) {
                                            cqbd cqbdVarE = bwqr.a.e();
                                            cqbdVarE.I("Failed to prepare the message, skip resending");
                                            cqbdVarE.d(messageIdType);
                                            cqbdVarE.r();
                                            return;
                                        }
                                        MessageIdType messageIdType2 = (MessageIdType) optionalE.get();
                                        boolean zJ2 = ((cokd) bwqrVar2.e.b()).j(messageIdType);
                                        cqbd cqbdVarA2 = bwqr.a.a();
                                        cqbdVarA2.I("Resending as non-etouffee message");
                                        cqbdVarA2.d(messageIdType);
                                        cqbdVarA2.A("messageIdToResend", messageIdType2);
                                        cqbdVarA2.B("Chat API file upload response deleted?", zJ2);
                                        cqbdVarA2.r();
                                        bwqrVar2.d.b(messageIdType2, new MessageUsageStatisticsDataImpl());
                                    }
                                }, bwqrVar.b).k(auvh.b(), eoqg.a);
                            } else {
                                cfdbVar.h.d(bary.b(epdkVar.b));
                            }
                            return eijx.e(epdm.a);
                        case 5:
                            cfdbVar.i.d(bary.b(((eoxm) evsn.parseFrom(eoxm.a, evqsVar2)).b));
                            return eijx.e(eoxo.a);
                        case 6:
                            eoww eowwVar = (eoww) evsn.parseFrom(eoww.a, evqsVar2);
                            eiju eijuVarG = eiju.g(cfdbVar.ac.a() ? cfdbVar.j.b(bary.b(eowwVar.b), cdyt.DITTO_DELETION) : cfdbVar.j.a(bary.b(eowwVar.b)));
                            ejvr ejvrVar = new ejvr() { // from class: cfaw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ekrw ekrwVarI2 = cfdb.c.i();
                                    ekrwVarI2.X(eksq.a, "BugleNetwork");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g((RuntimeException) obj2)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "deleteMessage", 2069, "DittoChannelRequestHandlerV2.java")).q("Failed to delete message");
                                    return cbcw.k();
                                }
                            };
                            eoqg eoqgVar = eoqg.a;
                            return eijuVarG.e(RuntimeException.class, ejvrVar, eoqgVar).h(new ejvr() { // from class: cfax
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ejxr ejxrVar = cfdb.a;
                                    eowx eowxVar = (eowx) eowy.a.createBuilder();
                                    int iA = cdyu.a((cbcw) obj2);
                                    eowxVar.copyOnWrite();
                                    ((eowy) eowxVar.instance).b = iA > 0;
                                    return (eowy) eowxVar.build();
                                }
                            }, eoqgVar);
                        case 7:
                            ekrw ekrwVarH2 = cfdb.c.h();
                            ekrwVarH2.X(eksq.a, "BugleNetwork");
                            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getResponseFromRequestLegacy", 981, "DittoChannelRequestHandlerV2.java")).t("MESSAGE_UPDATES deprecated, use GET_UPDATES instead %s", ((cehg) cfdbVar.k.b()).B(eoxeVar3.b, ezolVar6));
                            return eijuVarE2;
                        case 8:
                            int i6 = ((epay) evsn.parseFrom(epay.a, evqsVar2)).b;
                            ArrayList arrayList = new ArrayList();
                            epaz epazVar = (epaz) epba.a.createBuilder();
                            cqiz cqizVar = cfdbVar.l;
                            if (((crma) cqizVar.d.b()).h()) {
                                i = 0;
                                cqjfVar = new cqjf(cqizVar.c, cqiu.a, null, false);
                            } else {
                                cqjfVar = new bacf(cqizVar.c, Uri.EMPTY, null, null, null, null);
                                i = 0;
                            }
                            Cursor cursorA = cqjfVar.a();
                            while (cursorA != null) {
                                try {
                                    if (!cursorA.moveToNext() || arrayList.size() >= i6) {
                                        if (cursorA != null) {
                                            cursorA.close();
                                        }
                                        if (!arrayList.isEmpty()) {
                                            ekby ekbyVar = new ekby();
                                            bacr bacrVarA = cfdbVar.H.a();
                                            Cursor cursorA2 = cqizVar.d(arrayList).a();
                                            if (cursorA2 != null) {
                                                Cursor cursorA3 = cqiz.a(cursorA2);
                                                while (cursorA3.moveToNext()) {
                                                    try {
                                                        bacrVarA.e(cursorA3);
                                                        eowd eowdVarK = ((cehg) cfdbVar.k.b()).k(bacrVarA, true);
                                                        String string = cursorA3.getString(6);
                                                        if (string != null) {
                                                            ekbyVar.t(string, eowdVarK);
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                cursorA3.close();
                                            }
                                            int size = arrayList.size();
                                            for (int i7 = i; i7 < size; i7++) {
                                                List listC = ekbyVar.c((String) arrayList.get(i7));
                                                epazVar.copyOnWrite();
                                                epba epbaVar = (epba) epazVar.instance;
                                                evtg evtgVar = epbaVar.b;
                                                if (!evtgVar.c()) {
                                                    epbaVar.b = evsn.mutableCopy(evtgVar);
                                                }
                                                evpz.addAll(listC, epbaVar.b);
                                            }
                                        }
                                        return eijx.e((epba) epazVar.build());
                                    }
                                    String string2 = cursorA.getString(3);
                                    if (string2 != null) {
                                        arrayList.add(string2);
                                    }
                                } finally {
                                }
                            }
                            if (cursorA != null) {
                            }
                            if (!arrayList.isEmpty()) {
                            }
                            return eijx.e((epba) epazVar.build());
                        case 9:
                            epac epacVar = (epac) evsn.parseFrom(epac.a, evqsVar2);
                            final AtomicInteger atomicInteger = new AtomicInteger(1);
                            cfda cfdaVar = new cfda() { // from class: cfbe
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.cfda
                                public final void a(evsn evsnVar, boolean z) {
                                    cfdbVar.i(evsnVar, eoxeVar3, ezolVar5, ezjjVar2, z, atomicInteger.getAndIncrement(), bvksVar2);
                                }
                            };
                            int iIntValue = ((Integer) bvfd.e.e()).intValue();
                            cfad cfadVar = cfdbVar.ah;
                            Cursor cursorA4 = new back(cfadVar.a, cfadVar.b, epacVar.e).a();
                            if (cursorA4 == null) {
                                ekrw ekrwVarH3 = cfdb.c.h();
                                ekrwVarH3.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "listContacts", 1684, "DittoChannelRequestHandlerV2.java")).q("Cursor is null when retrieving contacts");
                                cfdaVar.a(epae.a, true);
                                return eijuVarE2;
                            }
                            bacr bacrVarA2 = cfdbVar.H.a();
                            int iA = cfkq.a();
                            if (epacVar.d.isEmpty()) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                                while (true) {
                                    if (cursorA4.moveToNext()) {
                                        bacrVarA2.e(cursorA4);
                                        String str = bacrVarA2.c;
                                        if (str == null || !str.equals(epacVar.d)) {
                                            i2++;
                                        } else {
                                            cursorA4.moveToPrevious();
                                        }
                                    }
                                }
                            }
                            int count = cursorA4.getCount() - i2;
                            if (count == 0) {
                                cfdaVar.a(epae.a, true);
                                return eijuVarE2;
                            }
                            int i8 = epacVar.b;
                            if (i8 > 0 && (i3 = epacVar.c) > 0 && count > i8) {
                                count = i3;
                            }
                            int i9 = 0;
                            int serializedSize = 0;
                            epad epadVar = null;
                            while (i9 < count && cursorA4.moveToNext()) {
                                if (epadVar == null) {
                                    epadVar = (epad) epae.a.createBuilder();
                                }
                                bacrVarA2.e(cursorA4);
                                eowd eowdVarK2 = ((cehg) cfdbVar.k.b()).k(bacrVarA2, epacVar.f);
                                serializedSize += eowdVarK2.getSerializedSize();
                                if (serializedSize >= iA || ((epae) epadVar.instance).b.size() + i5 >= iIntValue) {
                                    cfdaVar.a((epae) epadVar.build(), cursorA4.isLast());
                                    cursorA4.moveToPrevious();
                                    epadVar = null;
                                    serializedSize = 0;
                                } else {
                                    epadVar.copyOnWrite();
                                    epae epaeVar = (epae) epadVar.instance;
                                    eowdVarK2.getClass();
                                    evtg evtgVar2 = epaeVar.b;
                                    if (!evtgVar2.c()) {
                                        epaeVar.b = evsn.mutableCopy(evtgVar2);
                                    }
                                    epaeVar.b.add(eowdVarK2);
                                    i9++;
                                }
                                i5 = 1;
                            }
                            if (epadVar != null) {
                                if (cursorA4.moveToNext()) {
                                    bacrVarA2.e(cursorA4);
                                    String str2 = bacrVarA2.c;
                                    if (str2 != null) {
                                        epadVar.copyOnWrite();
                                        epae epaeVar2 = (epae) epadVar.instance;
                                        epae epaeVar3 = epae.a;
                                        epaeVar2.c = str2;
                                    }
                                }
                                cfdaVar.a((epae) epadVar.build(), true);
                            }
                            return eijuVarE2;
                        case 10:
                            cfdbVar.o((eoyb) evsn.parseFrom(eoyb.a, evqsVar2), eoxeVar3, ezjjVar2, ezolVar5, bvksVar2);
                            return eijuVarE2;
                        case 11:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 33:
                        default:
                            epby epbyVarB6 = epby.b(eoxeVar3.c);
                            if (epbyVarB6 == null) {
                                epbyVarB6 = epby.UNRECOGNIZED;
                            }
                            throw new IllegalArgumentException("Unrecognized request type " + epbyVarB6.a());
                        case 12:
                            final eoys eoysVar = (eoys) evsn.parseFrom(eoys.a, evqsVar2, evrr.a());
                            ezol ezolVar7 = ((cdio) cfdbVar.X.b()).a() ? bvksVar2.d : ezolVar5;
                            cfki cfkiVar = (cfki) cfdbVar.d.b();
                            String strB = ((cehg) cfdbVar.k.b()).B(eoxeVar3.b, ezolVar7);
                            eoysVar.getClass();
                            strB.getClass();
                            return auvw.c(cfkiVar.a, fcyi.a, fdjz.a, new cfkh(cfkiVar, eoysVar, strB, null)).h(new ejvr() { // from class: cfbl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    cfke cfkeVar = (cfke) obj2;
                                    int i10 = cfkeVar.b;
                                    if (i10 != 3) {
                                        eoyt eoytVar = (eoyt) eoyv.a.createBuilder();
                                        eoytVar.copyOnWrite();
                                        ((eoyv) eoytVar.instance).d = eoyu.a(i10);
                                        return eoytVar.build();
                                    }
                                    final bvks bvksVar3 = bvksVar2;
                                    final ezjj ezjjVar3 = ezjjVar2;
                                    final ezol ezolVar8 = ezolVar5;
                                    final eoxe eoxeVar4 = eoxeVar3;
                                    final eoys eoysVar2 = eoysVar;
                                    final cfdb cfdbVar2 = cfdbVar;
                                    ConversationId conversationId = cfkeVar.a;
                                    conversationId.getClass();
                                    final ConversationIdType conversationIdTypeA = ajwb.a(conversationId);
                                    eijx.f(new Runnable() { // from class: cfbn
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final ArrayList arrayList2 = (ArrayList) Collection.EL.stream(eoysVar2.b).map(new Function() { // from class: cfaj
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj3) {
                                                    eowf eowfVar = (eowf) obj3;
                                                    ejxr ejxrVar = cfdb.a;
                                                    return eowfVar.d.isEmpty() ? bbbd.b(eowfVar.c) : bbbd.b(eowfVar.d);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).filter(new Predicate() { // from class: cfak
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
                                                    return Objects.nonNull((ParticipantsTable.BindData) obj3);
                                                }
                                            }).collect(Collectors.toCollection(new cfal()));
                                            final eoyt eoytVar2 = (eoyt) eoyv.a.createBuilder();
                                            final cfdb cfdbVar3 = cfdbVar2;
                                            cexq cexqVar = cfdbVar3.L;
                                            final ConversationIdType conversationIdType = conversationIdTypeA;
                                            eiju eijuVarB = cexqVar.b(conversationIdType);
                                            eooz eoozVar = new eooz() { // from class: cfbb
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    eiju eijuVarE3;
                                                    ekgb ekgbVar = (ekgb) obj3;
                                                    final cfdb cfdbVar4 = cfdbVar3;
                                                    fcsu fcsuVar4 = cfdbVar4.s;
                                                    bapl baplVar = (bapl) fcsuVar4.b();
                                                    ConversationIdType conversationIdType2 = conversationIdType;
                                                    final bajf bajfVarA = baplVar.a(conversationIdType2);
                                                    final eoyt eoytVar3 = eoytVar2;
                                                    if (bajfVarA == null) {
                                                        eoytVar3.copyOnWrite();
                                                        eoyv eoyvVar = (eoyv) eoytVar3.instance;
                                                        eoyv eoyvVar2 = eoyv.a;
                                                        eoyvVar.d = eoyu.a(4);
                                                        return eork.i((eoyv) eoytVar3.build());
                                                    }
                                                    if (bajfVarA.K().d()) {
                                                        ekrg ekrgVar2 = cfdb.c;
                                                        ekrw ekrwVarE2 = ekrgVar2.e();
                                                        ekrz ekrzVar2 = eksq.a;
                                                        ekrwVarE2.X(ekrzVar2, "BugleNetwork");
                                                        ekrd ekrdVar3 = (ekrd) ekrwVarE2;
                                                        ekrdVar3.X(cqnc.s, conversationIdType2);
                                                        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "handleOnGetOrCreateConversationSucceeded", 2104, "DittoChannelRequestHandlerV2.java")).q("Unarchive");
                                                        cfdbVar4.f.a(conversationIdType2, bvdk.UNARCHIVED, elka.CONVERSATION_FROM_WEB_ACTION);
                                                        bajf bajfVarA2 = ((bapl) fcsuVar4.b()).a(conversationIdType2);
                                                        if (bajfVarA2 == null) {
                                                            ekrw ekrwVarJ = ekrgVar2.j();
                                                            ekrwVarJ.X(ekrzVar2, "BugleNetwork");
                                                            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "handleOnGetOrCreateConversationSucceeded", 2114, "DittoChannelRequestHandlerV2.java")).q("ConversationData after archive is null");
                                                            eoytVar3.copyOnWrite();
                                                            eoyv eoyvVar3 = (eoyv) eoytVar3.instance;
                                                            eoyv eoyvVar4 = eoyv.a;
                                                            eoyvVar3.d = eoyu.a(4);
                                                            return eork.i((eoyv) eoytVar3.build());
                                                        }
                                                        bajfVarA = bajfVarA2;
                                                    }
                                                    final List list = arrayList2;
                                                    boolean z = list.size() > 1;
                                                    if (z) {
                                                        eijuVarE3 = ((cjpo) cfdbVar4.af.b()).b(bajfVarA.f()).i(new eooz() { // from class: cfbr
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj4) {
                                                                if (((Boolean) obj4).booleanValue()) {
                                                                    List list2 = list;
                                                                    final cfdb cfdbVar5 = cfdbVar4;
                                                                    return eijx.a((Iterable) Collection.EL.stream(list2).map(new Function() { // from class: cfba
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        /* renamed from: andThen */
                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                            return Function$CC.$default$andThen(this, function);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        public final Object apply(Object obj5) {
                                                                            cfdb cfdbVar6 = cfdbVar5;
                                                                            return cfdbVar6.g(cfdbVar6.P.q((ParticipantsTable.BindData) obj5));
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                            return Function$CC.$default$compose(this, function);
                                                                        }
                                                                    }).collect(Collectors.toCollection(new cfal()))).h(new ejvr() { // from class: cfbc
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.ejvr
                                                                        public final Object apply(Object obj5) {
                                                                            ejxr ejxrVar = cfdb.a;
                                                                            return Boolean.valueOf(Collection.EL.stream((List) obj5).allMatch(new Predicate() { // from class: cfcr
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
                                                                                public final boolean test(Object obj6) {
                                                                                    ejxr ejxrVar2 = cfdb.a;
                                                                                    return ((Boolean) obj6).booleanValue();
                                                                                }
                                                                            }));
                                                                        }
                                                                    }, cfdbVar5.w).e(Exception.class, new ejvr() { // from class: cfbd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.ejvr
                                                                        public final Object apply(Object obj5) {
                                                                            ekrw ekrwVarJ2 = cfdb.c.j();
                                                                            ekrwVarJ2.X(eksq.a, "BugleNetwork");
                                                                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g((Exception) obj5)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "determineAreAllRcsInternal", 2246, "DittoChannelRequestHandlerV2.java")).q("Failed to get RCS capabilities of all users, not creating group RCS");
                                                                            return false;
                                                                        }
                                                                    }, eoqg.a);
                                                                }
                                                                ekrw ekrwVarE3 = cfdb.c.e();
                                                                ekrwVarE3.X(eksq.a, "BugleNetwork");
                                                                ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "determineAreAllRcsInternal", 2230, "DittoChannelRequestHandlerV2.java")).q("Group not RCS because RCS services haven't connected");
                                                                return eijx.e(false);
                                                            }
                                                        }, cfdbVar4.w);
                                                    } else {
                                                        badt badtVar = (badt) bajfVarA;
                                                        eijuVarE3 = eijx.e(Boolean.valueOf(badtVar.b.a(((alrj) badtVar.a.b()).q((ParticipantsTable.BindData) list.get(0))).g()));
                                                    }
                                                    final int iA2 = z ? 7 : csyi.a(((ParticipantsTable.BindData) list.get(0)).t());
                                                    eork.r(eijuVarE3, auwc.a(new cqob(new Consumer() { // from class: cfcp
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Consumer
                                                        /* renamed from: accept */
                                                        public final void z(Object obj4) {
                                                            cfdb cfdbVar5 = cfdbVar4;
                                                            ajhd ajhdVar = (ajhd) cfdbVar5.o.b();
                                                            List list2 = list;
                                                            bajf bajfVar = bajfVarA;
                                                            ajhdVar.as(bajfVar.J(), elka.CONVERSATION_FROM_WEB_ACTION, list2.size(), !bajfVar.B(), null, ((Boolean) obj4).booleanValue(), false, bajfVar.E(), cfdbVar5.M.d(list2), bajfVar.P(), iA2, bajfVar.D(), bvdk.h(bajfVar.K()));
                                                            if (((Boolean) ((cczi) ajkb.c.get()).e()).booleanValue()) {
                                                                ((ajjx) cfdbVar5.aa.b()).c(!bajfVar.B());
                                                            }
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                        }
                                                    })), eoqg.a);
                                                    return ((cehg) cfdbVar4.k.b()).f(bajfVarA, ekgbVar).h(new ejvr() { // from class: cfcq
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj4) {
                                                            eowm eowmVar = (eowm) obj4;
                                                            ejxr ejxrVar = cfdb.a;
                                                            eoyt eoytVar4 = eoytVar3;
                                                            eoytVar4.copyOnWrite();
                                                            eoyv eoyvVar5 = (eoyv) eoytVar4.instance;
                                                            eoyv eoyvVar6 = eoyv.a;
                                                            eowmVar.getClass();
                                                            eoyvVar5.c = eowmVar;
                                                            eoyvVar5.b |= 1;
                                                            eoytVar4.copyOnWrite();
                                                            ((eoyv) eoytVar4.instance).d = eoyu.a(3);
                                                            return (eoyv) eoytVar4.build();
                                                        }
                                                    }, cfdbVar4.w);
                                                }
                                            };
                                            eosc eoscVar = cfdbVar3.x;
                                            eiju eijuVarI = eijuVarB.i(eoozVar, eoscVar);
                                            final eoxe eoxeVar5 = eoxeVar4;
                                            final ezol ezolVar9 = ezolVar8;
                                            final ezjj ezjjVar4 = ezjjVar3;
                                            final bvks bvksVar4 = bvksVar3;
                                            eijuVarI.i(new eooz() { // from class: cfbm
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    boolean zBooleanValue = ((Boolean) ((cczi) bvfd.o.get()).e()).booleanValue();
                                                    final cfdb cfdbVar4 = cfdbVar3;
                                                    final eoxe eoxeVar6 = eoxeVar5;
                                                    final ezol ezolVar10 = ezolVar9;
                                                    final ezjj ezjjVar5 = ezjjVar4;
                                                    eoyt eoytVar3 = eoytVar2;
                                                    final bvks bvksVar5 = bvksVar4;
                                                    if (!zBooleanValue) {
                                                        return cfdbVar4.i(eoytVar3.build(), eoxeVar6, ezolVar10, ezjjVar5, true, 1, bvksVar5);
                                                    }
                                                    cezf cezfVar = (cezf) cfdbVar4.U.b();
                                                    final eoyv eoyvVar = (eoyv) eoytVar3.build();
                                                    final ArrayList arrayList3 = new ArrayList();
                                                    eowm eowmVar = eoyvVar.c;
                                                    if (eowmVar == null) {
                                                        eowmVar = eowm.a;
                                                    }
                                                    arrayList3.add(cezfVar.d(eowmVar, 2));
                                                    return eijx.l(arrayList3).a(new Callable() { // from class: ceyj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.concurrent.Callable
                                                        public final Object call() {
                                                            eoyt eoytVar4 = (eoyt) eoyvVar.toBuilder();
                                                            eoytVar4.copyOnWrite();
                                                            eoyv eoyvVar2 = (eoyv) eoytVar4.instance;
                                                            eoyvVar2.c = null;
                                                            eoyvVar2.b &= -2;
                                                            eowm eowmVar2 = (eowm) eork.q((Future) arrayList3.get(0));
                                                            eoytVar4.copyOnWrite();
                                                            eoyv eoyvVar3 = (eoyv) eoytVar4.instance;
                                                            eowmVar2.getClass();
                                                            eoyvVar3.c = eowmVar2;
                                                            eoyvVar3.b |= 1;
                                                            return (eoyv) eoytVar4.build();
                                                        }
                                                    }, cezfVar.b).i(new eooz() { // from class: cfcd
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            return cfdbVar4.i((eoyv) obj4, eoxeVar6, ezolVar10, ezjjVar5, true, 1, bvksVar5);
                                                        }
                                                    }, cfdbVar4.x);
                                                }
                                            }, eoscVar).k(auvh.b(), eoqg.a);
                                        }
                                    }, cfdbVar2.x).k(auvh.b(), eoqg.a);
                                    return evrl.a;
                                }
                            }, eoqg.a);
                        case 13:
                            epbr epbrVar = (epbr) evsn.parseFrom(epbr.a, evqsVar2);
                            if (epbrVar.b.isEmpty()) {
                                ekrw ekrwVarJ = cfdb.c.j();
                                ekrwVarJ.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "markConversationRead", 2276, "DittoChannelRequestHandlerV2.java")).q("Cannot mark a conversation with empty conversationId as read");
                                epbtVar = epbt.a;
                            } else {
                                cfdbVar.I.i(barn.b(epbrVar.b), bary.b(epbrVar.c));
                                epbtVar = epbt.a;
                            }
                            return eijx.e(epbtVar);
                        case 18:
                            final epfv epfvVar = (epfv) evsn.parseFrom(epfv.a, evqsVar2, evrr.a());
                            int iA2 = epfu.a(epfvVar.e);
                            if (iA2 != 0 && iA2 == 2 && (epfvVar.b & 1) == 0) {
                                epfw epfwVar = (epfw) epfx.a.createBuilder();
                                epfwVar.copyOnWrite();
                                ((epfx) epfwVar.instance).d = true;
                                return eijx.e((epfx) epfwVar.build());
                            }
                            ConversationIdType conversationIdTypeB = barn.b(epfvVar.f);
                            if (!conversationIdTypeB.b() || (epfvVar.b & 2) == 0) {
                                return cfdbVar.k(conversationIdTypeB, epfvVar);
                            }
                            ekrw ekrwVarH4 = cfdb.c.h();
                            ekrwVarH4.X(eksq.a, "BugleNetwork");
                            ((ekrd) ((ekrd) ekrwVarH4).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "updateConversationWithRequestType", 2297, "DittoChannelRequestHandlerV2.java")).q("conversationId is empty, trying to update the conversation using other ids instead");
                            ceeh ceehVar = (ceeh) cfdbVar.ae.b();
                            epqd epqdVar = epfvVar.g;
                            if (epqdVar == null) {
                                epqdVar = epqd.a;
                            }
                            return ceehVar.a(epqdVar).i(new eooz() { // from class: cfbz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    return cfdbVar.k((ConversationIdType) obj2, epfvVar);
                                }
                            }, cfdbVar.x);
                        case 19:
                            long j = ((eozb) evsn.parseFrom(eozb.a, evqsVar2, evrr.a())).b;
                            if (j > 0) {
                                if (j < cfdbVar.u.c(ezolVar6)) {
                                    ekrw ekrwVarH5 = cfdb.c.h();
                                    ekrwVarH5.X(eksq.a, "BugleNetwork");
                                    ((ekrd) ((ekrd) ekrwVarH5).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getResponseFromRequestLegacy", 1035, "DittoChannelRequestHandlerV2.java")).t("Ignore the outdated GetUpdatesRequest, requestId= %s", eoxeVar3.b);
                                    ((ains) cfdbVar.A.b()).c("Bugle.Ditto.GetUpdatesRequest.Ignored.Counts");
                                    return eijuVarE2;
                                }
                                eieu eieuVarK = eiiy.k("DittoDesktops#updateStoredGetUpdatesRequestTimeMillis");
                                try {
                                    String[] strArr = bpab.a;
                                    bozy bozyVar = new bozy();
                                    bozyVar.al();
                                    bozyVar.ap("updateStoredGetUpdatesRequestTimeMillis");
                                    int iIntValue2 = bpab.c().intValue();
                                    int iIntValue3 = bpab.c().intValue();
                                    if (iIntValue3 < 60540) {
                                        dqru.x("get_updates_request_time_millis", iIntValue3);
                                    }
                                    if (iIntValue2 >= 60540) {
                                        bozyVar.a.put("get_updates_request_time_millis", Long.valueOf(j));
                                    }
                                    bozyVar.f(new Function() { // from class: bvkc
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            bpaa bpaaVar = (bpaa) obj2;
                                            cqce cqceVar = bvkr.a;
                                            bpaaVar.b(ezolVar6.c);
                                            return bpaaVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    bozyVar.b().e();
                                    eieuVarK.close();
                                } finally {
                                }
                            }
                            ((bvfj) cfdbVar.Q.b()).b(ezolVar6).e(Exception.class, new ejvr() { // from class: cfai
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ekrw ekrwVarJ2 = cfdb.c.j();
                                    ekrwVarJ2.X(eksq.a, "BugleNetwork");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g((Exception) obj2)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "updateDittoLastPushTimeMillisForClient", 1217, "DittoChannelRequestHandlerV2.java")).q("setDittoLastPushTimeMillis did not complete successfully");
                                    return null;
                                }
                            }, cfdbVar.w);
                            ((bvit) cfdbVar.C.b()).k(ezolVar6, eoxeVar3.b);
                            cfdbVar.q.a(ezolVar5, ((cdio) cfdbVar.X.b()).a() ? Optional.of(bvksVar2) : Optional.empty(), eoxeVar3.b);
                            return eijuVarE2;
                        case 20:
                            return eijx.e(eovh.a);
                        case 25:
                            final ConversationIdType conversationIdTypeB2 = barn.b(((eoyj) evsn.parseFrom(eoyj.a, evqsVar2, evrr.a())).b);
                            ezol ezolVar8 = ((cdio) cfdbVar.X.b()).a() ? bvksVar2.d : ezolVar5;
                            final bajf bajfVarA = ((bapl) cfdbVar.s.b()).a(conversationIdTypeB2);
                            if (bajfVarA != null) {
                                fcsu fcsuVar4 = cfdbVar.k;
                                final int I = ((cehg) fcsuVar4.b()).I(bajfVarA);
                                auvh.h(((cehg) fcsuVar4.b()).g(bajfVarA).i(new eooz() { // from class: cfbk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        int i10;
                                        cedt cedtVar = (cedt) obj2;
                                        eows eowsVarA = cedtVar.a();
                                        bajf bajfVar = bajfVarA;
                                        final boolean z = eowsVarA == eows.RCS && bajfVar.D();
                                        final int i11 = I;
                                        final ConversationIdType conversationIdType = conversationIdTypeB2;
                                        final eoyk eoykVar = (eoyk) eoym.a.createBuilder();
                                        String strA = conversationIdType.a();
                                        eoykVar.copyOnWrite();
                                        eoym eoymVar = (eoym) eoykVar.instance;
                                        strA.getClass();
                                        eoymVar.b = strA;
                                        eoykVar.copyOnWrite();
                                        ((eoym) eoykVar.instance).d = eowq.a(i11);
                                        eows eowsVarA2 = cedtVar.a();
                                        eoykVar.copyOnWrite();
                                        ((eoym) eoykVar.instance).c = eowsVarA2.a();
                                        eoykVar.copyOnWrite();
                                        ((eoym) eoykVar.instance).e = z;
                                        eoykVar.copyOnWrite();
                                        ((eoym) eoykVar.instance).f = eoyl.a(3);
                                        ekrw ekrwVarE2 = cfdb.c.e();
                                        ekrwVarE2.X(eksq.a, "BugleNetwork");
                                        ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getConversationTypeAsync", 2921, "DittoChannelRequestHandlerV2.java")).I("Get conversation type: convo id=%s, convo type=%s, send mode=%s.", conversationIdType, Integer.valueOf(cedtVar.a().a()), Integer.valueOf(eowq.a(i11)));
                                        Optional optionalK = bajfVar.k();
                                        boolean z2 = cedtVar.b() && optionalK.isPresent();
                                        int i12 = z2 ? 2 : 1;
                                        final cfdb cfdbVar2 = cfdbVar;
                                        boolean zG = ((bvut) cfdbVar2.O.b()).g();
                                        if (zG) {
                                            i12++;
                                        }
                                        final bvks bvksVar3 = bvksVar2;
                                        final ezjj ezjjVar3 = ezjjVar2;
                                        final ezol ezolVar9 = ezolVar5;
                                        final eoxe eoxeVar4 = eoxeVar3;
                                        eiju eijuVarI = cfdbVar2.i(eoykVar.build(), eoxeVar4, ezolVar9, ezjjVar3, i12 == 1, 1, bvksVar3);
                                        eiju eijuVarE3 = eijx.e(null);
                                        if (z2) {
                                            alqm alqmVar = (alqm) optionalK.get();
                                            boolean z3 = i12 == 2;
                                            eiju eijuVarD = alqmVar.e().isPresent() ? cfdbVar2.Z.d((aubq) alqmVar.e().get()) : eiju.g(eork.i(assi.d()));
                                            ejvr ejvrVar2 = new ejvr() { // from class: cfas
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj3) {
                                                    ejxr ejxrVar = cfdb.a;
                                                    return ((assi) obj3).g() ? eows.RCS : eows.XMS;
                                                }
                                            };
                                            eoqg eoqgVar2 = eoqg.a;
                                            eiju eijuVarE4 = eijuVarD.h(ejvrVar2, eoqgVar2).e(Throwable.class, new ejvr() { // from class: cfat
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj3) {
                                                    ejxr ejxrVar = cfdb.a;
                                                    return eows.XMS;
                                                }
                                            }, eoqgVar2);
                                            final boolean z4 = z3;
                                            eooz eoozVar = new eooz() { // from class: cfau
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    eows eowsVar = (eows) obj3;
                                                    eoyk eoykVar2 = (eoyk) eoym.a.createBuilder();
                                                    String strA2 = conversationIdType.a();
                                                    eoykVar2.copyOnWrite();
                                                    eoym eoymVar2 = (eoym) eoykVar2.instance;
                                                    strA2.getClass();
                                                    eoymVar2.b = strA2;
                                                    eoykVar2.copyOnWrite();
                                                    ((eoym) eoykVar2.instance).c = eowsVar.a();
                                                    eoykVar2.copyOnWrite();
                                                    ((eoym) eoykVar2.instance).d = eowq.a(i11);
                                                    boolean z5 = false;
                                                    if (eowsVar == eows.RCS && z) {
                                                        z5 = true;
                                                    }
                                                    bvks bvksVar4 = bvksVar3;
                                                    boolean z6 = z4;
                                                    ezjj ezjjVar4 = ezjjVar3;
                                                    ezol ezolVar10 = ezolVar9;
                                                    eoxe eoxeVar5 = eoxeVar4;
                                                    cfdb cfdbVar3 = cfdbVar2;
                                                    eoykVar2.copyOnWrite();
                                                    ((eoym) eoykVar2.instance).e = z5;
                                                    eoykVar2.copyOnWrite();
                                                    ((eoym) eoykVar2.instance).f = eoyl.a(3);
                                                    return cfdbVar3.i(eoykVar2.build(), eoxeVar5, ezolVar10, ezjjVar4, z6, 2, bvksVar4);
                                                }
                                            };
                                            cfdbVar2 = cfdbVar2;
                                            conversationIdType = conversationIdType;
                                            eijuVarE3 = eijuVarE4.i(eoozVar, cfdbVar2.x);
                                            i10 = 2;
                                        } else {
                                            i10 = 1;
                                        }
                                        if (!zG) {
                                            return eijx.e(null);
                                        }
                                        final int i13 = i10 + 1;
                                        eijw eijwVarK = eijx.k(eijuVarI, eijuVarE3);
                                        eooy eooyVar = new eooy() { // from class: cfbw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooy
                                            public final ListenableFuture a() {
                                                return eiju.g(cfdbVar2.ai.a(conversationIdType).r());
                                            }
                                        };
                                        eosc eoscVar = cfdbVar2.x;
                                        final cfdb cfdbVar3 = cfdbVar2;
                                        return eijwVarK.b(eooyVar, eoscVar).i(new eooz() { // from class: cfby
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj3) {
                                                cfdb cfdbVar4 = cfdbVar3;
                                                bajf bajfVarA2 = ((bapl) cfdbVar4.s.b()).a(conversationIdType);
                                                if (bajfVarA2 == null) {
                                                    return eijx.e(null);
                                                }
                                                bvks bvksVar4 = bvksVar3;
                                                int i14 = i13;
                                                ezjj ezjjVar4 = ezjjVar3;
                                                ezol ezolVar10 = ezolVar9;
                                                eoxe eoxeVar5 = eoxeVar4;
                                                eoyk eoykVar2 = eoykVar;
                                                boolean zD = bajfVarA2.D();
                                                eoykVar2.copyOnWrite();
                                                eoym eoymVar2 = (eoym) eoykVar2.instance;
                                                eoym eoymVar3 = eoym.a;
                                                eoymVar2.e = zD;
                                                return cfdbVar4.i(eoykVar2.build(), eoxeVar5, ezolVar10, ezjjVar4, true, i14, bvksVar4).h(new ejvr() { // from class: cfbx
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj4) {
                                                        ejxr ejxrVar = cfdb.a;
                                                        return null;
                                                    }
                                                }, cfdbVar4.w);
                                            }
                                        }, eoscVar);
                                    }
                                }, cfdbVar.x));
                                return eijuVarE2;
                            }
                            ekrw ekrwVarJ2 = cfdb.c.j();
                            ekrwVarJ2.X(eksq.a, "BugleNetwork");
                            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getConversationTypeAsync", 2885, "DittoChannelRequestHandlerV2.java")).D("Failed to get conversation type because the conversation %s does not exist: %s", conversationIdTypeB2, ezolVar8.c);
                            eoyk eoykVar = (eoyk) eoym.a.createBuilder();
                            String strA = conversationIdTypeB2.a();
                            eoykVar.copyOnWrite();
                            eoym eoymVar = (eoym) eoykVar.instance;
                            strA.getClass();
                            eoymVar.b = strA;
                            eoykVar.copyOnWrite();
                            ((eoym) eoykVar.instance).f = eoyl.a(4);
                            cfdbVar.i(eoykVar.build(), eoxeVar3, ezolVar5, ezjjVar2, true, 1, bvksVar2);
                            return eijuVarE2;
                        case 26:
                            return cfdbVar.e((eoxx) evsn.parseFrom(eoxx.a, evqsVar2));
                        case 27:
                            epcd epcdVar = (epcd) evsn.parseFrom(epcd.a, evqsVar2);
                            String str3 = eoxeVar3.f;
                            final ezol ezolVar9 = ((cdio) cfdbVar.X.b()).a() ? bvksVar2.d : ezolVar5;
                            int i10 = epcdVar.b;
                            if (i10 == 0) {
                                i4 = 2;
                            } else if (i10 == 1) {
                                i4 = 3;
                            } else if (i10 != 2) {
                                i4 = 0;
                            }
                            if (i4 == 0) {
                                i4 = 1;
                            }
                            int i11 = i4 - 2;
                            if (i11 == 1) {
                                ekrw ekrwVarE2 = cfdb.c.e();
                                ekrwVarE2.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "notifyDittoActivity", 3196, "DittoChannelRequestHandlerV2.java")).t("Browser session with id=%s is active.", ezolVar9.c);
                                cfdbVar.D.b(true);
                            } else if (i11 == 2) {
                                if (epcdVar.c) {
                                    ekrw ekrwVarE3 = cfdb.c.e();
                                    ekrwVarE3.X(eksq.a, "BugleNetwork");
                                    ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "notifyDittoActivity", 3202, "DittoChannelRequestHandlerV2.java")).t("Browser session with id=%s was terminated.", ezolVar9.c);
                                    cfdbVar.s(ezolVar5, bvksVar2, 13);
                                } else if (cfdbVar.u.v(ezolVar9)) {
                                    bozw bozwVarA = bpab.a();
                                    bozwVarA.A("isPersistentDesktop");
                                    bozwVarA.f(new Function() { // from class: bvjy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            bpaa bpaaVar = (bpaa) obj2;
                                            cqce cqceVar = bvkr.a;
                                            bpaaVar.b(ezolVar9.c);
                                            int iIntValue4 = bpab.c().intValue();
                                            if (iIntValue4 < 58010) {
                                                dqru.x("is_persistent", iIntValue4);
                                            }
                                            bpaaVar.ap(new dqty("desktop.is_persistent", 1, 1));
                                            return bpaaVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    if (bozwVarA.b().U()) {
                                        ekrw ekrwVarE4 = cfdb.c.e();
                                        ekrwVarE4.X(eksq.a, "BugleNetwork");
                                        ((ekrd) ((ekrd) ekrwVarE4).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "notifyDittoActivity", 3209, "DittoChannelRequestHandlerV2.java")).t("Browser session with id=%s was interrupted but isn't the active browser or is persistent", ezolVar9.c);
                                    } else {
                                        ekrg ekrgVar2 = cfdb.c;
                                        ekrw ekrwVarE5 = ekrgVar2.e();
                                        ekrz ekrzVar2 = eksq.a;
                                        ekrwVarE5.X(ekrzVar2, "BugleNetwork");
                                        ((ekrd) ((ekrd) ekrwVarE5).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "notifyDittoActivity", 3217, "DittoChannelRequestHandlerV2.java")).t("Browser session with id=%s was interrupted.", ezolVar9.c);
                                        eygg eyggVar = cfdbVar.C;
                                        ((bvit) eyggVar.b()).n(ezolVar9, str3, bvis.SESSION_TEMPORARILY_INTERRUPTED);
                                        if (((bvit) eyggVar.b()).p()) {
                                            ekrw ekrwVarE6 = ekrgVar2.e();
                                            ekrwVarE6.X(ekrzVar2, "BugleNetwork");
                                            ((ekrd) ((ekrd) ekrwVarE6).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "notifyDittoActivity", 3225, "DittoChannelRequestHandlerV2.java")).q("At least one more active Browser session exists.");
                                        } else {
                                            ekrw ekrwVarE7 = ekrgVar2.e();
                                            ekrwVarE7.X(ekrzVar2, "BugleNetwork");
                                            ((ekrd) ((ekrd) ekrwVarE7).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "notifyDittoActivity", 3222, "DittoChannelRequestHandlerV2.java")).q("No more active Browser sessions.");
                                            cfdbVar.D.b(false);
                                        }
                                    }
                                }
                            }
                            return eijx.e(epcf.a);
                        case 28:
                            eovx eovxVar = (eovx) evsn.parseFrom(eovx.a, evqsVar2);
                            final eovy eovyVar = (eovy) eovz.a.createBuilder();
                            if (eovxVar.c.isEmpty() || TextUtils.isEmpty(eovxVar.b)) {
                                eovyVar.copyOnWrite();
                                ((eovz) eovyVar.instance).b = false;
                                return eijx.e((eovz) eovyVar.build());
                            }
                            try {
                                crlw crlwVar = (crlw) cfdbVar.G.b();
                                int color = Color.parseColor(eovxVar.c);
                                cqaz.k(color != 0);
                                TypedArray[] typedArrayArr = crlwVar.d;
                                int length = typedArrayArr[1].length();
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= length) {
                                        i12 = -1;
                                    } else if (typedArrayArr[1].getColor(i12, 0) != color) {
                                        i12++;
                                    }
                                }
                                if (i12 < 0) {
                                    eovyVar.copyOnWrite();
                                    ((eovz) eovyVar.instance).b = false;
                                    return eijx.e((eovz) eovyVar.build());
                                }
                                ParticipantColor participantColor = new ParticipantColor(1, i12, 0);
                                aypp ayppVar = cfdbVar.e;
                                String str4 = eovxVar.b;
                                cqaz.l(str4);
                                str4.getClass();
                                UpdateParticipantColorAction updateParticipantColorAction = new UpdateParticipantColorAction(((aykt) ayppVar).a, str4, participantColor);
                                SettableFuture settableFutureCreate = SettableFuture.create();
                                updateParticipantColorAction.G(new aypo(settableFutureCreate));
                                return eiju.g(settableFutureCreate).h(new ejvr() { // from class: cfbv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        ejxr ejxrVar = cfdb.a;
                                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                        eovy eovyVar2 = eovyVar;
                                        eovyVar2.copyOnWrite();
                                        eovz eovzVar = (eovz) eovyVar2.instance;
                                        eovz eovzVar2 = eovz.a;
                                        eovzVar.b = zBooleanValue;
                                        return (eovz) eovyVar2.build();
                                    }
                                }, eoqg.a);
                            } catch (IllegalArgumentException e4) {
                                ekrw ekrwVarI2 = cfdb.c.i();
                                ekrwVarI2.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e4)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "changeParticipantColor", (char) 3264, "DittoChannelRequestHandlerV2.java")).q("Couldn't change participant color.");
                                eovyVar.copyOnWrite();
                                ((eovz) eovyVar.instance).b = false;
                                return eijx.e((eovz) eovyVar.build());
                            }
                        case 29:
                            eozl eozlVar = (eozl) eozm.a.createBuilder();
                            boolean zG = cfdbVar.E.G();
                            eozlVar.copyOnWrite();
                            ((eozm) eozlVar.instance).b = zG;
                            return eijx.e((eozm) eozlVar.build());
                        case 30:
                            try {
                                epem epemVar = (epem) epen.a.createBuilder();
                                etyr etyrVar = (etyr) evsn.parseFrom(etyr.a, (byte[]) ccze.H.e());
                                epemVar.copyOnWrite();
                                epen epenVar2 = (epen) epemVar.instance;
                                etyrVar.getClass();
                                epenVar2.c = etyrVar;
                                epenVar2.b |= 1;
                                epenVar = (epen) epemVar.build();
                            } catch (evtj unused) {
                                epenVar = epen.a;
                            }
                            return eijx.e(epenVar);
                        case 31:
                            epam epamVar = (epam) evsn.parseFrom(epam.a, evqsVar2);
                            ebun ebunVar = (ebun) cfdbVar.F.b();
                            if ((epamVar.b & 1) != 0) {
                                eoxr eoxrVar = epamVar.c;
                                if (eoxrVar == null) {
                                    eoxrVar = eoxr.a;
                                }
                                String str5 = eoxrVar.b;
                                eoxr eoxrVar2 = epamVar.c;
                                if (eoxrVar2 == null) {
                                    eoxrVar2 = eoxr.a;
                                }
                                ebunVar.g(str5, eoxrVar2.c);
                            }
                            return eiju.g(ebunVar.b()).h(new ejvr() { // from class: cfcn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ejxr ejxrVar = cfdb.a;
                                    epan epanVar = (epan) epao.a.createBuilder();
                                    Stream map2 = Collection.EL.stream((List) obj2).map(new Function() { // from class: cfch
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj3) {
                                            return ((etyu) obj3).b;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    int i13 = ekgb.d;
                                    Iterable iterable = (Iterable) map2.collect(ekcv.a);
                                    epanVar.copyOnWrite();
                                    epao epaoVar = (epao) epanVar.instance;
                                    evtg evtgVar3 = epaoVar.b;
                                    if (!evtgVar3.c()) {
                                        epaoVar.b = evsn.mutableCopy(evtgVar3);
                                    }
                                    evpz.addAll(iterable, epaoVar.b);
                                    return (epao) epanVar.build();
                                }
                            }, cfdbVar.w).e(Throwable.class, new ejvr() { // from class: cfco
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ekrw ekrwVarJ3 = cfdb.c.j();
                                    ekrwVarJ3.X(eksq.a, "BugleNetwork");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g((Throwable) obj2)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "listFavoriteStickerPacks", (char) 2852, "DittoChannelRequestHandlerV2.java")).q("Failed to list favorite sticker packs");
                                    return epao.a;
                                }
                            }, eoqg.a);
                        case 32:
                            List listC2 = bwwc.c();
                            epav epavVar = (epav) epaw.a.createBuilder();
                            Iterator it = listC2.iterator();
                            while (it.hasNext()) {
                                String strM = ((btct) it.next()).m();
                                epavVar.copyOnWrite();
                                epaw epawVar = (epaw) epavVar.instance;
                                strM.getClass();
                                evtg evtgVar3 = epawVar.b;
                                if (!evtgVar3.c()) {
                                    epawVar.b = evsn.mutableCopy(evtgVar3);
                                }
                                epawVar.b.add(strM);
                            }
                            return eijx.e((epaw) epavVar.build());
                        case 34:
                            eoyo eoyoVar = (eoyo) evsn.parseFrom(eoyo.a, evqsVar2);
                            if (cfdbVar.ag.a()) {
                                MessageIdType messageIdTypeB2 = bary.b(eoyoVar.b);
                                String str6 = eoyoVar.c;
                                eoyp eoypVar = (eoyp) eoyq.a.createBuilder();
                                if (messageIdTypeB2.c() || TextUtils.isEmpty(str6)) {
                                    eoyqVar = (eoyq) eoypVar.build();
                                } else {
                                    bfrj bfrjVar = (bfrj) cfdbVar.S.a(messageIdTypeB2).p();
                                    try {
                                        if (!bfrjVar.moveToNext() || bfrjVar.n()) {
                                            ekrw ekrwVarJ3 = cfdb.c.j();
                                            ekrwVarJ3.X(eksq.a, "BugleNetwork");
                                            ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getFullSizeImage", 1561, "DittoChannelRequestHandlerV2.java")).t("Message %s no longer exists.", messageIdTypeB2);
                                        } else {
                                            baea baeaVarC = cfdbVar.y.c(bfrjVar);
                                            if (((Boolean) bvtw.a.e()).booleanValue()) {
                                                bvtz bvtzVar = (bvtz) cfdbVar.n.b();
                                                bvtx bvtxVar = (bvtx) bvty.a.createBuilder();
                                                bvtxVar.b(messageIdTypeB2.b());
                                                bvtzVar.a((bvty) bvtxVar.build());
                                            } else {
                                                cfdbVar.m.d(baeaVarC, str6).r();
                                            }
                                            epbl epblVarO = ((cehg) cfdbVar.k.b()).o(baeaVarC);
                                            eoypVar.copyOnWrite();
                                            eoyq eoyqVar2 = (eoyq) eoypVar.instance;
                                            epblVarO.getClass();
                                            eoyqVar2.c = epblVarO;
                                            eoyqVar2.b |= 1;
                                        }
                                        eoyqVar = (eoyq) eoypVar.build();
                                        bfrjVar.close();
                                    } finally {
                                    }
                                }
                            } else {
                                MessageIdType messageIdTypeB3 = bary.b(eoyoVar.b);
                                String str7 = eoyoVar.c;
                                eoyp eoypVar2 = (eoyp) eoyq.a.createBuilder();
                                if (messageIdTypeB3.c() || TextUtils.isEmpty(str7)) {
                                    eoyqVar = (eoyq) eoypVar2.build();
                                } else {
                                    bgvb bgvbVar = (bgvb) cfdbVar.R.b(messageIdTypeB3).p();
                                    try {
                                        if (bgvbVar.moveToNext()) {
                                            baea baeaVarE = cfdbVar.y.e(bgvbVar);
                                            if (((Boolean) bvtw.a.e()).booleanValue()) {
                                                bvtz bvtzVar2 = (bvtz) cfdbVar.n.b();
                                                bvtx bvtxVar2 = (bvtx) bvty.a.createBuilder();
                                                bvtxVar2.b(messageIdTypeB3.b());
                                                bvtzVar2.a((bvty) bvtxVar2.build());
                                            } else {
                                                cfdbVar.m.d(baeaVarE, str7).r();
                                            }
                                            epbl epblVarO2 = ((cehg) cfdbVar.k.b()).o(baeaVarE);
                                            eoypVar2.copyOnWrite();
                                            eoyq eoyqVar3 = (eoyq) eoypVar2.instance;
                                            epblVarO2.getClass();
                                            eoyqVar3.c = epblVarO2;
                                            eoyqVar3.b |= 1;
                                        } else {
                                            ekrw ekrwVarJ4 = cfdb.c.j();
                                            ekrwVarJ4.X(eksq.a, "BugleNetwork");
                                            ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getFullSizeImageLegacy", 1598, "DittoChannelRequestHandlerV2.java")).t("Message %s no longer exists.", messageIdTypeB3);
                                        }
                                        eoyqVar = (eoyq) eoypVar2.build();
                                        bgvbVar.close();
                                    } finally {
                                    }
                                }
                            }
                            return eijx.e(eoyqVar);
                        case 35:
                            cfdbVar.p((eoyx) evsn.parseFrom(eoyx.a, evqsVar2), eoxeVar3, ezjjVar2, ezolVar5, bvksVar2);
                            return eijuVarE2;
                    }
                }
            }, this.x).h(new ejvr() { // from class: cfav
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    return Optional.of((evuh) obj2);
                }
            }, eoqg.a);
        }
        return eijuVarE.i(new eooz() { // from class: cfca
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj2) {
                Optional optional = (Optional) obj2;
                if (!optional.isPresent() || evrl.a.equals(optional.get())) {
                    return eijx.e(true);
                }
                bvks bvksVar2 = bvksVar;
                ezjj ezjjVar2 = ezjjVar;
                ezol ezolVar42 = ezolVar;
                return this.a.i((evuh) optional.get(), eoxeVar, ezolVar42, ezjjVar2, true, 1, bvksVar2);
            }
        }, this.x);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju g(alqm alqmVar) {
        return (eiju) alqmVar.e().map(new Function() { // from class: cfck
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cfdb cfdbVar = this.a;
                return cfdbVar.Y.d((aubq) obj).h(new ejvr() { // from class: cfbh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        return Boolean.valueOf(((assi) obj2).g());
                    }
                }, cfdbVar.w);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElseGet(new Supplier() { // from class: cfcl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                ejxr ejxrVar = cfdb.a;
                return eijx.e(false);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju h(eoxx eoxxVar, final aubq aubqVar) {
        final bwvc bwvcVar = (bwvc) bwvf.a.createBuilder();
        elyd elydVar = elyd.DITTO_CONTACT_PICKER_SELECT_CONTACT;
        bwvcVar.copyOnWrite();
        bwvf bwvfVar = (bwvf) bwvcVar.instance;
        bwvfVar.e = elydVar.m;
        bwvfVar.b |= 1;
        bwvd bwvdVar = (bwvd) bwve.a.createBuilder();
        bwvdVar.a(aubqVar);
        bwve bwveVar = (bwve) bwvdVar.build();
        bwvcVar.copyOnWrite();
        bwvf bwvfVar2 = (bwvf) bwvcVar.instance;
        bwveVar.getClass();
        bwvfVar2.d = bwveVar;
        bwvfVar2.c = 1;
        chtk chtkVar = (chtk) this.as.b();
        epes epesVar = eoxxVar.d;
        if (epesVar == null) {
            epesVar = epes.a;
        }
        eiju eijuVarH = chtkVar.g(epesVar.c).h(new ejvr() { // from class: cfaz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                aubq aubqVar2 = (aubq) obj;
                ejxr ejxrVar = cfdb.a;
                bwvc bwvcVar2 = bwvcVar;
                bwvcVar2.copyOnWrite();
                bwvf bwvfVar3 = (bwvf) bwvcVar2.instance;
                bwvf bwvfVar4 = bwvf.a;
                aubqVar2.getClass();
                bwvfVar3.f = aubqVar2;
                bwvfVar3.b |= 2;
                return (bwvf) bwvcVar2.build();
            }
        }, eoqg.a);
        eooz eoozVar = new eooz() { // from class: cfam
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((bwuv) this.a.T.b()).b((bwvf) obj);
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.w;
        return eijuVarH.i(eoozVar, scheduledExecutorService).h(new ejvr() { // from class: cfan
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                java.util.Collection collection;
                bwvh bwvhVar = (bwvh) obj;
                ejxr ejxrVar = cfdb.a;
                if (bwvhVar == null) {
                    collection = ekon.a;
                } else {
                    final aubq aubqVar2 = aubqVar;
                    collection = (ekhx) Collection.EL.stream(bwvhVar.b).filter(new Predicate() { // from class: cfao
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
                            ejxr ejxrVar2 = cfdb.a;
                            aubq aubqVar3 = ((bwvb) obj2).d;
                            if (aubqVar3 == null) {
                                aubqVar3 = aubq.a;
                            }
                            return aubqVar3.equals(aubqVar2);
                        }
                    }).flatMap(new Function() { // from class: cfap
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            ejxr ejxrVar2 = cfdb.a;
                            return Collection.EL.stream(new evsz(((bwvb) obj2).e, bwvb.a));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(ekcv.b);
                }
                boolean z = false;
                if (collection.contains(bwva.ONE_ON_ONE_ENCRYPTION) && collection.contains(bwva.GROUP_ENCRYPTION)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }, scheduledExecutorService);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju i(final evuh evuhVar, eoxe eoxeVar, final ezol ezolVar, final ezjj ezjjVar, final boolean z, final int i, bvks bvksVar) {
        bvks bvksVar2;
        final ezol ezolVar2;
        this.z.c("Bugle.Ditto.Responses");
        evuhVar.getClass();
        final epby epbyVarL = l(eoxeVar);
        if (epbyVarL != epby.SETTINGS_UPDATE) {
            return c(evuhVar, ezolVar, eoxeVar.b, ezjjVar, z, i, epbyVarL, bvksVar);
        }
        final String str = eoxeVar.b;
        if (((cdio) this.X.b()).a()) {
            bvksVar2 = bvksVar;
            ezolVar2 = bvksVar2.d;
        } else {
            bvksVar2 = bvksVar;
            ezolVar2 = ezolVar;
        }
        final bvks bvksVar3 = bvksVar2;
        return this.u.j(new Function() { // from class: cfbf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bvix bvixVar = (bvix) obj;
                boolean zEquals = bvixVar.d().equals(ezolVar2);
                cfdb cfdbVar = this.a;
                if (!zEquals) {
                    bvin bvinVar = cfdbVar.q;
                    fcsu fcsuVar = cfdbVar.X;
                    return bvinVar.a(((cdio) fcsuVar.b()).a() ? bvixVar.c().a : bvixVar.d(), ((cdio) fcsuVar.b()).a() ? Optional.of(bvixVar.c()) : Optional.empty(), bvixVar.e()).h(new ejvr() { // from class: cfcy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            ejxr ejxrVar = cfdb.a;
                            return true;
                        }
                    }, eoqg.a);
                }
                bvks bvksVar4 = bvksVar3;
                epby epbyVar = epbyVarL;
                int i2 = i;
                boolean z2 = z;
                ezjj ezjjVar2 = ezjjVar;
                return cfdbVar.c(evuhVar, ezolVar, str, ezjjVar2, z2, i2, epbyVar, bvksVar4);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).h(new ejvr() { // from class: cfbg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ejxr ejxrVar = cfdb.a;
                return true;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju j(final cfeg cfegVar, final String str, final ezol ezolVar, bvks bvksVar) {
        if (((cdio) this.X.b()).a()) {
            ezolVar = bvksVar.d;
        }
        fcsu fcsuVar = this.ao;
        if (((Optional) fcsuVar.b()).isEmpty()) {
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleNetwork");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "sendDittoResponseWithRpcHandler", 1465, "DittoChannelRequestHandlerV2.java")).q("DittoRetryExecutor is not available on this device.");
            return eijx.d(new UnsupportedOperationException("DittoRetryExecutor is not available on this device."));
        }
        eiju eijuVarA = ((cfya) ((Optional) fcsuVar.b()).get()).a(cfegVar);
        ejvr ejvrVar = new ejvr() { // from class: cfag
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ezjn ezjnVar = (ezjn) obj;
                if (ezjnVar != null) {
                    ezol ezolVar2 = ezolVar;
                    cfeg cfegVar2 = cfegVar;
                    String str2 = str;
                    cfdb cfdbVar = this.a;
                    ekrg ekrgVar = cfdb.c;
                    ekrw ekrwVarE = ekrgVar.e();
                    ekrz ekrzVar = eksq.a;
                    ekrwVarE.X(ekrzVar, "BugleNetwork");
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "sendDittoResponseWithRpcHandler", 1476, "DittoChannelRequestHandlerV2.java");
                    fcsu fcsuVar2 = cfdbVar.k;
                    cehg cehgVar = (cehg) fcsuVar2.b();
                    String str3 = cfegVar2.c;
                    ekrdVar.D("Ditto response returned result: %s %s", ezjnVar, cehgVar.A(str2, str3, ezolVar2));
                    ekrw ekrwVarH = ekrgVar.h();
                    ekrwVarH.X(ekrzVar, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "sendDittoResponseWithRpcHandler", 1483, "DittoChannelRequestHandlerV2.java")).t("Sent ditto response for request: %s", ((cehg) fcsuVar2.b()).A(str2, str3, ezolVar2));
                }
                return true;
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.w;
        return eijuVarA.h(ejvrVar, scheduledExecutorService).e(fbtf.class, new ejvr() { // from class: cfah
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekrw ekrwVarJ2 = cfdb.c.j();
                ekrwVarJ2.X(eksq.a, "BugleNetwork");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g((fbtf) obj)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "sendDittoResponseWithRpcHandler", 1495, "DittoChannelRequestHandlerV2.java")).t("Ditto response to request threw exception %s", ((cehg) this.a.k.b()).A(str, cfegVar.c, ezolVar));
                return false;
            }
        }, scheduledExecutorService);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju k(final ConversationIdType conversationIdType, epfv epfvVar) {
        int iA = epfu.a(epfvVar.e);
        if (iA == 0) {
            iA = 1;
        }
        final ParticipantsTable.BindData bindData = null;
        cpkr cpkrVar = null;
        switch (iA - 2) {
            case 1:
                avnh avnhVar = this.an;
                elka elkaVar = elka.CONVERSATION_FROM_WEB_ACTION;
                avnk avnkVarF = avnl.f();
                avnkVarF.b(conversationIdType);
                avnkVarF.c(Long.MAX_VALUE);
                avnkVarF.f(elkaVar);
                eiju eijuVarG = eiju.g(avnhVar.a(avnkVarF.a()));
                ejvr ejvrVar = new ejvr() { // from class: cfbp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ejxr ejxrVar = cfdb.a;
                        return true;
                    }
                };
                eoqg eoqgVar = eoqg.a;
                return eijuVarG.h(ejvrVar, eoqgVar).e(Throwable.class, new ejvr() { // from class: cfbq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ekrw ekrwVarI = cfdb.c.i();
                        ekrwVarI.X(eksq.a, "BugleNetwork");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g((Throwable) obj)).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "deleteConversationAndNotify", (char) 2421, "DittoChannelRequestHandlerV2.java")).q("Couldn't delete the conversation.");
                        return false;
                    }
                }, eoqgVar).h(new cfaq(), eoqgVar);
            case 2:
                List<ParticipantsTable.BindData> listK = ((bakt) this.ak.a.b()).K(conversationIdType);
                ArrayList<ParticipantsTable.BindData> arrayList = new ArrayList();
                for (ParticipantsTable.BindData bindData2 : listK) {
                    if (bindData2.r() == -2) {
                        arrayList.add(bindData2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList.size();
                for (ParticipantsTable.BindData bindData3 : arrayList) {
                    if (bindData3.X()) {
                        arrayList2.add(bindData3);
                    }
                    if (bindData3.aa()) {
                        csdn csdnVarA = csdm.a(bindData3.o());
                        if (csdnVarA.e()) {
                            arrayList3.add(bindData3);
                        } else if (csdnVarA.f()) {
                            arrayList4.add(bindData3);
                        }
                    }
                }
                if (size == 1 && !arrayList2.isEmpty()) {
                    bindData = (ParticipantsTable.BindData) arrayList2.get(0);
                } else if (!arrayList3.isEmpty()) {
                    bindData = (ParticipantsTable.BindData) arrayList3.get(0);
                } else if (!arrayList4.isEmpty()) {
                    bindData = (ParticipantsTable.BindData) arrayList4.get(0);
                }
                final bvdk bvdkVarS = ((bakt) this.r.b()).s(conversationIdType);
                cpki cpkiVarQ = cpkj.q();
                BugleConversationId bugleConversationId = new BugleConversationId(conversationIdType);
                cpju cpjuVar = (cpju) cpkiVarQ;
                cpjuVar.d = bugleConversationId;
                cpjuVar.a = false;
                cpjuVar.b = false;
                cpjuVar.g = elka.CONVERSATION_FROM_WEB_ACTION;
                cpjuVar.i = 3;
                cpjuVar.j = 10;
                if (bindData != null) {
                    cpjuVar.e = bindData.R();
                }
                return ((cpjw) this.g.b()).a(cpkiVarQ.a().p()).h(new ejvr() { // from class: cfcj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        cpkr cpkrVar2 = (cpkr) obj;
                        boolean z = cpkrVar2 != null;
                        bvdk bvdkVar = bvdkVarS;
                        ParticipantsTable.BindData bindData4 = bindData;
                        ejxr ejxrVar = cfdb.a;
                        return cfdb.m(bindData4, bvdkVar, Boolean.valueOf(z), cpkrVar2);
                    }
                }, eoqg.a);
            case 3:
                return w(conversationIdType, bvdk.UNARCHIVED).h(new cfaq(), eoqg.a);
            case 4:
                return w(conversationIdType, bvdk.ARCHIVED).h(new cfaq(), eoqg.a);
            case 5:
                return d(conversationIdType, false).h(new cfaq(), eoqg.a);
            case 6:
                return d(conversationIdType, true).h(new cfaq(), eoqg.a);
            case 7:
                return b(conversationIdType, epfvVar, false);
            case 8:
                return b(conversationIdType, epfvVar, true);
            case 9:
                if (epfvVar.c != 5) {
                    return eijx.e(n(false));
                }
                epej epejVar = (epej) epfvVar.d;
                int iA2 = epei.a(epejVar.d);
                if (iA2 == 0) {
                    iA2 = 1;
                }
                int i = iA2 - 2;
                return i != 1 ? i != 2 ? eijx.e(n(false)) : y(conversationIdType, 2, epejVar, false) : ((cpkp) this.al.b()).a(conversationIdType).i(new eooz() { // from class: cfcu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        final ParticipantsTable.BindData bindData4 = (ParticipantsTable.BindData) obj;
                        cfdb cfdbVar = this.a;
                        bakt baktVar = (bakt) cfdbVar.r.b();
                        ConversationIdType conversationIdType2 = conversationIdType;
                        final bvdk bvdkVarS2 = baktVar.s(conversationIdType2);
                        cpki cpkiVarQ2 = cpkj.q();
                        BugleConversationId bugleConversationId2 = new BugleConversationId(conversationIdType2);
                        cpju cpjuVar2 = (cpju) cpkiVarQ2;
                        cpjuVar2.d = bugleConversationId2;
                        cpjuVar2.b = true;
                        cpjuVar2.g = elka.CONVERSATION_FROM_WEB_ACTION;
                        cpjuVar2.i = 3;
                        cpjuVar2.j = 10;
                        if (bindData4 != null) {
                            cpjuVar2.e = bindData4.R();
                        }
                        return ((cpjw) cfdbVar.g.b()).a(cpkiVarQ2.a().p()).h(new ejvr() { // from class: cfcv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                cpkr cpkrVar2 = (cpkr) obj2;
                                boolean z = cpkrVar2 != null;
                                bvdk bvdkVar = bvdkVarS2;
                                ParticipantsTable.BindData bindData5 = bindData4;
                                ejxr ejxrVar = cfdb.a;
                                return cfdb.m(bindData5, bvdkVar, Boolean.valueOf(z), cpkrVar2);
                            }
                        }, cfdbVar.w);
                    }
                }, this.x);
            case 10:
            default:
                epfw epfwVar = (epfw) epfx.a.createBuilder();
                epfwVar.copyOnWrite();
                ((epfx) epfwVar.instance).d = false;
                return eijx.e((epfx) epfwVar.build());
            case 11:
                if (((epfvVar.c == 5 ? (epej) epfvVar.d : epej.a).b & 1) != 0) {
                    return y(conversationIdType, 4, epfvVar.c == 5 ? (epej) epfvVar.d : epej.a, false);
                }
                return eijx.e(n(false));
            case 12:
                if (epfvVar.c != 5) {
                    return eijx.e(n(false));
                }
                epej epejVar2 = (epej) epfvVar.d;
                int iA3 = epei.a(epejVar2.d);
                return (iA3 != 0 ? iA3 : 1) + (-2) != 2 ? eijx.e(n(false)) : y(conversationIdType, 3, epejVar2, false);
            case 13:
                if (epfvVar.c != 5) {
                    return eijx.e(n(false));
                }
                epej epejVar3 = (epej) epfvVar.d;
                if ((epejVar3.b & 2) != 0 && (cpkrVar = epejVar3.f) == null) {
                    cpkrVar = cpkr.a;
                }
                return cpkrVar != null ? ((cpjw) this.g.b()).a(cpkg.c(cpkrVar, elka.CONVERSATION_FROM_WEB_ACTION, 10)).h(new ejvr() { // from class: cfbt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        boolean z = ((cpkr) obj) != null;
                        ejxr ejxrVar = cfdb.a;
                        return cfdb.n(Boolean.valueOf(z));
                    }
                }, eoqg.a) : eijx.e(n(false));
            case 14:
                return ((ajln) this.aq.b()).J(ekgb.r(new BugleConversationId(conversationIdType)), 4).h(new ejvr() { // from class: cfbu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ejxr ejxrVar = cfdb.a;
                        return cfdb.n(true);
                    }
                }, eoqg.a);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void o(eoyb eoybVar, final eoxe eoxeVar, final ezjj ezjjVar, final ezol ezolVar, final bvks bvksVar) {
        eoyc eoycVar;
        int serializedSize;
        final AtomicInteger atomicInteger = new AtomicInteger(1);
        cfda cfdaVar = new cfda() { // from class: cfbs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cfda
            public final void a(evsn evsnVar, boolean z) {
                this.a.i(evsnVar, eoxeVar, ezolVar, ezjjVar, z, atomicInteger.getAndIncrement(), bvksVar);
            }
        };
        if (eoybVar.b.isEmpty()) {
            cfdaVar.a(eoyd.a, true);
            return;
        }
        java.util.Collection hashSet = new HashSet(eoybVar.b);
        ArrayList arrayList = new ArrayList(hashSet.size());
        Cursor cursorA = this.l.d(hashSet).a();
        if (cursorA != null) {
            try {
                x(cursorA, hashSet, arrayList);
            } finally {
            }
        }
        if (cursorA != null) {
            cursorA.close();
        }
        if (!hashSet.isEmpty()) {
            cursorA = this.l.c(hashSet).a();
            if (cursorA != null) {
                try {
                    x(cursorA, hashSet, arrayList);
                } finally {
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
        }
        int iA = cfkq.a();
        ListIterator listIterator = arrayList.listIterator();
        loop0: while (true) {
            int i = 0;
            eoycVar = null;
            while (listIterator.hasNext()) {
                if (eoycVar == null) {
                    eoycVar = (eoyc) eoyd.a.createBuilder();
                }
                eowh eowhVar = (eowh) listIterator.next();
                serializedSize = eowhVar.getSerializedSize();
                if (serializedSize >= iA) {
                    ekrw ekrwVarH = c.h();
                    ekrwVarH.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getContactsThumbnail", 1820, "DittoChannelRequestHandlerV2.java")).B("Ignore large contact thumbnail. contact=%s, size=%s", eowhVar.c, serializedSize);
                } else {
                    int i2 = i + serializedSize;
                    if (i2 < iA) {
                        eoycVar.copyOnWrite();
                        eoyd eoydVar = (eoyd) eoycVar.instance;
                        eoyd eoydVar2 = eoyd.a;
                        eowhVar.getClass();
                        evtg evtgVar = eoydVar.b;
                        if (!evtgVar.c()) {
                            eoydVar.b = evsn.mutableCopy(evtgVar);
                        }
                        eoydVar.b.add(eowhVar);
                        i = i2;
                    }
                }
            }
            ekrw ekrwVarH2 = c.h();
            ekrwVarH2.X(eksq.a, "BugleNetwork");
            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getContactsThumbnail", 1829, "DittoChannelRequestHandlerV2.java")).I("Incomplete contact thumbnail batch response due to size constraint. thumbnail size=%s, currentSize=%s, maxMessageSize=%s", Integer.valueOf(serializedSize), Integer.valueOf(i), Integer.valueOf(iA));
            listIterator.previous();
            cfdaVar.a((eoyd) eoycVar.build(), false);
        }
        if (eoycVar != null) {
            cfdaVar.a((eoyd) eoycVar.build(), true);
        } else {
            cfdaVar.a(eoyd.a, true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void p(eoyx eoyxVar, final eoxe eoxeVar, final ezjj ezjjVar, final ezol ezolVar, final bvks bvksVar) {
        eoyy eoyyVar;
        int serializedSize;
        Uri uriF;
        final AtomicInteger atomicInteger = new AtomicInteger(1);
        cfda cfdaVar = new cfda() { // from class: cfay
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cfda
            public final void a(evsn evsnVar, boolean z) {
                this.a.i(evsnVar, eoxeVar, ezolVar, ezjjVar, z, atomicInteger.getAndIncrement(), bvksVar);
            }
        };
        if (eoyxVar.b.isEmpty()) {
            cfdaVar.a(eoyz.a, true);
            return;
        }
        ekhx ekhxVarO = ekhx.o(eoyxVar.b);
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("processParticipantDataForThumbnails");
        bsbx bsbxVar = new bsbx();
        bsbxVar.m(ekhxVarO);
        bsboVarE.g(bsbxVar);
        brzj brzjVar = (brzj) bsboVarE.b().p();
        while (brzjVar.moveToNext()) {
            try {
                String strP = brzjVar.p();
                if (strP == null || !brzjVar.g().a()) {
                    fcsu fcsuVar = this.k;
                    Uri uriF2 = brzjVar.f();
                    chpq chpqVarH = brzjVar.h();
                    if (uriF2 == null || TextUtils.isEmpty(uriF2.toString()) || chpqVarH != chpq.PROFILE_PEOPLE_SHARING_SOURCE) {
                        uriF = brzjVar.f();
                    } else {
                        cehg cehgVar = (cehg) fcsuVar.b();
                        uriF = brzjVar.f();
                        if (uriF == null) {
                            uriF = null;
                        } else {
                            try {
                                drjk drjkVar = (drjk) cehgVar.A.b();
                                drjkVar.getClass();
                                uriF = drjkVar.a(((Long) cehgVar.B.b()).intValue(), uriF);
                            } catch (drji e) {
                                ekrw ekrwVarJ = cehg.b.j();
                                ekrwVarJ.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "resizePeopleAndSharingPhotoForDitto", (char) 1884, "NetworkUtils.java")).q("Invalid photo uri to resize");
                            }
                        }
                    }
                } else {
                    ekrw ekrwVarE = c.e();
                    ekrwVarE.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getAvatarUriForParticipant", 1989, "DittoChannelRequestHandlerV2.java")).q("Participant is verification applicable");
                    String[] strArr = bmfr.a;
                    bmfo bmfoVar = new bmfo(bmfr.a);
                    bmfoVar.A("getAvatarUriForParticipant");
                    bmfq bmfqVar = new bmfq();
                    bmfqVar.ap(new dqpj("verified_sms_senders.sender_id", 1, strP));
                    bmfoVar.k(new bmfp(bmfqVar));
                    bmfm bmfmVar = (bmfm) bmfoVar.b().p();
                    try {
                        Uri uriC = bmfmVar.moveToFirst() ? bmfmVar.c() : null;
                        bmfmVar.close();
                        uriF = uriC;
                    } catch (Throwable th) {
                        try {
                            bmfmVar.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                if (uriF == null) {
                    ekrw ekrwVarJ2 = c.j();
                    ekrwVarJ2.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "processParticipantDataForThumbnails", 1962, "DittoChannelRequestHandlerV2.java")).q("Fetch participant Uri failed.");
                } else {
                    eozk eozkVarM = ((cehg) this.k.b()).m(uriF);
                    if (eozkVarM != null) {
                        epcn epcnVar = (epcn) epco.a.createBuilder();
                        String strO = brzjVar.o();
                        epcnVar.copyOnWrite();
                        epco epcoVar = (epco) epcnVar.instance;
                        strO.getClass();
                        epcoVar.c = strO;
                        epcnVar.copyOnWrite();
                        epco epcoVar2 = (epco) epcnVar.instance;
                        epcoVar2.d = eozkVarM;
                        epcoVar2.b |= 1;
                        ekfwVar.h((epco) epcnVar.build());
                    }
                }
            } finally {
            }
        }
        brzjVar.close();
        ekgb ekgbVarG = ekfwVar.g();
        int iA = cfkq.a();
        ekqh it = ekgbVarG.iterator();
        loop1: while (true) {
            int i2 = 0;
            eoyyVar = null;
            while (it.hasNext()) {
                if (eoyyVar == null) {
                    eoyyVar = (eoyy) eoyz.a.createBuilder();
                }
                epco epcoVar3 = (epco) it.next();
                serializedSize = epcoVar3.getSerializedSize();
                if (serializedSize >= iA) {
                    ekrw ekrwVarH = c.h();
                    ekrwVarH.X(eksq.a, "BugleNetwork");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getParticipantsThumbnails", 1920, "DittoChannelRequestHandlerV2.java")).B("Ignore large participant thumbnail. ParticipantInternalId=%s, size=%s", epcoVar3.c, serializedSize);
                } else {
                    int i3 = i2 + serializedSize;
                    if (i3 < iA) {
                        eoyyVar.copyOnWrite();
                        eoyz eoyzVar = (eoyz) eoyyVar.instance;
                        eoyz eoyzVar2 = eoyz.a;
                        epcoVar3.getClass();
                        evtg evtgVar = eoyzVar.b;
                        if (!evtgVar.c()) {
                            eoyzVar.b = evsn.mutableCopy(evtgVar);
                        }
                        eoyzVar.b.add(epcoVar3);
                        i2 = i3;
                    }
                }
            }
            ekrw ekrwVarH2 = c.h();
            ekrwVarH2.X(eksq.a, "BugleNetwork");
            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "getParticipantsThumbnails", 1929, "DittoChannelRequestHandlerV2.java")).I("Incomplete participant thumbnail batch response due to size constraint. thumbnail size=%s, currentSize=%s, maxMessageSize=%s", Integer.valueOf(serializedSize), Integer.valueOf(i2), Integer.valueOf(iA));
            it.previous();
            cfdaVar.a((eoyz) eoyyVar.build(), false);
        }
        if (eoyyVar != null) {
            cfdaVar.a((eoyz) eoyyVar.build(), true);
        } else {
            cfdaVar.a(eoyz.a, true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(eoxe eoxeVar) {
        epby epbyVarB = epby.b(eoxeVar.c);
        if (epbyVarB == null) {
            epbyVarB = epby.UNRECOGNIZED;
        }
        int iOrdinal = epbyVarB.ordinal();
        if (iOrdinal != 3 && iOrdinal != 18 && iOrdinal != 12 && iOrdinal != 13 && iOrdinal != 15 && iOrdinal != 16) {
            switch (iOrdinal) {
            }
            return;
        }
        this.D.b(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void s(ezol ezolVar, bvks bvksVar, int i) {
        fcsu fcsuVar = this.X;
        ((bvio) this.p.b()).r((((cdio) fcsuVar.b()).a() ? bvksVar.d : ezolVar).c, i);
        if (((cdio) fcsuVar.b()).a()) {
            auvh.h(this.K.b(bvksVar));
        } else {
            ((cema) this.v.b()).a(this.J.a(ezolVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(ezol ezolVar, bvks bvksVar) {
        ezol ezolVar2 = ((cdio) this.X.b()).a() ? bvksVar.d : ezolVar;
        ejye ejyeVar = ((cfae) this.ar.b()).a;
        synchronized (ejyeVar) {
            if (((ezol) ejyeVar.b(ezolVar2.c)) == null) {
                ejyeVar.d(ezolVar2.c, ezolVar2);
                s(ezolVar, bvksVar, 12);
            } else {
                ekrw ekrwVarE = c.e();
                ekrwVarE.X(eksq.a, "BugleNetwork");
                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/handler/DittoChannelRequestHandlerV2", "unpairFromBrowserWithCache", 3299, "DittoChannelRequestHandlerV2.java")).t("Skipping unpairing from browser [browser id=%s] due to id cached.", ezolVar2.c);
            }
        }
    }
}
