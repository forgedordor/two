package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.action.InitializeP2pConversationTrainingAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.DeviceData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.BackgroundLoadingMessageUsageStatisticsData;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axrj {
    public static final eksp a = eksp.c("BugleNotifications");
    public static final eksp b = eksp.c("BugleDataModel");
    public static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/InsertNewMessageProcessor");
    public final fcsu A;
    public final fcsu B;
    public final fcsu C;
    public final fcsu D;
    public final fcsu E;
    public final fcsu F;
    public final fcsu G;
    public final fdjx H;
    public final fcsu I;
    public final fcsu J;
    public final AtomicReference K;
    public final fcsu L;
    public final fcsu M;
    public final fcsu N;
    public final arnv O;
    public final Map P;
    public MessageIdType Q;
    public boolean R;
    public final axpg S;
    public final ayeo T;
    private final Context U;
    private final fcsu V;
    private final fcsu W;
    private final fcsu X;
    private final fcsu Y;
    private final fcsu Z;
    private final bvuf aA;
    private final fcsu aB;
    private final fcsu aC;
    private final aqee aD;
    private final fcsu aE;
    private final fcsu aF;
    private final aqzn aG;
    private final fcsu aH;
    private final bbdl aa;
    private final bagw ab;
    private final fcsu ac;
    private final cqmr ad;
    private final cmqj ae;
    private final Optional af;
    private final ains ag;
    private final fcsu ah;
    private final bbfk ai;
    private final fcsu aj;
    private final bydb ak;
    private final alrj al;
    private final fcsu am;
    private final fcsu an;
    private final fcsu ao;
    private final fcsu ap;
    private final fcsu aq;
    private final fcsu ar;
    private final fcsu as;
    private final fcsu at;
    private final fcsu au;
    private final fcsu av;
    private final fcsu aw;
    private final fcsu ax;
    private final apqz ay;
    private final eosc az;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final cmuq j;
    public final bbhh k;
    public final fcsu l;
    public final fcsu m;
    public final crej n;
    public final crma o;
    public final cogw p;
    public final aipo q;
    public final fcsu r;
    public final bbgy s;
    public final bxlc t;
    public final bveg u;
    public final dqsn v;
    public final fcsu w;
    public final fcsu x;
    public final fcsu y;
    public final cgdh z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axrj(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, bbdl bbdlVar, bagw bagwVar, cmuq cmuqVar, fcsu fcsuVar12, bbhh bbhhVar, fcsu fcsuVar13, fcsu fcsuVar14, crej crejVar, crma crmaVar, cqmr cqmrVar, cmqj cmqjVar, Optional optional, cogw cogwVar, aipo aipoVar, ains ainsVar, fcsu fcsuVar15, fcsu fcsuVar16, axpg axpgVar, bbgy bbgyVar, bbfk bbfkVar, bxlc bxlcVar, ayeo ayeoVar, bveg bvegVar, dqsn dqsnVar, fcsu fcsuVar17, bydb bydbVar, fcsu fcsuVar18, alrj alrjVar, fcsu fcsuVar19, fcsu fcsuVar20, cgdh cgdhVar, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, fcsu fcsuVar28, fcsu fcsuVar29, fcsu fcsuVar30, fcsu fcsuVar31, fcsu fcsuVar32, fcsu fcsuVar33, fcsu fcsuVar34, fcsu fcsuVar35, fcsu fcsuVar36, fcsu fcsuVar37, fcsu fcsuVar38, fcsu fcsuVar39, apqz apqzVar, eosc eoscVar, fdjx fdjxVar, bvuf bvufVar, aoou aoouVar, fcsu fcsuVar40, fcsu fcsuVar41, AtomicReference atomicReference, fcsu fcsuVar42, fcsu fcsuVar43, fcsu fcsuVar44, fcsu fcsuVar45, fcsu fcsuVar46, aqee aqeeVar, apwn apwnVar, arnv arnvVar, fcsu fcsuVar47, fcsu fcsuVar48, aqzn aqznVar, fcsu fcsuVar49) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        bbdlVar.getClass();
        bagwVar.getClass();
        cmuqVar.getClass();
        fcsuVar12.getClass();
        bbhhVar.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        crejVar.getClass();
        crmaVar.getClass();
        cqmrVar.getClass();
        cmqjVar.getClass();
        cogwVar.getClass();
        aipoVar.getClass();
        ainsVar.getClass();
        fcsuVar15.getClass();
        fcsuVar16.getClass();
        bbgyVar.getClass();
        bbfkVar.getClass();
        bxlcVar.getClass();
        ayeoVar.getClass();
        bvegVar.getClass();
        dqsnVar.getClass();
        fcsuVar17.getClass();
        bydbVar.getClass();
        fcsuVar18.getClass();
        alrjVar.getClass();
        fcsuVar19.getClass();
        fcsuVar20.getClass();
        cgdhVar.getClass();
        fcsuVar21.getClass();
        fcsuVar22.getClass();
        fcsuVar23.getClass();
        fcsuVar24.getClass();
        fcsuVar25.getClass();
        fcsuVar26.getClass();
        fcsuVar27.getClass();
        fcsuVar28.getClass();
        fcsuVar29.getClass();
        fcsuVar30.getClass();
        fcsuVar31.getClass();
        fcsuVar32.getClass();
        fcsuVar33.getClass();
        fcsuVar34.getClass();
        fcsuVar35.getClass();
        fcsuVar36.getClass();
        fcsuVar37.getClass();
        fcsuVar38.getClass();
        fcsuVar39.getClass();
        eoscVar.getClass();
        fdjxVar.getClass();
        aoouVar.getClass();
        fcsuVar40.getClass();
        fcsuVar41.getClass();
        atomicReference.getClass();
        fcsuVar42.getClass();
        fcsuVar43.getClass();
        fcsuVar44.getClass();
        fcsuVar45.getClass();
        fcsuVar46.getClass();
        aqeeVar.getClass();
        apwnVar.getClass();
        arnvVar.getClass();
        fcsuVar47.getClass();
        fcsuVar48.getClass();
        aqznVar.getClass();
        fcsuVar49.getClass();
        this.U = context;
        this.V = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.W = fcsuVar4;
        this.f = fcsuVar5;
        this.X = fcsuVar6;
        this.g = fcsuVar7;
        this.h = fcsuVar8;
        this.Y = fcsuVar9;
        this.i = fcsuVar10;
        this.Z = fcsuVar11;
        this.aa = bbdlVar;
        this.ab = bagwVar;
        this.j = cmuqVar;
        this.ac = fcsuVar12;
        this.k = bbhhVar;
        this.l = fcsuVar13;
        this.m = fcsuVar14;
        this.n = crejVar;
        this.o = crmaVar;
        this.ad = cqmrVar;
        this.ae = cmqjVar;
        this.af = optional;
        this.p = cogwVar;
        this.q = aipoVar;
        this.ag = ainsVar;
        this.r = fcsuVar15;
        this.ah = fcsuVar16;
        this.S = axpgVar;
        this.s = bbgyVar;
        this.ai = bbfkVar;
        this.t = bxlcVar;
        this.T = ayeoVar;
        this.u = bvegVar;
        this.v = dqsnVar;
        this.aj = fcsuVar17;
        this.ak = bydbVar;
        this.w = fcsuVar18;
        this.al = alrjVar;
        this.x = fcsuVar19;
        this.y = fcsuVar20;
        this.z = cgdhVar;
        this.A = fcsuVar21;
        this.am = fcsuVar22;
        this.B = fcsuVar23;
        this.an = fcsuVar24;
        this.ao = fcsuVar25;
        this.ap = fcsuVar26;
        this.aq = fcsuVar27;
        this.C = fcsuVar28;
        this.D = fcsuVar29;
        this.ar = fcsuVar30;
        this.E = fcsuVar31;
        this.as = fcsuVar32;
        this.F = fcsuVar33;
        this.G = fcsuVar34;
        this.at = fcsuVar35;
        this.au = fcsuVar36;
        this.av = fcsuVar37;
        this.aw = fcsuVar38;
        this.ax = fcsuVar39;
        this.ay = apqzVar;
        this.az = eoscVar;
        this.H = fdjxVar;
        this.aA = bvufVar;
        this.I = fcsuVar40;
        this.J = fcsuVar41;
        this.K = atomicReference;
        this.aB = fcsuVar42;
        this.aC = fcsuVar43;
        this.L = fcsuVar44;
        this.M = fcsuVar45;
        this.N = fcsuVar46;
        this.aD = aqeeVar;
        this.O = arnvVar;
        this.aE = fcsuVar47;
        this.aF = fcsuVar48;
        this.aG = aqznVar;
        this.aH = fcsuVar49;
        this.P = new LinkedHashMap();
        this.Q = bary.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Collection l(MessageCoreData messageCoreData) {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) cgwx.a.e()).booleanValue()) {
            List listM = messageCoreData.M();
            if (!listM.isEmpty()) {
                Iterator it = listM.iterator();
                while (it.hasNext()) {
                    if (((MessagePartCoreData) it.next()).bi()) {
                        arrayList.add(messageCoreData);
                        return arrayList;
                    }
                }
            }
        }
        if (messageCoreData.c() == 1) {
            arrayList.add(messageCoreData);
            return arrayList;
        }
        for (MessagePartCoreData messagePartCoreData : messageCoreData.M()) {
            MessageCoreData messageCoreDataY = messageCoreData.y();
            if (messageCoreData.cX() && messagePartCoreData.o() != 0) {
                messageCoreDataY.bW(messagePartCoreData.o());
            }
            messageCoreDataY.aM(messagePartCoreData);
            ((MessageData) messageCoreDataY).j.n("split_rcs");
            arrayList.add(messageCoreDataY);
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final void m(MessageCoreData messageCoreData, boolean z, long j) throws IOException {
        eieu eieuVarA = eiiy.a("InsertNewMessageProcessor::logMmsOrRcsMessageInserted");
        try {
            String str = messageCoreData.cO() ? z ? "Bugle.UI.ConversationActivity.Send.Duration.Mms.Text" : "Bugle.UI.ConversationActivity.Send.Duration.Mms.Attachment" : z ? "Bugle.UI.ConversationActivity.Send.Duration.Rcs.Text" : "Bugle.UI.ConversationActivity.Send.Duration.Rcs.Attachment";
            if (j != 0) {
                this.q.d(str, messageCoreData.C().b(), j);
            }
            fczl.a(eieuVarA, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean n(MessageCoreData messageCoreData) {
        return messageCoreData.cl() && messageCoreData.c() <= ((int) ((Number) this.aH.b()).longValue());
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final Integer a(bajf bajfVar, MessageCoreData messageCoreData, int i, int i2, elny elnyVar) throws IOException {
        axcy axcyVarF;
        String string;
        messageCoreData.getClass();
        elnyVar.getClass();
        eieu eieuVarA = eiiy.a("INMA::getSubscription");
        try {
            if (i != -1) {
                axcyVarF = this.aa.f(i);
                axcyVarF.getClass();
                if (((Boolean) ((cczi) uuj.a.get()).e()).booleanValue()) {
                    ((eksl) b.h()).I("InsertNewMessageProcessor#getSubscription: draftId=%s using subId=%s from param subId=%s", messageCoreData.aI(), Integer.valueOf(axcyVarF.e()), Integer.valueOf(i));
                }
            } else {
                SelfIdentityId selfIdentityIdV = messageCoreData.v();
                if (selfIdentityIdV == null) {
                    selfIdentityIdV = bajfVar.f();
                    if (((Boolean) ((cczi) uuj.a.get()).e()).booleanValue()) {
                        ((eksl) b.h()).D("InsertNewMessageProcessor#getSubscription: draftId=%s had no self, so conversation self subId=%s", messageCoreData.aI(), selfIdentityIdV);
                    }
                }
                bbdl bbdlVar = this.aa;
                axcy axcyVarE = bbdlVar.e(selfIdentityIdV);
                Optional optionalEmpty = i2 == -1 ? Optional.empty() : Optional.of(Integer.valueOf(i2));
                if (axcyVarE != null && axcyVarE.i() && optionalEmpty.isPresent()) {
                    axcyVarF = bbdlVar.f(((Number) optionalEmpty.get()).intValue());
                    axcyVarF.getClass();
                    if (((Boolean) ((cczi) uuj.a.get()).e()).booleanValue()) {
                        ((eksl) b.h()).J("InsertNewMessageProcessor#getSubscription: draftId=%s using subId=%s for lockedDefaultSmsSubId=%s, instead of subId=%s", messageCoreData.aI(), Integer.valueOf(axcyVarF.e()), optionalEmpty.get(), Integer.valueOf(axcyVarE.e()));
                    }
                } else {
                    if (((Boolean) ((cczi) uuj.a.get()).e()).booleanValue()) {
                        eksl ekslVar = (eksl) b.h();
                        UUID uuidAI = messageCoreData.aI();
                        if (axcyVarE == null || (string = Integer.valueOf(axcyVarE.e()).toString()) == null) {
                            string = "(null)";
                        }
                        ekslVar.D("InsertNewMessageProcessor#getSubscription: draftId=%s using subId=%s", uuidAI, string);
                    }
                    axcyVarF = axcyVarE;
                }
            }
            if (axcyVarF == null) {
                fczl.a(eieuVarA, null);
                return null;
            }
            fczl.a(eieuVarA, null);
            SelfIdentityId selfIdentityIdF = axcyVarF.f();
            messageCoreData.aP(selfIdentityIdF);
            messageCoreData.aQ(selfIdentityIdF);
            if (messageCoreData.d() == 3 && messageCoreData.ah().isEmpty()) {
                eieuVarA = eiiy.a("INMA::getSenderMessagingIdentityEmpty");
                try {
                    int iA = ((crny) this.av.b()).h(axcyVarF.e()).a();
                    try {
                        messageCoreData.bP(this.al.b(((chtk) this.as.b()).b(iA)));
                        fczl.a(eieuVarA, null);
                    } catch (chsq unused) {
                        ((eksl) b.j()).J("InsertNewMessageProcessor#setSelfDetailsAndGetSubId: Cannot determine the RCS Self Identity for draftId=%s using SelfParticipant=%s subId=%s, effectiveSubId=%s", messageCoreData.aI(), selfIdentityIdF, Integer.valueOf(axcyVarF.e()), Integer.valueOf(iA));
                        bbdh bbdhVar = (bbdh) this.ah.b();
                        int iE = axcyVarF.e();
                        int iE2 = bajfVar.E();
                        fcsu fcsuVar = bbdhVar.a;
                        if (((ajjp) fcsuVar.b()).b()) {
                            elof elofVar = (elof) elpg.b.createBuilder();
                            elofVar.getClass();
                            eltg eltgVar = (eltg) eltk.a.createBuilder();
                            eltgVar.getClass();
                            eltgVar.copyOnWrite();
                            eltk eltkVar = (eltk) eltgVar.instance;
                            eltkVar.b |= 1;
                            eltkVar.c = iE;
                            evsn evsnVarBuild = eltgVar.build();
                            evsnVarBuild.getClass();
                            elofVar.copyOnWrite();
                            elpg elpgVar = (elpg) elofVar.instance;
                            elpgVar.m = (eltk) evsnVarBuild;
                            elpgVar.c |= 32;
                            elhf.b(((aika) bbdhVar.b.b()).b(messageCoreData.A()), elofVar);
                            elhf.d(messageCoreData.t(), elofVar);
                            elhf.i(ajhe.d(messageCoreData.d()), elofVar);
                            elnu elnuVar = elnu.MISSING_SELF_IDENTITY;
                            elnuVar.getClass();
                            elofVar.copyOnWrite();
                            elpg elpgVar2 = (elpg) elofVar.instance;
                            elpgVar2.w = elnuVar.p;
                            elpgVar2.c |= 524288;
                            elofVar.copyOnWrite();
                            elpg elpgVar3 = (elpg) elofVar.instance;
                            elpgVar3.n = elnyVar.M;
                            elpgVar3.c |= 64;
                            elke elkeVarA = ajhe.a(Integer.valueOf(iE2));
                            elkeVarA.getClass();
                            elofVar.copyOnWrite();
                            elpg elpgVar4 = (elpg) elofVar.instance;
                            elpgVar4.s = elkeVarA.f;
                            elpgVar4.c |= 16384;
                            elho elhoVarB = ((aixn) bbdhVar.c.b()).b(iE);
                            elhoVarB.getClass();
                            elofVar.copyOnWrite();
                            elpg elpgVar5 = (elpg) elofVar.instance;
                            elpgVar5.S = elhoVarB;
                            elpgVar5.d |= 65536;
                            int iC = ajhe.c(messageCoreData);
                            elofVar.copyOnWrite();
                            elpg elpgVar6 = (elpg) elofVar.instance;
                            elpgVar6.Q = iC - 1;
                            elpgVar6.d |= 16384;
                            elpg elpgVarA = elhf.a(elofVar);
                            ellg ellgVar = (ellg) ellh.a.createBuilder();
                            ellf ellfVar = ellf.BUGLE_MESSAGE;
                            ellgVar.copyOnWrite();
                            ellh ellhVar = (ellh) ellgVar.instance;
                            ellhVar.j = ellfVar.f11do;
                            ellhVar.b |= 1;
                            ellgVar.copyOnWrite();
                            ellh ellhVar2 = (ellh) ellgVar.instance;
                            ellhVar2.l = elpgVarA;
                            ellhVar2.b |= 4;
                            bbdhVar.d.a().h(ellgVar, aioj.LOG_SPEC_DSDR_EVENTS);
                        } else {
                            ((ajjp) fcsuVar.b()).a();
                        }
                        fczl.a(eieuVarA, null);
                        return null;
                    }
                } finally {
                }
            }
            ((eksl) b.h()).I("InsertNewMessageProcessor#setSelfDetailsAndGetSubId: draftId=%s using SelfParticipant=%s and subId=%s", messageCoreData.aI(), selfIdentityIdF, Integer.valueOf(axcyVarF.e()));
            return Integer.valueOf(axcyVarF.e());
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v15, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v23, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0328  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, String str, String str2, String str3, SelfIdentityId selfIdentityId, ConversationIdType conversationIdType, boolean z, boolean z2, List list, List list2, List list3, fcxy fcxyVar) {
        axrg axrgVar;
        SelfIdentityId selfIdentityId2;
        int i2;
        ConversationIdType conversationIdType2;
        SelfIdentityId selfIdentityId3;
        ekgb ekgbVarA;
        String str4;
        String str5;
        List list4;
        int i3;
        SelfIdentityId selfIdentityId4;
        int i4;
        final ekgb ekgbVarA2;
        ekgb ekgbVarG;
        MessageCoreData messageCoreDataF;
        final int i5 = i;
        SelfIdentityId selfIdentityId5 = selfIdentityId;
        ConversationIdType conversationIdTypeAr = conversationIdType;
        List list5 = list;
        if (fcxyVar instanceof axrg) {
            axrgVar = (axrg) fcxyVar;
            int i6 = axrgVar.f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                axrgVar.f = i6 - Integer.MIN_VALUE;
            } else {
                axrgVar = new axrg(this, fcxyVar);
            }
        }
        axrg axrgVar2 = axrgVar;
        Object objC = axrgVar2.d;
        fcyl fcylVar = fcyl.a;
        int i7 = axrgVar2.f;
        if (i7 == 0) {
            fctl.b(objC);
            ejxr ejxrVar = uuj.a;
            if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                ((eksl) b.h()).I("InsertNewMessageProcessor::createMessage params selfId=%s, subId=%s for conversationId=%s", selfIdentityId5, new Integer(i5), conversationIdTypeAr);
            }
            bbdl bbdlVar = this.aa;
            SelfIdentityId selfIdentityIdF = bbdlVar.f(i5).f();
            if (selfIdentityId5 == null) {
                if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                    ((eksl) b.h()).I("InsertNewMessageProcessor::createMessage switched to selfId=%s to match subId=%s for conversationId=%s", selfIdentityIdF, new Integer(i5), conversationIdTypeAr);
                }
                selfIdentityId5 = selfIdentityIdF;
            }
            if (conversationIdTypeAr.b()) {
                String str6 = str == null ? "" : str;
                fcsu fcsuVar = this.aB;
                if (!((apzj) fcsuVar.b()).a()) {
                    selfIdentityId2 = null;
                    i4 = 0;
                    List listR = fdgn.R(str6, new char[]{','});
                    ArrayList arrayList = new ArrayList(fcva.p(listR, 10));
                    Iterator it = listR.iterator();
                    while (it.hasNext()) {
                        arrayList.add(this.al.u((String) it.next(), i5));
                    }
                    ekgbVarA2 = ekfv.a(arrayList);
                } else if (list3 == null || !((apzj) fcsuVar.b()).a()) {
                    selfIdentityId2 = null;
                    i4 = 0;
                    List listR2 = fdgn.R(str6, new char[]{','});
                    ArrayList arrayList2 = new ArrayList(fcva.p(listR2, 10));
                    Iterator it2 = listR2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(this.al.u((String) it2.next(), i5));
                    }
                    ekgbVarA2 = ekfv.a(arrayList2);
                } else {
                    selfIdentityId2 = null;
                    ArrayList arrayList3 = new ArrayList(fcva.p(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((alre) this.at.b()).a((evwl) it3.next()));
                    }
                    i4 = 0;
                    ekgbVarA2 = ekfv.a(arrayList3);
                }
                if (((apzj) fcsuVar.b()).a()) {
                    ArrayList arrayList4 = new ArrayList(fcva.p(ekgbVarA2, 10));
                    Iterator<E> it4 = ekgbVarA2.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((anuh) this.ao.b()).a((alqm) it4.next()));
                    }
                    ekgbVarG = ekfv.a(arrayList4);
                } else {
                    ekfw ekfwVar = new ekfw();
                    ekqh it5 = ekgbVarA2.iterator();
                    it5.getClass();
                    while (it5.hasNext()) {
                        ekfwVar.h(bbbd.c((alqm) it5.next(), i5));
                    }
                    ekgbVarG = ekfwVar.g();
                    ekgbVarG.getClass();
                }
                if (ekgbVarG.isEmpty()) {
                    cqaz.c("InsertNewMessage: Empty participants");
                    conversationIdTypeAr = barn.a;
                } else {
                    eksp ekspVar = b;
                    ((eksl) ekspVar.j()).q("InsertNewMessageProcessor was invoked without conversation id");
                    this.ag.c("Bugle.Action.InsertNewMessageAction.EmptyConversationId");
                    fcsu fcsuVar2 = this.e;
                    final ekgb ekgbVarB = ((bakt) fcsuVar2.b()).B(ekgbVarG);
                    ekgbVarB.getClass();
                    if (ekgbVarB.isEmpty()) {
                        cqaz.c("InsertNewMessage: Empty participants");
                        conversationIdTypeAr = barn.a;
                    } else {
                        if (((Boolean) avos.a.e()).booleanValue()) {
                            ((eksl) ekspVar.h()).q("Recovering conversationId with BCM getOrCreateConversation");
                            if (ekgbVarB.size() == 1) {
                                i2 = i4;
                                ((ParticipantsTable.BindData) ekgbVarB.get(i2)).V();
                                final alqm alqmVar = (alqm) ekgbVarA2.get(i2);
                                final fdae fdaeVar = new fdae() { // from class: axrb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        cnqt cnqtVar = (cnqt) this.a.B.b();
                                        alqm alqmVar2 = alqmVar;
                                        ejyb.e(alqmVar2);
                                        return cnqtVar.f(alqmVar2, i5);
                                    }
                                };
                                conversationIdTypeAr = ((avpc) this.am.b()).a(alqmVar, new fcsu() { // from class: axrc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fcsu
                                    public final Object b() {
                                        eksp ekspVar2 = axrj.a;
                                        return fdaeVar.invoke();
                                    }
                                }).C();
                                conversationIdTypeAr.getClass();
                            } else {
                                i2 = i4;
                                ArrayList arrayList5 = new ArrayList();
                                Iterator<E> it6 = ekgbVarB.iterator();
                                while (it6.hasNext()) {
                                    String strV = ((ParticipantsTable.BindData) it6.next()).V();
                                    if (strV != null) {
                                        arrayList5.add(strV);
                                    }
                                }
                                final ekgb ekgbVarA3 = ekfv.a(arrayList5);
                                conversationIdTypeAr = ((avpc) this.am.b()).d(ekgbVarA3, new fcsu() { // from class: axqs
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fcsu
                                    public final Object b() {
                                        cnqt cnqtVar = (cnqt) this.a.B.b();
                                        ekgb ekgbVar = ekgbVarA2;
                                        ekhx ekhxVarF = ekfv.f(ekgbVarA3);
                                        ekfv.f(ekgbVar);
                                        return cnqtVar.g(ekhxVarF, i5);
                                    }
                                }).C();
                                conversationIdTypeAr.getClass();
                            }
                        } else {
                            i2 = i4;
                            Optional optional = this.af;
                            if (optional.isPresent() && ((ctbw) optional.get()).a()) {
                                Object objC2 = this.v.c("InsertNewMessageProcessor#createMessage", new ejxr() { // from class: axrd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        return ((auue) this.a.i.b()).b(bvdk.UNARCHIVED, ekgbVarB);
                                    }
                                });
                                objC2.getClass();
                                conversationIdTypeAr = (ConversationIdType) objC2;
                            } else {
                                cnqj cnqjVarB = ((apzj) fcsuVar.b()).a() ? cnqj.b(((cmoy) this.aq.b()).b(ekgbVarA2)) : cnqj.b(((cmot) this.ac.b()).d(ekgbVarB));
                                if (cnqjVarB.d()) {
                                    cqaz.c("InsertNewMessage: Couldn't get threadId in SMS db");
                                    conversationIdTypeAr = barn.a;
                                } else {
                                    conversationIdTypeAr = ((bakt) fcsuVar2.b()).ar(cnqk.a(cnqjVarB), bvdk.UNARCHIVED, ekgbVarB);
                                }
                            }
                        }
                        if (conversationIdTypeAr.b()) {
                            ((eksl) b.j()).q("Failed to retrieve conversation Id from message data");
                            return selfIdentityId2;
                        }
                    }
                }
                i2 = i4;
                if (conversationIdTypeAr.b()) {
                }
            } else {
                selfIdentityId2 = null;
                i2 = 0;
            }
            conversationIdType2 = conversationIdTypeAr;
            if (((Boolean) ((cczi) axqd.a.get()).e()).booleanValue()) {
                Optional optionalOfNullable = Optional.ofNullable(bbdlVar.e(selfIdentityId5));
                final fdap fdapVar = new fdap() { // from class: axql
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        axcy axcyVar = (axcy) obj;
                        eksp ekspVar2 = axrj.a;
                        axcyVar.getClass();
                        return Integer.valueOf(axcyVar.e());
                    }
                };
                Optional map = optionalOfNullable.map(new Function() { // from class: axqm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        eksp ekspVar2 = axrj.a;
                        return fdapVar.invoke(obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bajf bajfVarA = ((axgh) this.V.b()).a(conversationIdType2);
                if (bajfVarA != null) {
                    this.P.put(conversationIdType2, bajfVarA);
                }
                SelfIdentityId selfIdentityId6 = selfIdentityId5;
                ((eksl) b.h()).K("InsertNewMessage: selfId(param): %s, selfIdFromSub: %s, conversationSelfId: %s, subId(param): %d, subIdFromSelf: %s", selfIdentityId6, ((SelfIdentityIdImpl) selfIdentityIdF).a, bajfVarA != null ? bajfVarA.f() : selfIdentityId2, Integer.valueOf(i5), map);
                selfIdentityId3 = selfIdentityId6;
            } else {
                selfIdentityId3 = selfIdentityId5;
            }
            if (((apzj) this.aB.b()).a()) {
                Object objC3 = ((anty) this.ap.b()).e(new BugleConversationId(conversationIdType2)).c();
                objC3.getClass();
                Iterable iterable = (Iterable) objC3;
                ArrayList arrayList6 = new ArrayList(fcva.p(iterable, 10));
                Iterator it7 = iterable.iterator();
                while (it7.hasNext()) {
                    arrayList6.add(((ResolvedRecipient) it7.next()).g());
                }
                ekgbVarA = ekfv.a(arrayList6);
            } else {
                ArrayList arrayListA = ((baqt) this.W.b()).a(conversationIdType2, true);
                ArrayList arrayList7 = new ArrayList(fcva.p(arrayListA, 10));
                Iterator it8 = arrayListA.iterator();
                while (it8.hasNext()) {
                    arrayList7.add(this.al.r((String) it8.next()));
                }
                ekgbVarA = ekfv.a(arrayList7);
            }
            ekgb ekgbVar = ekgbVarA;
            if (((aqbh) this.G.b()).a() && ekgbVar.size() == 1 && ((alqm) fcva.X(ekgbVar)).B()) {
                return this.u.u(conversationIdType2, selfIdentityId3, str2);
            }
            Optional optional2 = this.af;
            if (optional2.isPresent() && ((ctbw) optional2.get()).a()) {
                return this.u.d(null, conversationIdType2, ((SelfIdentityIdImpl) selfIdentityId3).a, selfIdentityId3, str2, "", 0L, this.p.f().toEpochMilli(), true, true, 3, null);
            }
            SelfIdentityId selfIdentityId7 = selfIdentityId3;
            str4 = str2;
            eiju eijuVarB = this.ab.b(conversationIdType2, ekgbVar, str3, str4, list5 == null ? ekoe.a : list5, i5, z, z2);
            eijuVarB.getClass();
            axrgVar2.g = str4;
            str5 = str3;
            axrgVar2.h = str5;
            axrgVar2.b = list5;
            list4 = list2;
            axrgVar2.c = list4;
            axrgVar2.j = (SelfIdentityIdImpl) selfIdentityId7;
            axrgVar2.i = conversationIdType2;
            axrgVar2.a = i5;
            i3 = 1;
            axrgVar2.f = 1;
            objC = fdxs.c(eijuVarB, axrgVar2);
            if (objC == fcylVar) {
                return fcylVar;
            }
            selfIdentityId4 = selfIdentityId7;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = axrgVar2.a;
            ConversationIdType conversationIdType3 = axrgVar2.i;
            SelfIdentityIdImpl selfIdentityIdImpl = axrgVar2.j;
            Object obj = axrgVar2.c;
            Object obj2 = axrgVar2.b;
            String str7 = axrgVar2.h;
            String str8 = axrgVar2.g;
            fctl.b(objC);
            list5 = obj2;
            str4 = str8;
            i3 = 1;
            i2 = 0;
            i5 = i8;
            selfIdentityId4 = selfIdentityIdImpl;
            conversationIdType2 = conversationIdType3;
            list4 = obj;
            str5 = str7;
        }
        objC.getClass();
        int iIntValue = ((Number) objC).intValue();
        if (iIntValue == 0) {
            messageCoreDataF = this.u.f(conversationIdType2, selfIdentityId4, str4);
        } else if (iIntValue == i3) {
            messageCoreDataF = this.u.e(conversationIdType2, selfIdentityId4, str4, str5, false);
        } else if (iIntValue != 3) {
            cqaz.c(a.g(iIntValue, "invalid message type "));
            messageCoreDataF = this.u.f(conversationIdType2, selfIdentityId4, str4);
        } else {
            messageCoreDataF = this.u.m(conversationIdType2, selfIdentityId4, ((chtk) this.as.b()).b(i5), str4, "text/plain");
        }
        if (list5 != null) {
            Iterator it9 = list5.iterator();
            while (it9.hasNext()) {
                messageCoreDataF.aM((MessagePartCoreData) it9.next());
            }
        }
        if (list4 == null) {
            return messageCoreDataF;
        }
        try {
            byte[] bArr = new byte[list4.size()];
            Iterator it10 = list4.iterator();
            int i9 = i2;
            while (it10.hasNext()) {
                bArr[i9] = ((Number) it10.next()).byteValue();
                i9++;
            }
            fhaz fhazVar = (fhaz) evsn.parseFrom(fhaz.a, bArr, evrr.a());
            fhazVar.getClass();
            messageCoreDataF.bV(fhazVar);
            return messageCoreDataF;
        } catch (evtj e) {
            throw new IllegalStateException("Fail to parse traceId.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void c(MessageCoreData messageCoreData) throws IOException {
        final MessageCoreData messageCoreDataY = messageCoreData.y();
        Iterator it = messageCoreData.M().iterator();
        while (it.hasNext()) {
            messageCoreDataY.aM((MessagePartCoreData) it.next());
        }
        eieu eieuVarA = eiiy.a("InsertNewMessageProcessor::onPendingNewMessage");
        try {
            ((awlc) this.aw.b()).d(new Consumer() { // from class: axqh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    byee byeeVar = (byee) obj;
                    eksp ekspVar = axrj.a;
                    byeeVar.getClass();
                    byeeVar.fW(messageCoreDataY);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            fczl.a(eieuVarA, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(final axqf axqfVar) {
        this.v.b(new ejxr() { // from class: axqp
            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:253:0x070d */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:274:0x01c3 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX DEBUG: Type inference failed for r12v3. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:115:0x02e2 A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #2 {all -> 0x0025, blocks: (B:6:0x0022, B:14:0x0042, B:17:0x0049, B:23:0x005d, B:30:0x008e, B:32:0x009c, B:34:0x00a6, B:41:0x00ee, B:43:0x0109, B:45:0x0116, B:49:0x0135, B:51:0x015f, B:55:0x0181, B:61:0x01a8, B:63:0x01b0, B:70:0x01ef, B:76:0x0206, B:98:0x029b, B:101:0x02b4, B:107:0x02bc, B:108:0x02bf, B:115:0x02e2, B:117:0x02f9, B:121:0x0316, B:123:0x0331, B:125:0x033e, B:144:0x037e, B:110:0x02c1, B:112:0x02ce, B:80:0x0213, B:87:0x0231, B:91:0x023e, B:94:0x0247, B:52:0x016e, B:54:0x017a, B:56:0x0184, B:57:0x0189), top: B:266:0x0022, inners: #4, #8 }] */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0302 A[Catch: all -> 0x070f, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x070f, blocks: (B:3:0x001c, B:11:0x002b, B:20:0x0050, B:28:0x006d, B:38:0x00b9, B:47:0x011e, B:59:0x0194, B:67:0x01c5, B:71:0x01fa, B:96:0x028b, B:113:0x02d9, B:119:0x0302, B:127:0x0347, B:83:0x0226, B:88:0x0234, B:92:0x0241, B:65:0x01b7, B:19:0x004e), top: B:277:0x001c }] */
            /* JADX WARN: Removed duplicated region for block: B:127:0x0347 A[Catch: all -> 0x070f, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x070f, blocks: (B:3:0x001c, B:11:0x002b, B:20:0x0050, B:28:0x006d, B:38:0x00b9, B:47:0x011e, B:59:0x0194, B:67:0x01c5, B:71:0x01fa, B:96:0x028b, B:113:0x02d9, B:119:0x0302, B:127:0x0347, B:83:0x0226, B:88:0x0234, B:92:0x0241, B:65:0x01b7, B:19:0x004e), top: B:277:0x001c }] */
            /* JADX WARN: Removed duplicated region for block: B:269:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x011e A[Catch: all -> 0x070f, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x070f, blocks: (B:3:0x001c, B:11:0x002b, B:20:0x0050, B:28:0x006d, B:38:0x00b9, B:47:0x011e, B:59:0x0194, B:67:0x01c5, B:71:0x01fa, B:96:0x028b, B:113:0x02d9, B:119:0x0302, B:127:0x0347, B:83:0x0226, B:88:0x0234, B:92:0x0241, B:65:0x01b7, B:19:0x004e), top: B:277:0x001c }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x01b7 A[Catch: all -> 0x070f, TRY_ENTER, TryCatch #10 {all -> 0x070f, blocks: (B:3:0x001c, B:11:0x002b, B:20:0x0050, B:28:0x006d, B:38:0x00b9, B:47:0x011e, B:59:0x0194, B:67:0x01c5, B:71:0x01fa, B:96:0x028b, B:113:0x02d9, B:119:0x0302, B:127:0x0347, B:83:0x0226, B:88:0x0234, B:92:0x0241, B:65:0x01b7, B:19:0x004e), top: B:277:0x001c }] */
            /* JADX WARN: Type inference failed for: r14v0, types: [eieu, java.io.Closeable] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12, types: [java.io.Closeable] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v19 */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v5, types: [fdci] */
            /* JADX WARN: Type inference failed for: r1v6 */
            /* JADX WARN: Type inference failed for: r1v8 */
            /* JADX WARN: Type inference failed for: r1v9 */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() throws IOException {
                final ?? fdciVar;
                Throwable th;
                Closeable closeable;
                cogw cogwVar;
                boolean z;
                boolean z2;
                elny elnyVar;
                int i;
                int i2;
                Integer num;
                MessageUsageStatisticsData messageUsageStatisticsData;
                Throwable th2;
                bajf bajfVar;
                Action action;
                ConversationIdType conversationIdType;
                MessageCoreData messageCoreData;
                final fdci fdciVar2;
                List list;
                bvdk bvdkVar;
                long j;
                bajf bajfVar2;
                eiju eijuVarE;
                axqf axqfVar2 = axqfVar;
                boolean z3 = axqfVar2.m;
                boolean z4 = axqfVar2.i;
                int i3 = axqfVar2.g;
                final boolean z5 = axqfVar2.k;
                MessageCoreData messageCoreData2 = axqfVar2.b;
                int i4 = axqfVar2.h;
                final boolean z6 = axqfVar2.l;
                axrj axrjVar = this;
                boolean z7 = axqfVar2.n;
                ?? A = eiiy.a("InsertNewMessageProcessor#executeAction");
                try {
                    axrjVar.R = z7;
                    elny elnyVar2 = axqfVar2.e;
                    if (elnyVar2 == null) {
                        try {
                            elnyVar2 = elny.UNKNOWN_BUGLE_MESSAGE_SOURCE;
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = A;
                        }
                    }
                    elny elnyVar3 = elnyVar2;
                    cogw cogwVar2 = axrjVar.p;
                    final Instant instantF = cogwVar2.f();
                    ((eksl) axrj.b.h()).q("Starting InsertNewMessageProcessor.");
                    String str = axqfVar2.j;
                    bvdk bvdkVarC = (str == null || str.length() == 0) ? bvdk.UNARCHIVED : bvdk.c(str);
                    fdci fdciVar3 = new fdci();
                    fdciVar3.a = messageCoreData2;
                    boolean z8 = axqfVar2.o || axrjVar.k((MessageCoreData) fdciVar3.a);
                    final envi enviVarA = cgdh.a(envi.MESSAGE_TYPE_UNKNOWN, (MessageCoreData) fdciVar3.a);
                    ConversationIdType conversationIdTypeA = ((MessageCoreData) fdciVar3.a).A();
                    conversationIdTypeA.getClass();
                    boolean z9 = ((MessageCoreData) fdciVar3.a).cX() && (((aqyw) axrjVar.L.b()).a() || !((MessageCoreData) fdciVar3.a).cl()) && ((axka) axrjVar.E.b()).b(conversationIdTypeA);
                    MessageUsageStatisticsData messageUsageStatisticsDataZ = ((MessageCoreData) fdciVar3.a).z();
                    messageUsageStatisticsDataZ.getClass();
                    fdciVar = new fdci();
                    fdciVar.a = fcvo.a;
                    boolean zBooleanValue = ((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue();
                    axrf axrfVar = axqfVar2.p;
                    if (zBooleanValue) {
                        List listK = ((bakt) axrjVar.e.b()).K(conversationIdTypeA);
                        listK.getClass();
                        fdciVar.a = listK;
                        if (((List) fdciVar.a).isEmpty()) {
                            ((eksl) axrj.b.i()).q("InsertNewMessageProcessor: Can't insert message for sending - no recipients.");
                            if (axrfVar != null) {
                                axrfVar.a();
                            }
                            fczl.a(A, null);
                        } else {
                            fdci fdciVar4 = new fdci();
                            fcsu fcsuVar = axrjVar.y;
                            if (((bays) fcsuVar.b()).a().booleanValue()) {
                                bays baysVar = (bays) fcsuVar.b();
                                cogwVar = cogwVar2;
                                MessageCoreData messageCoreData3 = (MessageCoreData) fdciVar3.a;
                                z = z3;
                                List list2 = (List) fdciVar.a;
                                messageCoreData3.getClass();
                                list2.getClass();
                                z2 = z4;
                                Boolean boolA = baysVar.a();
                                elnyVar = elnyVar3;
                                if (fdbq.f(boolA, true)) {
                                    i = i3;
                                    eijuVarE = auvw.c(baysVar.d, fcyi.a, fdjz.a, new bayr(baysVar, messageCoreData3, list2, null));
                                } else {
                                    i = i3;
                                    if (!fdbq.f(boolA, false)) {
                                        throw new fctg();
                                    }
                                    eijuVarE = eijx.e(messageCoreData3);
                                    eijuVarE.getClass();
                                }
                                fdciVar4.a = eijuVarE;
                            } else {
                                cogwVar = cogwVar2;
                                z = z3;
                                z2 = z4;
                                elnyVar = elnyVar3;
                                i = i3;
                            }
                            if (((Boolean) ((cczi) axqd.a.get()).e()).booleanValue()) {
                                Map map = axrjVar.P;
                                bajf bajfVarA = map.containsKey(conversationIdTypeA) ? (bajf) map.get(conversationIdTypeA) : ((bapl) axrjVar.f.b()).a(conversationIdTypeA);
                                try {
                                    if (bajfVarA == null) {
                                        throw new IllegalStateException(a.h(conversationIdTypeA, "Conversation ", " does not exist"));
                                    }
                                    final bajf bajfVar3 = bajfVarA;
                                    final elny elnyVar4 = elnyVar;
                                    Integer numA = axrjVar.a(bajfVar3, (MessageCoreData) fdciVar3.a, i, i4, elnyVar4);
                                    final axrj axrjVar2 = axrjVar;
                                    if (((MessageCoreData) fdciVar3.a).ag().isEmpty()) {
                                        ((cidb) axrjVar2.M.b()).a(2);
                                    }
                                    boolean zT = messageUsageStatisticsDataZ.t();
                                    DeviceData deviceData = axqfVar2.c;
                                    if (zT) {
                                        i2 = 1;
                                        num = numA;
                                        MessageCoreData messageCoreData4 = (MessageCoreData) fdciVar3.a;
                                        if (!(messageUsageStatisticsDataZ instanceof BackgroundLoadingMessageUsageStatisticsData)) {
                                            if (deviceData != null) {
                                                messageUsageStatisticsDataZ.r(deviceData);
                                            }
                                            if (bajfVar3.e() != -1) {
                                                messageUsageStatisticsDataZ.s();
                                            }
                                            elwq elwqVarL = messageUsageStatisticsDataZ.l();
                                            if (elwqVarL != null) {
                                                Optional optionalAg = messageCoreData4.ag();
                                                final fdap fdapVar = new fdap() { // from class: axqi
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj) {
                                                        return ((cjpo) axrjVar2.F.b()).f((aubq) obj);
                                                    }
                                                };
                                                Object objOrElseGet = optionalAg.map(new Function() { // from class: axqj
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj) {
                                                        eksp ekspVar = axrj.a;
                                                        return fdapVar.invoke(obj);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).orElseGet(new Supplier() { // from class: axqk
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Supplier
                                                    public final Object get() {
                                                        ((eksl) axrj.b.j()).q("SelfIdentityChatEndpoint not present on the message");
                                                        elry elryVar = (elry) elrz.a.createBuilder();
                                                        elryVar.getClass();
                                                        evsn evsnVarBuild = elryVar.build();
                                                        evsnVarBuild.getClass();
                                                        return (elrz) evsnVarBuild;
                                                    }
                                                });
                                                objOrElseGet.getClass();
                                                elwm elwmVar = (elwm) elwqVarL.toBuilder();
                                                elwmVar.copyOnWrite();
                                                elwq elwqVar = (elwq) elwmVar.instance;
                                                elwqVar.c = (elrz) objOrElseGet;
                                                elwqVar.b |= 1;
                                                elwq elwqVar2 = (elwq) elwmVar.build();
                                                messageUsageStatisticsDataZ.p(elwqVar2);
                                                messageCoreData4.bv(elwqVar2);
                                            }
                                        }
                                    } else {
                                        MessageUsageStatisticsData messageUsageStatisticsData2 = axqfVar2.d;
                                        if (messageUsageStatisticsData2 != null && messageUsageStatisticsData2.t()) {
                                            messageUsageStatisticsData = messageUsageStatisticsData2;
                                            i2 = 1;
                                            num = numA;
                                            MessageCoreData messageCoreDataO = ((baxe) axrjVar2.g.b()).o(conversationIdTypeA);
                                            if (fdciVar4.a != null) {
                                                try {
                                                    try {
                                                        eieu eieuVarA = eiiy.a("InsertNewMessageProcessor#executeAction#onBeforeInsertionFuture");
                                                        try {
                                                            ListenableFuture listenableFuture = (ListenableFuture) fdciVar4.a;
                                                            eieuVarA.b(listenableFuture);
                                                            Object obj = ((eiju) listenableFuture).get();
                                                            obj.getClass();
                                                            fdciVar3.a = obj;
                                                            fczl.a(eieuVarA, null);
                                                        } finally {
                                                        }
                                                    } catch (InterruptedException e) {
                                                        ((cden) axrjVar2.A.b()).b(e);
                                                    }
                                                } catch (ExecutionException e2) {
                                                    ((cden) axrjVar2.A.b()).b(e2);
                                                }
                                            }
                                            ((MessageCoreData) fdciVar3.a).bE(messageUsageStatisticsData);
                                            if (num != null) {
                                                ((eksl) axrj.b.j()).t("InsertNewMessageProcessor: No subscription ID found for conversation self Id. Silently quitting! (selfParticipantId=%s)", ((MessageCoreData) fdciVar3.a).v());
                                                if (axrfVar != null) {
                                                    axrfVar.a();
                                                }
                                                fczl.a(A, null);
                                            } else if (!((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
                                                List listK2 = ((bakt) axrjVar2.e.b()).K(conversationIdTypeA);
                                                listK2.getClass();
                                                fdciVar.a = listK2;
                                                if (((List) fdciVar.a).isEmpty()) {
                                                    ((eksl) axrj.b.i()).q("InsertNewMessageProcessor: Can't insert message for sending - no recipients.");
                                                    if (axrfVar != null) {
                                                        axrfVar.a();
                                                    }
                                                    fczl.a(A, null);
                                                } else {
                                                    int iD = ((MessageCoreData) fdciVar3.a).d();
                                                    eieu eieuVarA2 = eiiy.a("InsertNewMessageProcessor#executeAction#insertMessage");
                                                    long j2 = axqfVar2.f;
                                                    Action action2 = axqfVar2.a;
                                                    try {
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        th2 = th;
                                                        fdciVar = bajfVar3;
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th5) {
                                                            fczl.a(eieuVarA2, th2);
                                                            throw th5;
                                                        }
                                                    }
                                                    if (iD == 0) {
                                                        bajfVar = bajfVar3;
                                                        bajfVar3 = A;
                                                        action = action2;
                                                        conversationIdType = conversationIdTypeA;
                                                        messageCoreData = messageCoreDataO;
                                                        fdciVar2 = fdciVar3;
                                                        try {
                                                            int iIntValue = num.intValue();
                                                            MessageCoreData messageCoreData5 = (MessageCoreData) fdciVar2.a;
                                                            List list3 = (List) fdciVar.a;
                                                            if (axrjVar2.j.e(iIntValue)) {
                                                                messageCoreData5.cb();
                                                                ((eksl) axrj.b.h()).C("InsertNewMessageProcessor: 7-bit encoding translation is enabled for messageId: %s {x-message-id:%d}", messageCoreData5.C(), messageCoreData5.t());
                                                            }
                                                            for (MessageCoreData messageCoreData6 : axrj.l(messageCoreData5)) {
                                                                fcsu fcsuVar2 = axrjVar2.y;
                                                                if (((bays) fcsuVar2.b()).a().booleanValue()) {
                                                                    ((bays) fcsuVar2.b()).c(messageCoreData6);
                                                                }
                                                                Object obj2 = messageCoreData6.M().get(0);
                                                                obj2.getClass();
                                                                MessagePartCoreData messagePartCoreData = (MessagePartCoreData) obj2;
                                                                if (messagePartCoreData.bk()) {
                                                                    messagePartCoreData.aq("text/plain");
                                                                    messagePartCoreData.aI(axrjVar2.s.a(messagePartCoreData));
                                                                    axrjVar2.g(bajfVar, iIntValue, messageCoreData6, j2, list3, bvdkVarC);
                                                                    list = list3;
                                                                    bvdkVar = bvdkVarC;
                                                                } else {
                                                                    list = list3;
                                                                    bvdkVar = bvdkVarC;
                                                                    if (messagePartCoreData.aX()) {
                                                                        axrjVar2.f(bajfVar, iIntValue, messageCoreData6, j2, axrjVar2.p.f().toEpochMilli(), action);
                                                                    } else {
                                                                        list3 = list;
                                                                        bvdkVarC = bvdkVar;
                                                                        axrjVar2.g(bajfVar, iIntValue, messageCoreData6, j2, list3, bvdkVarC);
                                                                    }
                                                                }
                                                                list3 = list;
                                                                bvdkVarC = bvdkVar;
                                                            }
                                                        } catch (Throwable th6) {
                                                            fdciVar = bajfVar3;
                                                            th2 = th6;
                                                        }
                                                    } else if (iD == i2 || iD == 2) {
                                                        bajfVar = bajfVar3;
                                                        bajfVar3 = A;
                                                        action = action2;
                                                        conversationIdType = conversationIdTypeA;
                                                        messageCoreData = messageCoreDataO;
                                                        fdciVar2 = fdciVar3;
                                                        int iIntValue2 = num.intValue();
                                                        MessageCoreData messageCoreData7 = (MessageCoreData) fdciVar2.a;
                                                        eieu eieuVarA3 = eiiy.a("InsertNewMessageProcessor::insertSendingMms");
                                                        try {
                                                            axrjVar2.f(bajfVar, iIntValue2, messageCoreData7, j2, axja.a(axrjVar2.p.f().toEpochMilli()), action);
                                                            fczl.a(eieuVarA3, null);
                                                        } finally {
                                                            try {
                                                                throw th;
                                                            } finally {
                                                            }
                                                        }
                                                    } else if (iD == 3) {
                                                        bajfVar = bajfVar3;
                                                        bajfVar3 = A;
                                                        action = action2;
                                                        messageCoreData = messageCoreDataO;
                                                        fdciVar2 = fdciVar3;
                                                        int iIntValue3 = num.intValue();
                                                        MessageCoreData messageCoreData8 = (MessageCoreData) fdciVar2.a;
                                                        messageCoreData8.getClass();
                                                        eieu eieuVarA4 = eiiy.a("InsertNewMessageProcessor::insertSendingRcs");
                                                        try {
                                                            if (((aqsh) axrjVar2.C.b()).a()) {
                                                                if (bajfVar.D() != messageCoreData8.cB()) {
                                                                    ekrw ekrwVarJ = axrj.c.j();
                                                                    conversationIdType = conversationIdTypeA;
                                                                    j = j2;
                                                                    ekrwVarJ.X(eksq.a, "BugleDataModel");
                                                                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                                                                    ekrdVar.Z(eksk.MEDIUM);
                                                                    ekrdVar.X(cqnc.b, messageCoreData8.C());
                                                                    ekrdVar.X(cqnc.s, bajfVar.J());
                                                                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/InsertNewMessageProcessor", "logEncryptionStatusDiscrepancy", 1302, "InsertNewMessageProcessor.kt")).H("Encryption status does not match. Message: %b, conversation: %b", messageCoreData8.cB(), bajfVar.D());
                                                                } else {
                                                                    conversationIdType = conversationIdTypeA;
                                                                    j = j2;
                                                                }
                                                                if (axrjVar2.O.a() && messageCoreData8.cB()) {
                                                                    messageCoreData8.bu(cbqz.b);
                                                                }
                                                            } else {
                                                                conversationIdType = conversationIdTypeA;
                                                                j = j2;
                                                                if (bajfVar.D()) {
                                                                    messageCoreData8.by();
                                                                    if (axrjVar2.O.a()) {
                                                                        messageCoreData8.bu(cbqz.b);
                                                                    }
                                                                }
                                                            }
                                                            for (MessageCoreData messageCoreData9 : axrj.l(messageCoreData8)) {
                                                                fcsu fcsuVar3 = axrjVar2.y;
                                                                if (((bays) fcsuVar3.b()).a().booleanValue()) {
                                                                    ((bays) fcsuVar3.b()).c(messageCoreData9);
                                                                }
                                                                axrjVar2.f(bajfVar, iIntValue3, messageCoreData9, j, axrjVar2.p.f().toEpochMilli(), action);
                                                            }
                                                            fczl.a(eieuVarA4, null);
                                                        } finally {
                                                        }
                                                    } else {
                                                        if (iD != 4) {
                                                            if (iD != 7) {
                                                                try {
                                                                    ((eksl) axrj.b.j()).r("InsertNewMessageProcessor: unknown protocol %d", iD);
                                                                    if (axrfVar != null) {
                                                                        axrfVar.a();
                                                                    }
                                                                    fczl.a(eieuVarA2, null);
                                                                    fczl.a(A, null);
                                                                } catch (Throwable th7) {
                                                                    th2 = th7;
                                                                    fdciVar = A;
                                                                }
                                                            } else {
                                                                try {
                                                                    final int iIntValue4 = num.intValue();
                                                                    final MessageCoreData messageCoreData10 = (MessageCoreData) fdciVar3.a;
                                                                    messageCoreData10.getClass();
                                                                    final int iE = bajfVar3.E();
                                                                    final long epochMilli = axrjVar2.p.f().toEpochMilli();
                                                                    dqsn dqsnVar = axrjVar2.v;
                                                                    bajfVar2 = A;
                                                                    fdciVar2 = fdciVar3;
                                                                    try {
                                                                        Runnable runnable = new Runnable() { // from class: axqw
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                MessageCoreData messageCoreData11 = messageCoreData10;
                                                                                long j3 = epochMilli;
                                                                                bajf bajfVar4 = bajfVar3;
                                                                                messageCoreData11.ce(bajfVar4.J(), null, j3);
                                                                                int i5 = iE;
                                                                                axrj axrjVar3 = axrjVar2;
                                                                                axrjVar3.e(messageCoreData11, i5, iIntValue4, j3);
                                                                                if (messageCoreData11.cF()) {
                                                                                    return;
                                                                                }
                                                                                ((baqi) axrjVar3.h.b()).e(bajfVar4.J(), messageCoreData11.C(), Long.valueOf(j3), bvdk.UNARCHIVED, false);
                                                                            }
                                                                        };
                                                                        bajfVar = bajfVar3;
                                                                        axrjVar2 = axrjVar2;
                                                                        dqsnVar.d("InsertNewMessageProcessor#insertSendingSatelliteMessage", runnable);
                                                                        action = action2;
                                                                        conversationIdType = conversationIdTypeA;
                                                                        messageCoreData = messageCoreDataO;
                                                                        bajfVar3 = bajfVar2;
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        th2 = th;
                                                                        fdciVar = bajfVar2;
                                                                        throw th2;
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    bajfVar2 = A;
                                                                }
                                                            }
                                                            throw th2;
                                                        }
                                                        fdciVar2 = fdciVar3;
                                                        bajfVar = bajfVar3;
                                                        try {
                                                            final MessageCoreData messageCoreData11 = (MessageCoreData) fdciVar2.a;
                                                            messageCoreData = messageCoreDataO;
                                                            bajfVar3 = A;
                                                            action = action2;
                                                            messageCoreData11.ce(messageCoreData11.A(), null, axja.a(axrjVar2.p.f().toEpochMilli()));
                                                            axrjVar2.v.c("InsertNewMessageProcessor#insertSendingCloudSyncMessage", new ejxr() { // from class: axqg
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.ejxr
                                                                public final Object get() {
                                                                    return ((bauh) axrjVar2.w.b()).a(messageCoreData11);
                                                                }
                                                            });
                                                            if (j2 != 0) {
                                                                axrjVar2.q.d("Bugle.UI.ConversationActivity.Send.Duration.Cloud.Sync", messageCoreData11.C().b(), j2);
                                                            }
                                                            ((ajhd) axrjVar2.r.b()).U(messageCoreData11);
                                                            conversationIdType = conversationIdTypeA;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            bajfVar3 = A;
                                                            th2 = th;
                                                            fdciVar = bajfVar3;
                                                            throw th2;
                                                        }
                                                    }
                                                    eksl ekslVar = (eksl) axrj.b.h();
                                                    ekslVar.X(cqnc.s, bajfVar.J());
                                                    ekslVar.X(cqnc.b, ((MessageCoreData) fdciVar2.a).C());
                                                    ekslVar.X(cqnc.C, ((MessageCoreData) fdciVar2.a).ax());
                                                    ekslVar.X(cqnc.k, ((MessageCoreData) fdciVar2.a).aI());
                                                    ekslVar.X(cqnc.m, ((MessageCoreData) fdciVar2.a).al());
                                                    ekslVar.X(cqnc.n, ((MessageCoreData) fdciVar2.a).ak());
                                                    ekslVar.X(cqnc.d, Long.valueOf(((MessageCoreData) fdciVar2.a).t()));
                                                    ekslVar.X(cqnc.l, ((MessageCoreData) fdciVar2.a).aF());
                                                    ekslVar.X(cqnc.o, ((MessageCoreData) fdciVar2.a).aj());
                                                    ekslVar.X(cqnc.M, Long.valueOf(((MessageCoreData) fdciVar2.a).n()));
                                                    ekslVar.X(cqnc.j, ((MessageCoreData) fdciVar2.a).aJ());
                                                    ekslVar.X(cqnc.F, ((MessageCoreData) fdciVar2.a).D());
                                                    ekslVar.q("InsertNewMessageProcessor: inserted.");
                                                    try {
                                                        fczl.a(eieuVarA2, null);
                                                        ?? r1 = bajfVar3;
                                                        final Integer num2 = num;
                                                        final axrj axrjVar3 = axrjVar2;
                                                        final Action action3 = action;
                                                        final boolean z10 = z8;
                                                        final boolean z11 = z9;
                                                        final boolean z12 = z;
                                                        final boolean z13 = z2;
                                                        final MessageCoreData messageCoreData12 = messageCoreData;
                                                        final ConversationIdType conversationIdType2 = conversationIdType;
                                                        fdae fdaeVar = new fdae() { // from class: axra
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdae
                                                            public final Object invoke() {
                                                                final Instant instant = instantF;
                                                                instant.getClass();
                                                                final MessageCoreData messageCoreData13 = (MessageCoreData) fdciVar2.a;
                                                                final List list4 = (List) fdciVar.a;
                                                                final envi enviVar = enviVarA;
                                                                final int iIntValue5 = num2.intValue();
                                                                enviVar.getClass();
                                                                final boolean z14 = z10;
                                                                final elny elnyVar5 = elnyVar4;
                                                                final boolean z15 = z12;
                                                                final ConversationIdType conversationIdType3 = conversationIdType2;
                                                                final boolean z16 = z13;
                                                                final axrj axrjVar4 = axrjVar3;
                                                                final boolean z17 = z5;
                                                                final Action action4 = action3;
                                                                final boolean z18 = z6;
                                                                final MessageCoreData messageCoreData14 = messageCoreData12;
                                                                final boolean z19 = z11;
                                                                return (fctx) axrjVar4.v.b(new ejxr() { // from class: axqz
                                                                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                                                    /* JADX WARN: Removed duplicated region for block: B:110:0x0250  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:119:0x027d  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:132:0x02d3  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:155:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                                                    /* JADX WARN: Removed duplicated region for block: B:54:0x00c7 A[Catch: all -> 0x02f5, TryCatch #3 {all -> 0x02f5, blocks: (B:3:0x0012, B:8:0x0033, B:10:0x0041, B:13:0x004a, B:17:0x005b, B:40:0x00a4, B:42:0x00a8, B:45:0x00b2, B:50:0x00b9, B:51:0x00bc, B:52:0x00bd, B:54:0x00c7, B:55:0x00c9, B:57:0x00d2, B:59:0x00ff, B:61:0x0112, B:63:0x0120, B:65:0x012e, B:66:0x0146, B:68:0x0171, B:70:0x0183, B:72:0x019d, B:85:0x01e5, B:88:0x01ef, B:89:0x01fd, B:91:0x0203, B:93:0x020f, B:97:0x0218, B:99:0x021e, B:102:0x0224, B:105:0x0229, B:107:0x0236, B:73:0x01a9, B:75:0x01b3, B:76:0x01bc, B:77:0x01c1, B:78:0x01c2, B:79:0x01ce, B:81:0x01d4, B:83:0x01e0, B:56:0x00cd, B:24:0x0075, B:28:0x007f, B:32:0x0087, B:38:0x009f, B:138:0x02f1, B:139:0x02f4, B:12:0x0047, B:7:0x0030, B:136:0x02ef, B:44:0x00af, B:48:0x00b7, B:14:0x0053, B:19:0x005f, B:21:0x006b, B:23:0x0071, B:26:0x0079, B:34:0x008b, B:37:0x009b), top: B:147:0x0012, inners: #0, #4, #6, #7, #8 }] */
                                                                    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd A[Catch: all -> 0x02f5, TryCatch #3 {all -> 0x02f5, blocks: (B:3:0x0012, B:8:0x0033, B:10:0x0041, B:13:0x004a, B:17:0x005b, B:40:0x00a4, B:42:0x00a8, B:45:0x00b2, B:50:0x00b9, B:51:0x00bc, B:52:0x00bd, B:54:0x00c7, B:55:0x00c9, B:57:0x00d2, B:59:0x00ff, B:61:0x0112, B:63:0x0120, B:65:0x012e, B:66:0x0146, B:68:0x0171, B:70:0x0183, B:72:0x019d, B:85:0x01e5, B:88:0x01ef, B:89:0x01fd, B:91:0x0203, B:93:0x020f, B:97:0x0218, B:99:0x021e, B:102:0x0224, B:105:0x0229, B:107:0x0236, B:73:0x01a9, B:75:0x01b3, B:76:0x01bc, B:77:0x01c1, B:78:0x01c2, B:79:0x01ce, B:81:0x01d4, B:83:0x01e0, B:56:0x00cd, B:24:0x0075, B:28:0x007f, B:32:0x0087, B:38:0x009f, B:138:0x02f1, B:139:0x02f4, B:12:0x0047, B:7:0x0030, B:136:0x02ef, B:44:0x00af, B:48:0x00b7, B:14:0x0053, B:19:0x005f, B:21:0x006b, B:23:0x0071, B:26:0x0079, B:34:0x008b, B:37:0x009b), top: B:147:0x0012, inners: #0, #4, #6, #7, #8 }] */
                                                                    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff A[Catch: all -> 0x02f5, TryCatch #3 {all -> 0x02f5, blocks: (B:3:0x0012, B:8:0x0033, B:10:0x0041, B:13:0x004a, B:17:0x005b, B:40:0x00a4, B:42:0x00a8, B:45:0x00b2, B:50:0x00b9, B:51:0x00bc, B:52:0x00bd, B:54:0x00c7, B:55:0x00c9, B:57:0x00d2, B:59:0x00ff, B:61:0x0112, B:63:0x0120, B:65:0x012e, B:66:0x0146, B:68:0x0171, B:70:0x0183, B:72:0x019d, B:85:0x01e5, B:88:0x01ef, B:89:0x01fd, B:91:0x0203, B:93:0x020f, B:97:0x0218, B:99:0x021e, B:102:0x0224, B:105:0x0229, B:107:0x0236, B:73:0x01a9, B:75:0x01b3, B:76:0x01bc, B:77:0x01c1, B:78:0x01c2, B:79:0x01ce, B:81:0x01d4, B:83:0x01e0, B:56:0x00cd, B:24:0x0075, B:28:0x007f, B:32:0x0087, B:38:0x009f, B:138:0x02f1, B:139:0x02f4, B:12:0x0047, B:7:0x0030, B:136:0x02ef, B:44:0x00af, B:48:0x00b7, B:14:0x0053, B:19:0x005f, B:21:0x006b, B:23:0x0071, B:26:0x0079, B:34:0x008b, B:37:0x009b), top: B:147:0x0012, inners: #0, #4, #6, #7, #8 }] */
                                                                    /* JADX WARN: Removed duplicated region for block: B:68:0x0171 A[Catch: all -> 0x02f5, TryCatch #3 {all -> 0x02f5, blocks: (B:3:0x0012, B:8:0x0033, B:10:0x0041, B:13:0x004a, B:17:0x005b, B:40:0x00a4, B:42:0x00a8, B:45:0x00b2, B:50:0x00b9, B:51:0x00bc, B:52:0x00bd, B:54:0x00c7, B:55:0x00c9, B:57:0x00d2, B:59:0x00ff, B:61:0x0112, B:63:0x0120, B:65:0x012e, B:66:0x0146, B:68:0x0171, B:70:0x0183, B:72:0x019d, B:85:0x01e5, B:88:0x01ef, B:89:0x01fd, B:91:0x0203, B:93:0x020f, B:97:0x0218, B:99:0x021e, B:102:0x0224, B:105:0x0229, B:107:0x0236, B:73:0x01a9, B:75:0x01b3, B:76:0x01bc, B:77:0x01c1, B:78:0x01c2, B:79:0x01ce, B:81:0x01d4, B:83:0x01e0, B:56:0x00cd, B:24:0x0075, B:28:0x007f, B:32:0x0087, B:38:0x009f, B:138:0x02f1, B:139:0x02f4, B:12:0x0047, B:7:0x0030, B:136:0x02ef, B:44:0x00af, B:48:0x00b7, B:14:0x0053, B:19:0x005f, B:21:0x006b, B:23:0x0071, B:26:0x0079, B:34:0x008b, B:37:0x009b), top: B:147:0x0012, inners: #0, #4, #6, #7, #8 }] */
                                                                    /* JADX WARN: Removed duplicated region for block: B:84:0x01e4  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:88:0x01ef A[Catch: all -> 0x02f5, TRY_ENTER, TryCatch #3 {all -> 0x02f5, blocks: (B:3:0x0012, B:8:0x0033, B:10:0x0041, B:13:0x004a, B:17:0x005b, B:40:0x00a4, B:42:0x00a8, B:45:0x00b2, B:50:0x00b9, B:51:0x00bc, B:52:0x00bd, B:54:0x00c7, B:55:0x00c9, B:57:0x00d2, B:59:0x00ff, B:61:0x0112, B:63:0x0120, B:65:0x012e, B:66:0x0146, B:68:0x0171, B:70:0x0183, B:72:0x019d, B:85:0x01e5, B:88:0x01ef, B:89:0x01fd, B:91:0x0203, B:93:0x020f, B:97:0x0218, B:99:0x021e, B:102:0x0224, B:105:0x0229, B:107:0x0236, B:73:0x01a9, B:75:0x01b3, B:76:0x01bc, B:77:0x01c1, B:78:0x01c2, B:79:0x01ce, B:81:0x01d4, B:83:0x01e0, B:56:0x00cd, B:24:0x0075, B:28:0x007f, B:32:0x0087, B:38:0x009f, B:138:0x02f1, B:139:0x02f4, B:12:0x0047, B:7:0x0030, B:136:0x02ef, B:44:0x00af, B:48:0x00b7, B:14:0x0053, B:19:0x005f, B:21:0x006b, B:23:0x0071, B:26:0x0079, B:34:0x008b, B:37:0x009b), top: B:147:0x0012, inners: #0, #4, #6, #7, #8 }] */
                                                                    @Override // defpackage.ejxr
                                                                    /*
                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                    */
                                                                    public final Object get() throws IOException {
                                                                        boolean zI;
                                                                        MessageIdType messageIdTypeC;
                                                                        eiju eijuVarE2;
                                                                        boolean zH;
                                                                        ConversationIdType conversationIdType4;
                                                                        final axrj axrjVar5 = axrjVar4;
                                                                        boolean z20 = z15;
                                                                        MessageCoreData messageCoreData15 = messageCoreData14;
                                                                        MessageCoreData messageCoreData16 = messageCoreData13;
                                                                        int i5 = iIntValue5;
                                                                        elny elnyVar6 = elnyVar5;
                                                                        eieu eieuVarA5 = eiiy.a("InsertNewMessageProcessor::onInsertedNewMessage");
                                                                        try {
                                                                            axrjVar5.t.c();
                                                                            ConversationIdType conversationIdTypeA2 = messageCoreData16.A();
                                                                            conversationIdTypeA2.getClass();
                                                                            if (((Boolean) axqd.b.e()).booleanValue() || !z14) {
                                                                                axrjVar5.h(messageCoreData16);
                                                                            }
                                                                            fcsu fcsuVar4 = axrjVar5.G;
                                                                            if (!((aqbh) fcsuVar4.b()).a() || !messageCoreData16.da()) {
                                                                                axxy.c(messageCoreData16);
                                                                            }
                                                                            messageCoreData16.getClass();
                                                                            eieuVarA5 = eiiy.a("InsertNewMessageProcessor::sendMessageBypassingMessageQueue");
                                                                            try {
                                                                                boolean z21 = axrjVar5.R;
                                                                                Action action5 = action4;
                                                                                boolean z22 = false;
                                                                                if (!z21) {
                                                                                    if (((aqbh) fcsuVar4.b()).a() && messageCoreData16.da()) {
                                                                                        zI = axrjVar5.i(action5, messageCoreData16);
                                                                                        fczl.a(eieuVarA5, null);
                                                                                    } else if (messageCoreData16.cX() && z19) {
                                                                                        zI = !((cjpo) axrjVar5.F.b()).n(i5) ? false : axrjVar5.i(action5, messageCoreData16);
                                                                                        fczl.a(eieuVarA5, null);
                                                                                    } else {
                                                                                        fczl.a(eieuVarA5, null);
                                                                                    }
                                                                                    if (!zI) {
                                                                                    }
                                                                                    messageIdTypeC = !messageCoreData16.C().c() ? axrjVar5.Q : messageCoreData16.C();
                                                                                    messageIdTypeC.getClass();
                                                                                    eksl ekslVar2 = (eksl) axrj.a.h();
                                                                                    ekslVar2.X(cqnc.r, conversationIdTypeA2.toString());
                                                                                    ekslVar2.X(cqnc.a, messageIdTypeC.b());
                                                                                    ekslVar2.H("Inserting new message sent (isNotified=%b, isHidden=%b)", messageCoreData16.cM(), messageCoreData16.cF());
                                                                                    if (!messageIdTypeC.c()) {
                                                                                        axrjVar5.k.a(messageIdTypeC);
                                                                                        if (((crlk) axrjVar5.m.b()).b() && !axrjVar5.n.a().b.isEmpty() && !((bakt) axrjVar5.e.b()).ad(conversationIdTypeA2)) {
                                                                                            ayeo ayeoVar = axrjVar5.T;
                                                                                            Object objE = crbf.c.e();
                                                                                            objE.getClass();
                                                                                            ayeoVar.a(conversationIdTypeA2, messageIdTypeC, ((Number) objE).intValue()).B(action5);
                                                                                        }
                                                                                    }
                                                                                    Optional optional = (Optional) axrjVar5.S.a.b();
                                                                                    optional.getClass();
                                                                                    new InitializeP2pConversationTrainingAction(optional).B(action5);
                                                                                    auvh.h(((crbi) axrjVar5.l.b()).b(z20, messageCoreData15, elnyVar6));
                                                                                    if (messageIdTypeC.c()) {
                                                                                        fcsu fcsuVar5 = axrjVar5.y;
                                                                                        if (((bays) fcsuVar5.b()).a().booleanValue()) {
                                                                                            bays baysVar2 = (bays) fcsuVar5.b();
                                                                                            messageCoreData16.getClass();
                                                                                            messageIdTypeC.getClass();
                                                                                            Boolean boolA2 = baysVar2.a();
                                                                                            if (fdbq.f(boolA2, true)) {
                                                                                                eijuVarE2 = auvw.c(baysVar2.d, fcyi.a, fdjz.a, new bayp(baysVar2, messageCoreData16, messageIdTypeC, null));
                                                                                            } else {
                                                                                                if (!fdbq.f(boolA2, false)) {
                                                                                                    throw new fctg();
                                                                                                }
                                                                                                eijuVarE2 = eijx.e(0);
                                                                                            }
                                                                                        } else {
                                                                                            for (bayk baykVar : (Set) axrjVar5.x.b()) {
                                                                                                if (baykVar.j()) {
                                                                                                    baykVar.f(messageCoreData16, messageIdTypeC);
                                                                                                }
                                                                                            }
                                                                                            eijuVarE2 = null;
                                                                                        }
                                                                                    } else {
                                                                                        eijuVarE2 = null;
                                                                                    }
                                                                                    zH = axrjVar5.o.h();
                                                                                    List<ParticipantsTable.BindData> list5 = list4;
                                                                                    if (zH) {
                                                                                        ArrayList arrayList = new ArrayList();
                                                                                        ArrayList arrayList2 = new ArrayList();
                                                                                        for (ParticipantsTable.BindData bindData : list5) {
                                                                                            if (!bbdl.k(bindData)) {
                                                                                                ArrayList arrayList3 = true != bbbe.c(bindData) ? arrayList : arrayList2;
                                                                                                String strV = bindData.V();
                                                                                                if (strV != null) {
                                                                                                    arrayList3.add(strV);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (eijuVarE2 != null) {
                                                                                        try {
                                                                                            dqle.a(eijuVarE2);
                                                                                        } catch (InterruptedException e3) {
                                                                                            ((cden) axrjVar5.A.b()).b(e3);
                                                                                        } catch (ExecutionException e4) {
                                                                                            ((cden) axrjVar5.A.b()).b(e4);
                                                                                        }
                                                                                    }
                                                                                    conversationIdType4 = conversationIdType3;
                                                                                    fczl.a(eieuVarA5, null);
                                                                                    if (!messageCoreData16.aa().isEmpty()) {
                                                                                        MessageIdType messageIdTypeC2 = !messageCoreData16.C().c() ? messageCoreData16.C() : axrjVar5.Q;
                                                                                        messageIdTypeC2.getClass();
                                                                                        if (!messageIdTypeC2.c()) {
                                                                                            ((cqyx) axrjVar5.d.b()).b(conversationIdType4, messageIdTypeC2, messageCoreData16.aa());
                                                                                        }
                                                                                    }
                                                                                    if (z16) {
                                                                                        if (messageCoreData16.dg() && list5.size() > 1) {
                                                                                            z22 = true;
                                                                                        }
                                                                                        ((baxe) axrjVar5.g.b()).ab(messageCoreData16.A(), messageCoreData16, true ^ z22);
                                                                                    }
                                                                                    if (z17 && !conversationIdType4.b()) {
                                                                                        ((eksl) axrj.a.h()).q("Quick reply message inserted into DB, initiating notification refresh from InsertNewMessageProcessor");
                                                                                        dqsn dqsnVar2 = axrjVar5.v;
                                                                                        dqsm dqsmVar = new dqsm() { // from class: axqx
                                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                            @Override // defpackage.dqsm
                                                                                            public final eieu a() {
                                                                                                eksp ekspVar = axrj.a;
                                                                                                return eiiy.a("InsertNewMessageProcessor::queueNotificationSyncInSiloExecution");
                                                                                            }
                                                                                        };
                                                                                        Objects.toString(conversationIdType4);
                                                                                        dqsnVar2.h(dqsmVar, conversationIdType4.toString().concat("queueNotificationSync"), new Runnable() { // from class: axqy
                                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                            @Override // java.lang.Runnable
                                                                                            public final void run() {
                                                                                                ((cgpi) axrjVar5.D.b()).c();
                                                                                            }
                                                                                        }, dqss.TXN_1);
                                                                                    }
                                                                                    if (z18) {
                                                                                        axrjVar5.z.f(Optional.of(enviVar), 4, Duration.between(instant, axrjVar5.p.f()));
                                                                                    }
                                                                                    return fctx.a;
                                                                                }
                                                                                fczl.a(eieuVarA5, null);
                                                                                if (!axrjVar5.R) {
                                                                                    eieuVarA5 = eiiy.a("InsertNewMessageProcessor::queueingPendingMessages");
                                                                                    try {
                                                                                        axtl.d(6, action5);
                                                                                        fczl.a(eieuVarA5, null);
                                                                                    } finally {
                                                                                    }
                                                                                }
                                                                                if (!messageCoreData16.C().c()) {
                                                                                }
                                                                                messageIdTypeC.getClass();
                                                                                eksl ekslVar22 = (eksl) axrj.a.h();
                                                                                ekslVar22.X(cqnc.r, conversationIdTypeA2.toString());
                                                                                ekslVar22.X(cqnc.a, messageIdTypeC.b());
                                                                                ekslVar22.H("Inserting new message sent (isNotified=%b, isHidden=%b)", messageCoreData16.cM(), messageCoreData16.cF());
                                                                                if (!messageIdTypeC.c()) {
                                                                                }
                                                                                Optional optional2 = (Optional) axrjVar5.S.a.b();
                                                                                optional2.getClass();
                                                                                new InitializeP2pConversationTrainingAction(optional2).B(action5);
                                                                                auvh.h(((crbi) axrjVar5.l.b()).b(z20, messageCoreData15, elnyVar6));
                                                                                if (messageIdTypeC.c()) {
                                                                                }
                                                                                zH = axrjVar5.o.h();
                                                                                List<ParticipantsTable.BindData> list52 = list4;
                                                                                if (zH) {
                                                                                }
                                                                                if (eijuVarE2 != null) {
                                                                                }
                                                                                conversationIdType4 = conversationIdType3;
                                                                                fczl.a(eieuVarA5, null);
                                                                                if (!messageCoreData16.aa().isEmpty()) {
                                                                                }
                                                                                if (z16) {
                                                                                }
                                                                                if (z17) {
                                                                                    ((eksl) axrj.a.h()).q("Quick reply message inserted into DB, initiating notification refresh from InsertNewMessageProcessor");
                                                                                    dqsn dqsnVar22 = axrjVar5.v;
                                                                                    dqsm dqsmVar2 = new dqsm() { // from class: axqx
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // defpackage.dqsm
                                                                                        public final eieu a() {
                                                                                            eksp ekspVar = axrj.a;
                                                                                            return eiiy.a("InsertNewMessageProcessor::queueNotificationSyncInSiloExecution");
                                                                                        }
                                                                                    };
                                                                                    Objects.toString(conversationIdType4);
                                                                                    dqsnVar22.h(dqsmVar2, conversationIdType4.toString().concat("queueNotificationSync"), new Runnable() { // from class: axqy
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            ((cgpi) axrjVar5.D.b()).c();
                                                                                        }
                                                                                    }, dqss.TXN_1);
                                                                                }
                                                                                if (z18) {
                                                                                }
                                                                                return fctx.a;
                                                                            } finally {
                                                                                try {
                                                                                    throw th;
                                                                                } finally {
                                                                                }
                                                                            }
                                                                        } finally {
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        if (axrfVar != null) {
                                                            axrfVar.a();
                                                        }
                                                        fdaeVar.invoke();
                                                        fczl.a(r1, null);
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        fdciVar = bajfVar3;
                                                        th = th;
                                                        closeable = fdciVar;
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                        i2 = 1;
                                        num = numA;
                                        messageUsageStatisticsDataZ = bajfVar3.h(elnyVar4, deviceData, cogwVar.f().toEpochMilli());
                                    }
                                    messageUsageStatisticsData = messageUsageStatisticsDataZ;
                                    MessageCoreData messageCoreDataO2 = ((baxe) axrjVar2.g.b()).o(conversationIdTypeA);
                                    if (fdciVar4.a != null) {
                                    }
                                    ((MessageCoreData) fdciVar3.a).bE(messageUsageStatisticsData);
                                    if (num != null) {
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                }
                            }
                        }
                        return fctx.a;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    fdciVar = A;
                }
                try {
                    throw th;
                } catch (Throwable th14) {
                    fczl.a(closeable, th);
                    throw th14;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(MessageCoreData messageCoreData, int i, int i2, long j) {
        MessageCoreData messageCoreData2;
        if (this.R) {
            messageCoreData.bk(j);
        }
        this.ak.g(messageCoreData);
        MessageIdType messageIdTypeA = ((bauh) this.w.b()).a(messageCoreData);
        messageIdTypeA.getClass();
        if (this.aD.a()) {
            ((ajhd) this.r.b()).C(messageCoreData, Integer.valueOf(i), i2, (elng) new axre().fM(((aurx) this.I.b()).C()));
            messageCoreData2 = messageCoreData;
        } else {
            AtomicReference atomicReference = this.K;
            if (atomicReference.get() == feds.UNKNOWN_CLOUD_SYNC_STATUS) {
                messageCoreData2 = messageCoreData;
                auvw.c(this.H, fcyi.a, fdjz.a, new axri(this, messageCoreData2, i, i2, null));
            } else {
                messageCoreData2 = messageCoreData;
                ((ajhd) this.r.b()).C(messageCoreData2, Integer.valueOf(i), i2, (elng) new axre().fM(atomicReference.get()));
            }
        }
        if (messageCoreData2.cX() && messageCoreData2.C().c() && !messageCoreData2.cl()) {
            messageCoreData2.cc(messageIdTypeA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void f(final bajf bajfVar, final int i, final MessageCoreData messageCoreData, long j, final long j2, final Action action) throws IOException {
        ContentType contentTypeF;
        messageCoreData.getClass();
        final ConversationIdType conversationIdTypeA = messageCoreData.A();
        conversationIdTypeA.getClass();
        int iC = messageCoreData.c();
        eieu eieuVarA = eiiy.a("InsertNewMessageProcessor::processParts");
        try {
            boolean z = true;
            if (iC != 1) {
                z = false;
            }
            boolean zBv = z;
            for (MessagePartCoreData messagePartCoreData : messageCoreData.M()) {
                bbae bbaeVar = (bbae) this.X.b();
                eieu eieuVarK = eiiy.k("MessagePartDatabaseOperations#readMessagePartProcessingFieldsFromDraft");
                try {
                    if (messagePartCoreData.w() != null) {
                        final Uri uriW = messagePartCoreData.w();
                        bhjx bhjxVarA = bhka.a();
                        bhjxVarA.A("readMessagePartProcessingFieldsFromDraft");
                        bhjxVarA.c(new Function() { // from class: bazt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bhjz bhjzVar = (bhjz) obj;
                                final Uri uri = uriW;
                                Function[] functionArr = {new Function() { // from class: bazu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bhjz bhjzVar2 = (bhjz) obj2;
                                        int iIntValue = bhka.c().intValue();
                                        if (iIntValue < 4020) {
                                            dqru.x("output_uri", iIntValue);
                                        }
                                        bhjzVar2.ap(new dqpj("draft_parts_view.processing_output_uri_parts", 1, uri));
                                        return bhjzVar2;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, new Function() { // from class: bazv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bhjz bhjzVar2 = (bhjz) obj2;
                                        bhjzVar2.ap(new dqpj("draft_parts_view.uri_parts", 1, uri));
                                        return bhjzVar2;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }};
                                bhjz[] bhjzVarArr = new bhjz[2];
                                for (int i2 = 0; i2 < 2; i2++) {
                                    Function function = functionArr[i2];
                                    String[] strArr = bhka.a;
                                    bhjzVarArr[i2] = (bhjz) function.apply(new bhjz());
                                }
                                bhjzVar.aq(bhjzVarArr);
                                return bhjzVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bgzy bgzyVar = (bgzy) bhjxVarA.b().l();
                        if (bgzyVar != null) {
                            messagePartCoreData.aQ(((bahv) bbaeVar.a.b()).d(bgzyVar));
                        }
                    }
                    eieuVarK.close();
                    zBv &= messagePartCoreData.bv();
                    if (messagePartCoreData.aR()) {
                        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                        Context context = this.U;
                        File file = new File(externalStoragePublicDirectory, context.getResources().getString(R.string.app_name));
                        messagePartCoreData.getClass();
                        Uri uriV = messagePartCoreData.v();
                        uriV.getClass();
                        Uri uriE = cqmz.e(context, uriV, file, messagePartCoreData.R(), null, this.ad);
                        messagePartCoreData.aA(uriE);
                        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                        intent.setData(uriE);
                        context.sendBroadcast(intent);
                    }
                    if (fdbq.f(messagePartCoreData.R(), "video/mpeg") || fdbq.f(messagePartCoreData.R(), "video/mpeg4")) {
                        messagePartCoreData.aq("video/mp4");
                    }
                } catch (Throwable th) {
                    try {
                        eieuVarK.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            fczl.a(eieuVarA, null);
            MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
            athh athhVarZ = messagePartCoreDataH != null ? messagePartCoreDataH.z() : null;
            if (((aptx) this.aC.b()).a() && messageCoreData.cX() && athhVarZ != null) {
                eksl ekslVar = (eksl) b.h();
                ekslVar.X(coie.j, athhVarZ);
                ekslVar.q("InsertNewMessageProcessor: Inserting RCS message with pending file processing.");
                this.ai.b(messageCoreData, i, null, j2);
                this.v.c("InsertNewMessageProcessor#insertSendingRcsMessage", new ejxr() { // from class: axqr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        axrj axrjVar = this.a;
                        MessageCoreData messageCoreData2 = messageCoreData;
                        int iE = bajfVar.E();
                        int i2 = i;
                        long j3 = j2;
                        axrjVar.e(messageCoreData2, iE, i2, j3);
                        if (!messageCoreData2.cF()) {
                            if (((aqti) axrjVar.N.b()).a()) {
                                ((baqi) axrjVar.h.b()).h(messageCoreData2.A(), messageCoreData2.C(), Long.valueOf(j3), bvdk.UNARCHIVED, null, false, -1L, null, messageCoreData2.v());
                            } else {
                                ((baqi) axrjVar.h.b()).e(messageCoreData2.A(), messageCoreData2.C(), Long.valueOf(j3), bvdk.UNARCHIVED, false);
                            }
                        }
                        return fctx.a;
                    }
                });
                m(messageCoreData, zBv, j);
                return;
            }
            final List listB = this.ai.b(messageCoreData, i, null, j2);
            final int iE = bajfVar.E();
            Object objC = this.v.c("InsertNewMessageProcessor#insertSendingMmsOrRcsMessage", new ejxr() { // from class: axqo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    axrj axrjVar = this.a;
                    MessageCoreData messageCoreData2 = messageCoreData;
                    int i2 = iE;
                    int i3 = i;
                    long j3 = j2;
                    axrjVar.e(messageCoreData2, i2, i3, j3);
                    ArrayList arrayList = new ArrayList();
                    ayqs.a(listB, arrayList);
                    if (!messageCoreData2.cF()) {
                        ConversationIdType conversationIdType = conversationIdTypeA;
                        if (((aqti) axrjVar.N.b()).a()) {
                            ((baqi) axrjVar.h.b()).h(conversationIdType, messageCoreData2.C(), Long.valueOf(j3), bvdk.UNARCHIVED, null, false, -1L, null, messageCoreData2.v());
                            return arrayList;
                        }
                        ((baqi) axrjVar.h.b()).e(conversationIdType, messageCoreData2.C(), Long.valueOf(j3), bvdk.UNARCHIVED, false);
                    }
                    return arrayList;
                }
            });
            objC.getClass();
            this.Q = messageCoreData.C();
            m(messageCoreData, zBv, j);
            for (final MessagePartCoreData messagePartCoreData2 : (List) objC) {
                final bvuf bvufVar = this.aA;
                eieu eieuVarK2 = eiiy.k("MessagePartProcessor#process");
                try {
                    if (messagePartCoreData2.t() != null) {
                        if (messagePartCoreData2.R() != null) {
                            String strR = messagePartCoreData2.R();
                            strR.getClass();
                            contentTypeF = auby.f(strR);
                        } else {
                            contentTypeF = null;
                        }
                        ekrw ekrwVarH = bvuf.a.h();
                        ekrwVarH.X(eksq.a, "BugleEarlyProcessing");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/earlyprocessing/MessagePartProcessor", "processInTrace", 58, "MessagePartProcessor.java")).D("Original content type: %s. Resolved content type: %s", messagePartCoreData2.R(), contentTypeF);
                        bxno bxnoVar = (bxno) bvufVar.b.b();
                        Uri uriT = messagePartCoreData2.t();
                        uriT.getClass();
                        auvh.e(bxnoVar.a(uriT, messagePartCoreData2.p(), contentTypeF).i(new eooz() { // from class: bvue
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                bvdt bvdtVar;
                                bxnx bxnxVar = (bxnx) obj;
                                try {
                                    int iB = bxnw.b(bxnxVar.c);
                                    if (iB == 0) {
                                        iB = 1;
                                    }
                                    int i2 = iB - 2;
                                    if (i2 == 1) {
                                        bvdtVar = bvdt.SUCCEEDED;
                                    } else if (i2 == 2) {
                                        bvdtVar = bvdt.FAILED;
                                    } else if (i2 == 3) {
                                        bvdtVar = bvdt.TOO_LARGE;
                                    } else {
                                        if (i2 != 4) {
                                            throw new IllegalArgumentException("Unspecified ResizingStatus");
                                        }
                                        bvdtVar = bvdt.PENDING;
                                    }
                                } catch (IllegalArgumentException e) {
                                    ekrw ekrwVarJ = bvuf.a.j();
                                    ekrwVarJ.X(eksq.a, "BugleEarlyProcessing");
                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/datamodel/earlyprocessing/MessagePartProcessor", "processInTrace", 'N', "MessagePartProcessor.java")).q("Cannot convert to MessageProcessingStatus");
                                    bvdtVar = bvdt.FAILED;
                                }
                                final bvdt bvdtVar2 = bvdtVar;
                                aubx aubxVar = bxnxVar.e;
                                if (aubxVar == null) {
                                    aubxVar = aubx.a;
                                }
                                final ContentType contentTypeE = auby.e(aubxVar);
                                ekrw ekrwVarH2 = bvuf.a.h();
                                ekrz ekrzVar = eksq.a;
                                ekrwVarH2.X(ekrzVar, "BugleEarlyProcessing");
                                ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/earlyprocessing/MessagePartProcessor", "processInTrace", 85, "MessagePartProcessor.java");
                                aubx aubxVar2 = bxnxVar.e;
                                if (aubxVar2 == null) {
                                    aubxVar2 = aubx.a;
                                }
                                final Action action2 = action;
                                final MessagePartCoreData messagePartCoreData3 = messagePartCoreData2;
                                bvuf bvufVar2 = bvufVar;
                                ekrdVar.D("Original content type: %s. Resolved content type: %s", aubxVar2, contentTypeE);
                                final bxog bxogVar = (bxog) bvufVar2.d.b();
                                final String str = bxnxVar.d;
                                ekrw ekrwVarH3 = bxog.a.h();
                                ekrwVarH3.X(ekrzVar, "BugleResizing");
                                ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/datamodel/resizing/v2/UpdateMessagePartAfterResizingHelper", "update", 91, "UpdateMessagePartAfterResizingHelper.java")).q("UpdateMessagePartAfterResizingHelper executeInScope");
                                ((dqsn) bxogVar.e.b()).b(new ejxr() { // from class: bxof
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        bxogVar.a(messagePartCoreData3, str, contentTypeE, bvdtVar2, action2);
                                        return null;
                                    }
                                });
                                return eorv.a;
                            }
                        }, bvufVar.c));
                    }
                    eieuVarK2.close();
                } finally {
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                fczl.a(eieuVarA, th3);
                throw th4;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(final bajf bajfVar, final int i, final MessageCoreData messageCoreData, long j, List list, final bvdk bvdkVar) throws IOException {
        eieu eieuVar;
        Throwable th;
        eieu eieuVar2;
        final axrj axrjVar;
        final int i2;
        MessageCoreData messageCoreData2;
        String str;
        long j2;
        final ConversationIdType conversationIdType;
        boolean z;
        Throwable th2;
        cnqj cnqjVarA;
        ConversationIdType conversationIdType2;
        long j3;
        final axrj axrjVar2;
        final boolean z2;
        ConversationIdType conversationIdTypeD;
        eksp ekspVar;
        ekrz ekrzVar;
        cnqj cnqjVarA2;
        cnqj cnqjVar;
        String strT;
        eieu eieuVarA = eiiy.a("InsertNewMessageProcessor::insertSendingSms");
        try {
            long epochMilli = this.p.f().toEpochMilli();
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            conversationIdTypeA.getClass();
            try {
                if (list.size() > 1) {
                    final long j4 = 1 + epochMilli;
                    try {
                        ekspVar = b;
                        ekrw ekrwVarO = ekspVar.o();
                        ekrzVar = cqnc.a;
                        ekrwVarO.X(ekrzVar, messageCoreData.C().b());
                        ekrwVarO.s("InsertNewMessageProcessor: Inserting broadcast SMS {x-message-id:%d}.", messageCoreData.t());
                        ((cmqf) this.aj.b()).i(j4);
                        if (((Boolean) avos.a.e()).booleanValue()) {
                            cnqjVarA2 = ((avmr) this.an.b()).a(conversationIdTypeA);
                            cnqjVarA2.getClass();
                        } else {
                            cnqjVarA2 = ((bxjh) this.Z.b()).a(conversationIdTypeA);
                            cnqjVarA2.getClass();
                        }
                        cnqjVar = cnqjVarA2;
                        strT = bbbd.t(list);
                        strT.getClass();
                        try {
                            eieuVar = eieuVarA;
                            try {
                                j2 = epochMilli;
                                str = "Bugle.UI.ConversationActivity.Send.Duration.Sms";
                                eieuVar2 = eieuVar;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    fczl.a(eieuVar, th);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            eieuVar2 = eieuVarA;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        eieuVar2 = eieuVarA;
                    }
                    try {
                        final Uri uriAk = this.ae.ak(this.U, Telephony.Sms.CONTENT_URI, i, strT, messageCoreData.at(), j4, 0, 2, cnqjVar, messageCoreData.ae());
                        i2 = i;
                        if (uriAk == null || TextUtils.isEmpty(uriAk.toString())) {
                            messageCoreData2 = messageCoreData;
                            conversationIdType = conversationIdTypeA;
                            axrjVar = this;
                            eksl ekslVar = (eksl) ekspVar.i();
                            ekslVar.X(ekrzVar, messageCoreData2.C().b());
                            ekslVar.q("InsertNewMessageProcessor: No uri for broadcast SMS. Message inserted into telephony DB.");
                        } else {
                            conversationIdType = conversationIdTypeA;
                            try {
                                axrjVar = this;
                                this.v.d("InsertNewMessageProcessor#insertFakeBroadcastSmsMessage", new Runnable() { // from class: axqq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MessageCoreData messageCoreData3 = messageCoreData;
                                        ConversationIdType conversationIdType3 = conversationIdType;
                                        Uri uri = uriAk;
                                        long j5 = j4;
                                        messageCoreData3.ce(conversationIdType3, uri, j5);
                                        messageCoreData3.bl(j5);
                                        axrj axrjVar3 = this;
                                        ((bauh) axrjVar3.w.b()).a(messageCoreData3);
                                        ((baqi) axrjVar3.h.b()).e(conversationIdType3, messageCoreData3.C(), Long.valueOf(j5), bvdk.UNARCHIVED, false);
                                    }
                                });
                                ekrw ekrwVarN = ekspVar.n();
                                ekrwVarN.X(ekrzVar, messageCoreData.C().b());
                                ekrwVarN.C("InsertNewMessageProcessor: Inserted broadcast SMS. (uri=%s) {x-message-id:%d}", messageCoreData.u(), messageCoreData.t());
                                if (j != 0) {
                                    axrjVar.q.d(str, messageCoreData.C().b(), j);
                                }
                                messageCoreData2 = messageCoreData;
                                ((ajhd) axrjVar.r.b()).U(messageCoreData2);
                            } catch (Throwable th7) {
                                th = th7;
                                axrjVar = this;
                                th = th;
                                eieuVar = eieuVar2;
                                throw th;
                            }
                        }
                        z = true;
                    } catch (Throwable th8) {
                        th2 = th8;
                        th = th2;
                        eieuVar = eieuVar2;
                        throw th;
                    }
                } else {
                    i2 = i;
                    messageCoreData2 = messageCoreData;
                    axrjVar = this;
                    eieuVar2 = eieuVarA;
                    str = "Bugle.UI.ConversationActivity.Send.Duration.Sms";
                    j2 = epochMilli;
                    conversationIdType = conversationIdTypeA;
                    z = false;
                }
                try {
                    ConversationIdType conversationIdType3 = list.size() > 1 ? barn.a : conversationIdType;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) it.next();
                            final long j5 = j2;
                            ((cmqf) axrjVar.aj.b()).i(j5);
                            if (conversationIdType3.b()) {
                                if (((Boolean) avos.a.e()).booleanValue()) {
                                    final alqm alqmVarU = axrjVar.al.u(bindData.T(), i2);
                                    final fdae fdaeVar = new fdae() { // from class: axqt
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            cnqt cnqtVar = (cnqt) this.a.B.b();
                                            alqm alqmVar = alqmVarU;
                                            ejyb.e(alqmVar);
                                            return cnqtVar.f(alqmVar, i2);
                                        }
                                    };
                                    conversationIdTypeD = ((avpc) axrjVar.am.b()).a(alqmVarU, new fcsu() { // from class: axqu
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fcsu
                                        public final Object b() {
                                            eksp ekspVar2 = axrj.a;
                                            return fdaeVar.invoke();
                                        }
                                    }).C();
                                    conversationIdTypeD.getClass();
                                    cnqjVarA = ((avmr) axrjVar.an.b()).a(conversationIdTypeD);
                                    cnqjVarA.getClass();
                                } else {
                                    long jC = ((cmot) axrjVar.ac.b()).c(bindData);
                                    cnqjVarA = cnqj.b(jC);
                                    conversationIdTypeD = ((baqy) axrjVar.Y.b()).d(jC, bvdkVar, bindData);
                                }
                                conversationIdType2 = conversationIdTypeD;
                            } else {
                                cnqjVarA = ((Boolean) avos.a.e()).booleanValue() ? ((avmr) axrjVar.an.b()).a(conversationIdType3) : ((bxjh) axrjVar.Z.b()).a(conversationIdType3);
                                cnqjVarA.getClass();
                                conversationIdType2 = conversationIdType3;
                            }
                            cnqj cnqjVar2 = cnqjVarA;
                            final String strAt = messageCoreData2.at();
                            messageCoreData2.aI();
                            Optional optionalAe = messageCoreData2.ae();
                            optionalAe.getClass();
                            final ConversationIdType conversationIdType4 = conversationIdType3;
                            boolean z3 = z;
                            final Uri uriAk2 = axrjVar.ae.ak(axrjVar.U, Telephony.Sms.CONTENT_URI, i, bindData.V(), strAt, j5, -1, 2, cnqjVar2, optionalAe);
                            if (uriAk2 == null || TextUtils.isEmpty(uriAk2.toString())) {
                                j3 = j;
                                axrjVar2 = axrjVar;
                                z2 = z3;
                                ((eksl) b.i()).q("InsertNewMessageProcessor: No uri for SMS inserted into telephony DB.");
                                i2 = i;
                                axrjVar = axrjVar2;
                                j2 = j5;
                                conversationIdType3 = conversationIdType4;
                                messageCoreData2 = messageCoreData;
                                z = z2;
                            } else {
                                dqsn dqsnVar = axrjVar.v;
                                axrjVar2 = axrjVar;
                                final ConversationIdType conversationIdType5 = conversationIdType2;
                                z2 = z3;
                                try {
                                    ejxr ejxrVar = new ejxr() { // from class: axqv
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejxr
                                        public final Object get() {
                                            MessageCoreData messageCoreData3 = messageCoreData;
                                            ConversationIdType conversationIdType6 = conversationIdType5;
                                            SelfIdentityId selfIdentityIdV = messageCoreData3.v();
                                            axrj axrjVar3 = this.a;
                                            MessageCoreData messageCoreDataF = axrjVar3.u.f(conversationIdType6, selfIdentityIdV, strAt);
                                            Uri uri = uriAk2;
                                            long j6 = j5;
                                            messageCoreDataF.ce(conversationIdType6, uri, j6);
                                            int iE = bajfVar.E();
                                            ((MessageData) messageCoreDataF).k = messageCoreData3.z();
                                            messageCoreDataF.bZ(messageCoreData3.aF());
                                            messageCoreDataF.bt(messageCoreData3.aI());
                                            messageCoreDataF.bx(messageCoreData3.cF());
                                            messageCoreDataF.bW(messageCoreData3.t());
                                            fhaz fhazVarAJ = messageCoreData3.aJ();
                                            if (fhazVarAJ != null) {
                                                messageCoreDataF.bV(fhazVarAJ);
                                            }
                                            ConversationIdType conversationIdType7 = conversationIdType4;
                                            axrjVar3.e(messageCoreDataF, iE, i, j6);
                                            if (!conversationIdType7.b()) {
                                                bvdk bvdkVar2 = bvdkVar;
                                                boolean z4 = z2;
                                                baqi baqiVar = (baqi) axrjVar3.h.b();
                                                MessageIdType messageIdTypeC = messageCoreDataF.C();
                                                if (true == z4) {
                                                    j6 = 0;
                                                }
                                                baqiVar.h(conversationIdType6, messageIdTypeC, Long.valueOf(j6), bvdkVar2, null, false, -1L, null, messageCoreDataF.v());
                                            }
                                            return messageCoreDataF;
                                        }
                                    };
                                    conversationIdType4 = conversationIdType4;
                                    Object objC = dqsnVar.c("InsertNewMessageProcessor#insertSendingSmsMessage", ejxrVar);
                                    objC.getClass();
                                    MessageCoreData messageCoreData3 = (MessageCoreData) objC;
                                    axrjVar2.h(messageCoreData3);
                                    axrjVar2.Q = messageCoreData3.C();
                                    eksp ekspVar2 = b;
                                    ekrw ekrwVarN2 = ekspVar2.n();
                                    ekrz ekrzVar2 = cqnc.a;
                                    ekrwVarN2.X(ekrzVar2, axrjVar2.Q.b());
                                    ekrwVarN2.q("InsertNewMessageProcessor: inserted.");
                                    eksl ekslVar2 = (eksl) ekspVar2.h();
                                    ekslVar2.X(ekrzVar2, messageCoreData3.C().b());
                                    ekslVar2.X(cqnc.r, messageCoreData3.A().toString());
                                    ekslVar2.I("InsertNewMessageProcessor: Inserted SMS. (uri=%s, receivedTimestamp=%d {x-message-id:%d})", messageCoreData3.u(), Long.valueOf(messageCoreData3.o()), Long.valueOf(messageCoreData3.t()));
                                    if (j != 0) {
                                        j3 = j;
                                        axrjVar2.q.d(str, messageCoreData3.C().b(), j3);
                                        i2 = i;
                                        axrjVar = axrjVar2;
                                        j2 = j5;
                                        conversationIdType3 = conversationIdType4;
                                        messageCoreData2 = messageCoreData;
                                        z = z2;
                                    } else {
                                        i2 = i;
                                        messageCoreData2 = messageCoreData;
                                        axrjVar = axrjVar2;
                                        j2 = j5;
                                        z = z2;
                                        conversationIdType3 = conversationIdType4;
                                    }
                                } catch (Throwable th9) {
                                    th2 = th9;
                                    th = th2;
                                    eieuVar = eieuVar2;
                                    throw th;
                                }
                            }
                        } catch (Throwable th10) {
                            th2 = th10;
                        }
                    }
                    fczl.a(eieuVar2, null);
                } catch (Throwable th11) {
                    th = th11;
                    eieuVar = eieuVar2;
                    th = th;
                    throw th;
                }
            } catch (Throwable th12) {
                th = th12;
            }
        } catch (Throwable th13) {
            th = th13;
            eieuVar = eieuVarA;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(MessageCoreData messageCoreData) {
        if (messageCoreData.C().a == -1) {
            ((eksl) b.h()).q("Not notifying UI about new message because message id is -1");
            return;
        }
        if (((Boolean) ames.c.e()).booleanValue()) {
            Iterator it = ((Set) this.au.b()).iterator();
            while (it.hasNext()) {
                ((axjy) it.next()).d(messageCoreData.C().toString(), messageCoreData.A().toString(), messageCoreData.o());
            }
        }
        this.t.j(messageCoreData.A(), messageCoreData.C());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i(Action action, MessageCoreData messageCoreData) {
        if (((aqyy) this.aF.b()).a() && n(messageCoreData)) {
            MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
            if (messagePartCoreDataH == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (messagePartCoreDataH.z() != null) {
                eksl ekslVar = (eksl) b.h();
                ekslVar.X(cqnc.b, messageCoreData.C());
                ekrz ekrzVar = coie.j;
                MessagePartCoreData messagePartCoreDataH2 = messageCoreData.H();
                if (messagePartCoreDataH2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ekslVar.X(ekrzVar, messagePartCoreDataH2.z());
                ekslVar.q("InsertNewMessageProcessor: Send message directly & bypass pending message queue for file transfer message with processing id.");
                auvh.h(((atgy) this.aE.b()).c(messageCoreData));
                return true;
            }
        }
        Action actionE = ((ayrm) this.ar.b()).e(messageCoreData, 2);
        if (actionE == null) {
            return false;
        }
        actionE.B(action);
        if (((aqbh) this.G.b()).a() && messageCoreData.da()) {
            ((eksl) b.h()).q("InsertNewMessageProcessor: Send message directly & bypass pending message queue for Satellite message.");
            return true;
        }
        ((eksl) b.h()).q("InsertNewMessageProcessor: Send message directly & bypass pending message queue because it's empty.");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(MessageCoreData messageCoreData) {
        if (!this.aG.a()) {
            return false;
        }
        MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
        return (messagePartCoreDataH != null ? messagePartCoreDataH.z() : null) != null && n(messageCoreData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final boolean k(final MessageCoreData messageCoreData) throws IOException {
        messageCoreData.getClass();
        if (!messageCoreData.cX() || !messageCoreData.cS() || messageCoreData.db()) {
            return false;
        }
        if ((messageCoreData.cl() && !j(messageCoreData)) || messageCoreData.cF() || messageCoreData.V() != null || messageCoreData.W() != null) {
            return false;
        }
        eieu eieuVarA = eiiy.a("InsertNewMessageProcessor::opportunisticUiUpdateInside");
        try {
            if (messageCoreData.F().i()) {
                messageCoreData.cd(((auau) this.ax.b()).a());
            }
            if (((eoth) ((aovw) this.ay).a.b()).a("bugle.show_rcs_text_in_ui_before_persistence_async")) {
                eijx.f(new Runnable() { // from class: axqn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        this.a.c(messageCoreData);
                    }
                }, this.az).getClass();
            } else {
                c(messageCoreData);
            }
            fczl.a(eieuVarA, null);
            return true;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eieuVarA, th);
                throw th2;
            }
        }
    }
}
