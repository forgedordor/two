package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Map;
import j$.util.Optional;
import j$.util.OptionalInt;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayih {
    public static final /* synthetic */ int g = 0;
    private final bbfn A;
    private final Optional B;
    private final cqjy C;
    private final Optional D;
    private final fcsu E;
    private final bxlc F;
    private final Optional G;
    private final aylw H;
    private final aylz I;
    private final fcsu J;
    private final eosc K;
    private final fcsu L;
    private final fcsu M;
    private final ajjt N;
    private final fcsu O;
    private final fcsu P;
    private final fcsu Q;
    private final awlc R;
    private final fcsu S;
    private final ckfo T;
    private final fcsu U;
    private final fcsu V;
    private final barb W;
    private final aqbh X;
    private final fcsu Y;
    private final apsl Z;
    private final fcsu aa;
    private final fcsu ab;
    private final fcsu ac;
    private final arwc ad;
    public final fcsu d;
    public final eosc e;
    public final cmxr f;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final ajhd l;
    private final crmx m;
    private final cmvy n;
    private final Optional o;
    private final ains p;
    private final chwq q;
    private final cteb r;
    private final cogw s;
    private final cmum t;
    private final cgbn u;
    private final cmop v;
    private final aiwu w;
    private final cggg x;
    private final aypx y;
    private final ayrm z;
    private static final ekrg h = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor");
    static final ejxr a = cdag.v("enable_telephony_parts_copy_fixes");
    static final ejxr b = cdag.v("enable_telephony_parts_copy_fixes_only_for_google_photos");
    static final cczv c = cdag.e(cdag.b, "negative_delivery_receipt_retry_limit", 3);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayih(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, ajhd ajhdVar, crmx crmxVar, cmvy cmvyVar, Optional optional, ains ainsVar, chwq chwqVar, cteb ctebVar, cogw cogwVar, cmum cmumVar, cgbn cgbnVar, cmop cmopVar, aiwu aiwuVar, cggg cgggVar, aypx aypxVar, bbfn bbfnVar, ayrm ayrmVar, Optional optional2, Optional optional3, cqjy cqjyVar, fcsu fcsuVar4, bxlc bxlcVar, Optional optional4, aylw aylwVar, aylz aylzVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, eosc eoscVar, ajjt ajjtVar, cmxr cmxrVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, eosc eoscVar2, awlc awlcVar, fcsu fcsuVar12, ckfo ckfoVar, fcsu fcsuVar13, fcsu fcsuVar14, barb barbVar, aqbh aqbhVar, fcsu fcsuVar15, apsl apslVar, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, arwc arwcVar) {
        this.i = fcsuVar;
        this.j = fcsuVar2;
        this.k = fcsuVar3;
        this.l = ajhdVar;
        this.m = crmxVar;
        this.n = cmvyVar;
        this.o = optional;
        this.p = ainsVar;
        this.q = chwqVar;
        this.r = ctebVar;
        this.s = cogwVar;
        this.t = cmumVar;
        this.u = cgbnVar;
        this.v = cmopVar;
        this.w = aiwuVar;
        this.x = cgggVar;
        this.A = bbfnVar;
        this.y = aypxVar;
        this.z = ayrmVar;
        this.B = optional2;
        this.C = cqjyVar;
        this.D = optional3;
        this.E = fcsuVar4;
        this.F = bxlcVar;
        this.G = optional4;
        this.H = aylwVar;
        this.I = aylzVar;
        this.J = fcsuVar5;
        this.d = fcsuVar8;
        this.e = eoscVar;
        this.L = fcsuVar6;
        this.M = fcsuVar7;
        this.K = eoscVar2;
        this.N = ajjtVar;
        this.f = cmxrVar;
        this.O = fcsuVar9;
        this.P = fcsuVar10;
        this.Q = fcsuVar11;
        this.R = awlcVar;
        this.S = fcsuVar12;
        this.T = ckfoVar;
        this.U = fcsuVar13;
        this.V = fcsuVar14;
        this.W = barbVar;
        this.X = aqbhVar;
        this.Y = fcsuVar15;
        this.Z = apslVar;
        this.aa = fcsuVar16;
        this.ab = fcsuVar17;
        this.ac = fcsuVar18;
        this.ad = arwcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(MessageCoreData messageCoreData, int i) {
        int i2;
        int i3;
        if (messageCoreData.dg()) {
            i2 = 31;
            i3 = 11;
        } else if (messageCoreData.cO()) {
            i2 = 32;
            i3 = 12;
        } else if (messageCoreData.cw()) {
            i2 = 37;
            i3 = 17;
        } else if (messageCoreData.cY()) {
            i2 = 35;
            i3 = 15;
        } else {
            if (!messageCoreData.cX()) {
                return 0;
            }
            i2 = 34;
            i3 = 14;
        }
        return i == 0 ? i3 : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0210, code lost:
    
        j$.util.Collection.EL.stream(r12.M()).filter(new defpackage.ayhs()).findFirst().ifPresent(new defpackage.ayhx(r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final MessageCoreData f(MessageCoreData messageCoreData, Uri uri) {
        MessagePartCoreData messagePartCoreData;
        cmny cmnyVarT;
        eieu eieuVarK = eiiy.k("SentMessageProcessor::updateMmsMessageDataFromTelephony");
        try {
            cmop cmopVar = this.v;
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            String strAB = messageCoreData.aB();
            SelfIdentityId selfIdentityIdV = messageCoreData.v();
            final MessageCoreData messageCoreDataA = null;
            if (strAB != null && (cmnyVarT = ((cmqj) cmopVar.c.b()).t(uri)) != null) {
                messageCoreDataA = cmopVar.a(cmnyVarT, conversationIdTypeA, strAB, selfIdentityIdV, 6, bvdz.VERIFICATION_NA, 0L);
            }
            if (messageCoreDataA != null) {
                messageCoreDataA.cc(messageCoreData.C());
                messageCoreDataA.bQ(messageCoreData.r());
                messageCoreDataA.bL(messageCoreData.o());
                messageCoreDataA.cd(messageCoreData.F());
                messageCoreDataA.cf();
                List listM = messageCoreData.M();
                int size = listM.size();
                ArrayList<MessagePartCoreData> arrayList = ((MessageData) messageCoreDataA).i;
                if (size == arrayList.size()) {
                    Iterator it = listM.iterator();
                    for (MessagePartCoreData messagePartCoreData2 : arrayList) {
                        MessagePartCoreData messagePartCoreData3 = (MessagePartCoreData) it.next();
                        String strN = messagePartCoreData3.N();
                        if (strN != null) {
                            messagePartCoreData2.al(strN);
                        }
                        messagePartCoreData2.am(messagePartCoreData3.d());
                        messagePartCoreData2.ay(messagePartCoreData3.bF());
                        String strQ = messagePartCoreData3.Q();
                        if (strQ != null) {
                            messagePartCoreData2.an(strQ);
                        }
                        messagePartCoreData2.ao(messagePartCoreData3.e());
                        messagePartCoreData2.ap(messagePartCoreData3.bE());
                    }
                }
                messageCoreDataA.bZ(messageCoreData.aF());
                messageCoreDataA.bt(messageCoreData.aI());
                ((MessageData) messageCoreDataA).q = messageCoreData.R();
                messageCoreDataA.bx(messageCoreData.cF());
                ((MessageData) messageCoreDataA).j.g(messageCoreData.cv());
                messageCoreData.ah().ifPresent(new Consumer() { // from class: ayia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        messageCoreDataA.bP((alqm) obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                HashMap map = new HashMap();
                for (MessagePartCoreData messagePartCoreData4 : messageCoreData.M()) {
                    Uri uriT = messagePartCoreData4.t();
                    if (uriT != null) {
                        map.put(uriT, messagePartCoreData4);
                    }
                }
                for (MessagePartCoreData messagePartCoreData5 : arrayList) {
                    if (messagePartCoreData5.t() != null && (messagePartCoreData = (MessagePartCoreData) map.get(messagePartCoreData5.t())) != null) {
                        messagePartCoreData5.aA(messagePartCoreData.v());
                        messagePartCoreData5.au(messagePartCoreData.T());
                        messagePartCoreData5.at(messagePartCoreData.k());
                        if (((Boolean) this.S.b()).booleanValue()) {
                            messagePartCoreData5.aJ(messagePartCoreData.J());
                        }
                        if (le.i(messagePartCoreData.R())) {
                            messagePartCoreData5.aw(messagePartCoreData.U());
                            messagePartCoreData5.aH(messagePartCoreData.p());
                        }
                        if (((Boolean) ((cczi) a.get()).e()).booleanValue()) {
                            messagePartCoreData5.az(messagePartCoreData.G());
                            map.remove(messagePartCoreData5.t());
                        }
                        if (le.m(messagePartCoreData.R())) {
                            messagePartCoreData5.ax(messagePartCoreData.F());
                        }
                    }
                }
                if (((Boolean) ((cczi) a.get()).e()).booleanValue()) {
                    for (MessagePartCoreData messagePartCoreData6 : map.values()) {
                        if (messagePartCoreData6.G() == bvdr.GOOGLE_PHOTOS_LINK || !((Boolean) ((cczi) b.get()).e()).booleanValue()) {
                            MessagePartCoreData messagePartCoreDataD = messagePartCoreData6.D();
                            messagePartCoreDataD.ac();
                            messagePartCoreDataD.aO(bary.a);
                            messageCoreDataA.aM(messagePartCoreDataD);
                        }
                    }
                }
                if (this.ad.a()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        final MessagePartCoreData messagePartCoreData7 = (MessagePartCoreData) it2.next();
                        if (messagePartCoreData7.bv()) {
                            break;
                        }
                    }
                }
            }
            eieuVarK.close();
            return messageCoreDataA;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String g(MessageCoreData messageCoreData) {
        String strB = ejwk.b(messageCoreData.aw());
        fcsu fcsuVar = this.W.b;
        ConversationIdType conversationIdTypeA = messageCoreData.A();
        Optional optionalAe = messageCoreData.ae();
        bojh bojhVarR = ((bakt) fcsuVar.b()).r(conversationIdTypeA);
        String strB2 = (bojhVarR == null || bojhVarR.H() != bvdp.NAME_IS_MANUAL) ? "" : ejwk.b(bojhVarR.Y());
        if (strB.isEmpty() && strB2.isEmpty() && optionalAe.isEmpty()) {
            ekrw ekrwVarJ = barb.a.j();
            ekrwVarJ.X(eksq.a, "BugleTelephony");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/SerializedMmsTransactionIdFactory", "createTransactionIdFromConversation", 71, "SerializedMmsTransactionIdFactory.java")).q("No transaction id or group name or message persistence id deteced.");
            return null;
        }
        ejxr ejxrVar = chxx.a;
        boolean zA = chum.a(strB);
        if (zA && optionalAe.isEmpty() && strB2.isEmpty()) {
            return strB;
        }
        chuu chuuVar = (chuu) chuv.a.createBuilder();
        if (!strB2.isEmpty()) {
            chuuVar.copyOnWrite();
            ((chuv) chuuVar.instance).d = strB2;
        }
        if (!strB.isEmpty()) {
            if (zA) {
                chxw chxwVarC = chxx.c(strB);
                if (chxwVarC != null) {
                    Optional optional = ((chul) chxwVarC).e;
                    boolean z = false;
                    if (optional.isPresent() && !((chuv) optional.get()).c.H()) {
                        z = true;
                    }
                    Boolean.valueOf(z).getClass();
                    if (z) {
                        evqs evqsVar = ((chuv) optional.get()).c;
                        chuuVar.copyOnWrite();
                        chuv chuvVar = (chuv) chuuVar.instance;
                        evqsVar.getClass();
                        chuvVar.c = evqsVar;
                    }
                }
            } else {
                evqs evqsVarA = evqs.A(strB);
                chuuVar.copyOnWrite();
                ((chuv) chuuVar.instance).c = evqsVarA;
            }
        }
        return chxx.f((chuv) chuuVar.build(), optionalAe);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(elof elofVar) {
        if (((Boolean) ((cczi) ajkb.c.get()).e()).booleanValue()) {
            ajjx ajjxVar = (ajjx) this.P.b();
            int iB = eloa.b(((elpg) elofVar.instance).i);
            if (iB != 0 && iB == 2) {
                ajjxVar.b();
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(boolean z, final MessageCoreData messageCoreData) {
        String str;
        if (messageCoreData == null) {
            return;
        }
        if (messageCoreData.cO()) {
            str = true != z ? "Bugle.DataModel.Action.ProcessSentMessage.Success.Mms" : "Bugle.DataModel.Action.ProcessSentMessage.Failed.Mms";
        } else if (messageCoreData.dg()) {
            str = true != z ? "Bugle.DataModel.Action.ProcessSentMessage.Success.Sms" : "Bugle.DataModel.Action.ProcessSentMessage.Failed.Sms";
        } else if (messageCoreData.cY()) {
            str = true != z ? "Bugle.DataModel.Action.ProcessSentMessage.Success.Rcs_Ft" : "Bugle.DataModel.Action.ProcessSentMessage.Failed.Rcs_Ft";
        } else if (messageCoreData.cX()) {
            str = true != z ? "Bugle.DataModel.Action.ProcessSentMessage.Success.Rcs" : "Bugle.DataModel.Action.ProcessSentMessage.Failed.Rcs";
        } else if (messageCoreData.cw()) {
            str = true != z ? "Bugle.DataModel.Action.ProcessSentMessage.Success.CloudSync" : "Bugle.DataModel.Action.ProcessSentMessage.Failed.CloudSync";
        } else {
            ekrw ekrwVarJ = h.j();
            ekrwVarJ.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.b, messageCoreData.C());
            ekrdVar.X(cqnc.f, messageCoreData.F());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "logMessageSent", 1261, "SentMessageProcessor.java")).q("Could not log message sent success/fail event");
            str = null;
        }
        if (str != null) {
            this.p.c(str);
        }
        eieu eieuVarK = eiiy.k("MessageDatabaseOperations#haveSentMessageEarlierThanMessage");
        try {
            cqaz.h();
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("haveSentMessageEarlierThanMessage");
            brdrVarD.h(new Function() { // from class: bavo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar = (brec) obj;
                    cqce cqceVar = baxe.a;
                    brecVar.ai(1, 2);
                    MessageCoreData messageCoreData2 = messageCoreData;
                    brecVar.m(messageCoreData2.A());
                    brecVar.ap(new dqty("messages.sent_timestamp", 8, Long.valueOf(messageCoreData2.r())));
                    brecVar.r(messageCoreData2.C().a);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brap brapVar = (brap) brdrVarD.b().p();
            try {
                int count = brapVar.getCount();
                brapVar.close();
                eieuVarK.close();
                if (count > 0) {
                    this.p.c("Bugle.DataModel.Action.ProcessSentMessage.OutOfOrder");
                }
                if (!z && messageCoreData.dg() && messageCoreData.cl()) {
                    if (messageCoreData.cE()) {
                        ains ainsVar = this.p;
                        ainsVar.c("Bugle.DataModel.Action.ProcessSentMessage.Success.Sms.Location");
                        if (basd.l(messageCoreData.F())) {
                            ainsVar.c("Bugle.DataModel.Action.ProcessSentMessage.Success.Sms.Location.Fallback");
                            return;
                        }
                        return;
                    }
                    ains ainsVar2 = this.p;
                    ainsVar2.c("Bugle.DataModel.Action.ProcessSentMessage.Success.Sms.FtLink");
                    if (basd.l(messageCoreData.F())) {
                        ainsVar2.c("Bugle.DataModel.Action.ProcessSentMessage.Success.Sms.FtLink.Fallback");
                    }
                }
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
    public final int b(MessageCoreData messageCoreData) {
        fcsu fcsuVar = this.M;
        axcy axcyVarE = ((bbdl) fcsuVar.b()).e(messageCoreData.v());
        if (axcyVarE == null) {
            axcyVarE = ((bbdl) fcsuVar.b()).b();
        }
        if (axcyVarE != null) {
            return axcyVarE.e();
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v13, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    final void c(MessageCoreData messageCoreData, int i, OptionalInt optionalInt, int i2, elpf elpfVar) {
        elpq elpqVar;
        aiyc aiycVar = (aiyc) aiyd.a.createBuilder();
        int iK = messageCoreData.k();
        aiycVar.copyOnWrite();
        aiyd aiydVar = (aiyd) aiycVar.instance;
        aiydVar.b |= 4;
        aiydVar.e = iK;
        aiycVar.copyOnWrite();
        aiyd aiydVar2 = (aiyd) aiycVar.instance;
        aiydVar2.b |= 16;
        aiydVar2.g = i;
        int iA = messageCoreData.a();
        aiycVar.copyOnWrite();
        aiyd aiydVar3 = (aiyd) aiycVar.instance;
        aiydVar3.b |= 128;
        aiydVar3.j = iA;
        int iIntValue = ((Integer) c.e()).intValue();
        aiycVar.copyOnWrite();
        aiyd aiydVar4 = (aiyd) aiycVar.instance;
        aiydVar4.b |= 256;
        aiydVar4.k = iIntValue;
        long jT = messageCoreData.t();
        aiycVar.copyOnWrite();
        aiyd aiydVar5 = (aiyd) aiycVar.instance;
        aiydVar5.b |= 2048;
        aiydVar5.n = jT;
        if (!messageCoreData.A().b()) {
            int iC = ((bakt) this.i.b()).c(messageCoreData.A());
            aiycVar.copyOnWrite();
            aiyd aiydVar6 = (aiyd) aiycVar.instance;
            aiydVar6.b |= 4096;
            aiydVar6.o = iC;
        }
        elho elhoVarB = ((aixn) this.L.b()).b(b(messageCoreData));
        final ayig ayigVar = new ayig();
        int i3 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekfwVar.j((Iterable) Collection.EL.stream(new evsz(elhoVarB.j, elho.a)).map(new Function() { // from class: ayid
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (aiyi) ayigVar.fM((elhk) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.a));
        aiyf aiyfVar = (aiyf) aiyg.b.createBuilder();
        boolean z = elhoVarB.h;
        aiyfVar.copyOnWrite();
        aiyg aiygVar = (aiyg) aiyfVar.instance;
        aiygVar.c |= 1;
        aiygVar.d = z;
        boolean z2 = elhoVarB.i;
        aiyfVar.copyOnWrite();
        aiyg aiygVar2 = (aiyg) aiyfVar.instance;
        aiygVar2.c |= 2;
        aiygVar2.e = z2;
        int iA2 = emkc.a(elhoVarB.g);
        if (iA2 == 0) {
            iA2 = 1;
        }
        aiyfVar.copyOnWrite();
        aiyg aiygVar3 = (aiyg) aiyfVar.instance;
        aiygVar3.c |= 4;
        aiygVar3.f = iA2 - 1;
        ekgb ekgbVarG = ekfwVar.g();
        aiyfVar.copyOnWrite();
        aiyg aiygVar4 = (aiyg) aiyfVar.instance;
        evsx evsxVar = aiygVar4.g;
        if (!evsxVar.c()) {
            aiygVar4.g = evsn.mutableCopy(evsxVar);
        }
        ekqh it = ekgbVarG.iterator();
        while (it.hasNext()) {
            aiygVar4.g.h(((aiyi) it.next()).g);
        }
        aiyg aiygVar5 = (aiyg) aiyfVar.build();
        aiycVar.copyOnWrite();
        aiyd aiydVar7 = (aiyd) aiycVar.instance;
        aiygVar5.getClass();
        aiydVar7.l = aiygVar5;
        aiydVar7.b |= 512;
        if (messageCoreData.cX()) {
            aiycVar.copyOnWrite();
            aiyd aiydVar8 = (aiyd) aiycVar.instance;
            aiydVar8.c = 3;
            aiydVar8.b |= 1;
            if (basd.l(messageCoreData.F())) {
                elpqVar = (elpq) elpr.a.createBuilder();
                String strB = messageCoreData.C().b();
                elpqVar.copyOnWrite();
                elpr elprVar = (elpr) elpqVar.instance;
                strB.getClass();
                elprVar.b |= 1;
                elprVar.c = strB;
                String strD = basd.d(messageCoreData.F());
                strD.getClass();
                elpqVar.copyOnWrite();
                elpr elprVar2 = (elpr) elpqVar.instance;
                elprVar2.b |= 2;
                elprVar2.d = strD;
            } else {
                elpqVar = (elpq) elpr.a.createBuilder();
                String strB2 = messageCoreData.C().b();
                elpqVar.copyOnWrite();
                elpr elprVar3 = (elpr) elpqVar.instance;
                strB2.getClass();
                elprVar3.b |= 1;
                elprVar3.c = strB2;
            }
            aiycVar.copyOnWrite();
            aiyd aiydVar9 = (aiyd) aiycVar.instance;
            elpr elprVar4 = (elpr) elpqVar.build();
            elprVar4.getClass();
            aiydVar9.d = elprVar4;
            aiydVar9.b |= 2;
            if (optionalInt.isPresent()) {
                int iA3 = ewdh.a(optionalInt.getAsInt());
                aiycVar.copyOnWrite();
                aiyd aiydVar10 = (aiyd) aiycVar.instance;
                int i4 = iA3 - 1;
                if (iA3 == 0) {
                    throw null;
                }
                aiydVar10.h = i4;
                aiydVar10.b |= 32;
            }
        } else {
            if (messageCoreData.dg()) {
                aiycVar.copyOnWrite();
                aiyd aiydVar11 = (aiyd) aiycVar.instance;
                aiydVar11.c = 1;
                aiydVar11.b |= 1;
                int iJ = messageCoreData.j();
                aiycVar.copyOnWrite();
                aiyd aiydVar12 = (aiyd) aiycVar.instance;
                aiydVar12.b |= 8;
                aiydVar12.f = iJ;
                aiycVar.copyOnWrite();
                aiyd aiydVar13 = (aiyd) aiycVar.instance;
                aiydVar13.m = elpfVar.h;
                aiydVar13.b |= 1024;
            } else if (messageCoreData.cO()) {
                aiycVar.copyOnWrite();
                aiyd aiydVar14 = (aiyd) aiycVar.instance;
                aiydVar14.c = 2;
                aiydVar14.b |= 1;
                aiycVar.copyOnWrite();
                aiyd aiydVar15 = (aiyd) aiycVar.instance;
                aiydVar15.b |= 64;
                aiydVar15.i = i2;
                aiycVar.copyOnWrite();
                aiyd aiydVar16 = (aiyd) aiycVar.instance;
                aiydVar16.m = elpfVar.h;
                aiydVar16.b |= 1024;
            }
            elpq elpqVar2 = (elpq) elpr.a.createBuilder();
            String strB3 = messageCoreData.C().b();
            elpqVar2.copyOnWrite();
            elpr elprVar5 = (elpr) elpqVar2.instance;
            strB3.getClass();
            elprVar5.b |= 1;
            elprVar5.c = strB3;
            aiycVar.copyOnWrite();
            aiyd aiydVar17 = (aiyd) aiycVar.instance;
            elpr elprVar6 = (elpr) elpqVar2.build();
            elprVar6.getClass();
            aiydVar17.d = elprVar6;
            aiydVar17.b |= 2;
        }
        ((aiyt) this.E.b()).f((aiyd) aiycVar.build(), true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(final basd basdVar, final MessageIdType messageIdType, boolean z) {
        boolean zD;
        if (z) {
            ekrw ekrwVarE = h.e();
            ekrwVarE.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "setSentStatusInUiWithoutDb", 1431, "SentMessageProcessor.java")).t("Setting sent status in status tracker for rcsMessageId: %s", basdVar);
            zD = ((byej) this.Q.b()).c(basdVar, 1);
        } else {
            ekrw ekrwVarE2 = h.e();
            ekrwVarE2.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "setSentStatusInUiWithoutDb", 1441, "SentMessageProcessor.java")).t("Setting sent status in status tracker for messageId: %s", messageIdType);
            byej byejVar = (byej) this.Q.b();
            zD = messageIdType.c() ? false : byejVar.d(messageIdType, byejVar.b, 1);
        }
        if (!zD) {
            ekrw ekrwVarE3 = h.e();
            ekrwVarE3.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "setSentStatusInUiWithoutDb", 1457, "SentMessageProcessor.java")).q("Status in status tracker was unchanged.");
            return;
        }
        ekrw ekrwVarE4 = h.e();
        ekrwVarE4.X(eksq.a, "BugleDataModel");
        ((ekrd) ((ekrd) ekrwVarE4).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "setSentStatusInUiWithoutDb", 1450, "SentMessageProcessor.java")).q("Successfully updated status in status tracker to sent; now notifying UI.");
        eieu eieuVarK = eiiy.k("SentMessageProcessor::onMessageStatusChanging");
        try {
            this.R.d(new Consumer() { // from class: ayib
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i = ayih.g;
                    ((byee) obj).c(messageIdType, basdVar);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0353 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0378 A[Catch: all -> 0x0c04, TRY_LEAVE, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05bb A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05fd A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x061b A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x062d A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06d2 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06e0 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06f6 A[Catch: all -> 0x0c04, TRY_LEAVE, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0832 A[PHI: r0
      0x0832: PHI (r0v24 boolean) = (r0v21 boolean), (r0v50 boolean) binds: [B:264:0x0741, B:285:0x0818] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x08b0 A[Catch: all -> 0x0c04, TRY_LEAVE, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0971 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x09b3 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x09c4 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a33 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0a8f A[Catch: all -> 0x0c04, TRY_LEAVE, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5 A[Catch: all -> 0x0c04, TRY_ENTER, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3 A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02de A[Catch: all -> 0x0c04, TryCatch #2 {all -> 0x0c04, blocks: (B:22:0x0068, B:25:0x007b, B:27:0x0081, B:31:0x008c, B:36:0x00a1, B:39:0x00b5, B:41:0x00ea, B:42:0x00ed, B:43:0x00f3, B:45:0x010f, B:47:0x0119, B:48:0x0139, B:50:0x0180, B:58:0x01b6, B:60:0x01c0, B:62:0x01ca, B:63:0x0252, B:67:0x0261, B:69:0x026a, B:77:0x0285, B:81:0x02ae, B:85:0x02b6, B:87:0x02c5, B:90:0x02de, B:92:0x02e5, B:97:0x02f4, B:99:0x02fa, B:101:0x0304, B:103:0x0323, B:122:0x0378, B:166:0x04c3, B:168:0x04cc, B:170:0x04d2, B:172:0x04e6, B:175:0x050e, B:213:0x05e2, B:215:0x05fd, B:217:0x0615, B:219:0x061b, B:221:0x0621, B:222:0x0626, B:224:0x062d, B:226:0x0635, B:228:0x0665, B:230:0x066b, B:232:0x0671, B:234:0x0694, B:235:0x0698, B:236:0x069c, B:238:0x06a4, B:240:0x06ba, B:242:0x06c1, B:241:0x06be, B:263:0x071e, B:266:0x0745, B:286:0x081a, B:290:0x083b, B:293:0x08b0, B:297:0x08dd, B:299:0x08e6, B:301:0x08ec, B:303:0x094b, B:305:0x0951, B:307:0x095d, B:308:0x095f, B:310:0x0963, B:315:0x0973, B:317:0x09b3, B:319:0x09b9, B:322:0x09cb, B:321:0x09c4, B:311:0x0966, B:313:0x096e, B:314:0x0971, B:298:0x08e1, B:330:0x0a2c, B:329:0x0a29, B:331:0x0a2d, B:333:0x0a33, B:334:0x0a41, B:336:0x0a8f, B:352:0x0ad3, B:354:0x0b1a, B:356:0x0b20, B:358:0x0b26, B:360:0x0b2b, B:359:0x0b29, B:361:0x0b3d, B:364:0x0b5d, B:366:0x0b70, B:369:0x0b7b, B:371:0x0b8c, B:373:0x0b92, B:375:0x0b9a, B:376:0x0bab, B:400:0x0bd8, B:402:0x0bdd, B:406:0x0bf5, B:405:0x0be4, B:384:0x0bc0, B:383:0x0bbd, B:391:0x0bcb, B:390:0x0bc8, B:396:0x0bd0, B:397:0x0bd3, B:267:0x074d, B:269:0x0753, B:271:0x0782, B:272:0x07a5, B:274:0x07ab, B:277:0x07db, B:279:0x07e0, B:280:0x07e5, B:282:0x07f3, B:283:0x0812, B:247:0x06d2, B:249:0x06e0, B:250:0x06ee, B:252:0x06f6, B:254:0x070f, B:262:0x071d, B:261:0x071a, B:187:0x052b, B:186:0x0528, B:190:0x0536, B:192:0x0550, B:196:0x0562, B:197:0x058c, B:201:0x05a7, B:204:0x05b3, B:206:0x05bb, B:207:0x05be, B:210:0x05d0, B:203:0x05b0, B:109:0x0349, B:111:0x0353, B:116:0x0360, B:70:0x026d, B:72:0x0272, B:73:0x0277, B:75:0x027b, B:76:0x0283, B:53:0x0189, B:56:0x0192, B:35:0x009d, B:363:0x0b55, B:294:0x08d3, B:296:0x08d9, B:183:0x0523, B:387:0x0bc3, B:326:0x0a24, B:337:0x0aa6, B:338:0x0ab2, B:340:0x0ab8, B:343:0x0ac6, B:349:0x0ace, B:350:0x0ad1, B:394:0x0bce, B:253:0x0708, B:365:0x0b66, B:258:0x0715, B:380:0x0bb8), top: B:423:0x0068, inners: #0, #1, #4, #5, #6, #8, #11, #12, #14, #15, #16 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void e(MessageIdType messageIdType, basd basdVar, long j, Uri uri, Uri uri2, int i, int i2, Action action, int i3, int i4, int i5, long j2, long j3, long j4, int i6, int i7, String str, enxu enxuVar, int i8, Optional optional, OptionalInt optionalInt, enyw enywVar, int i9, Duration duration, Optional optional2, Optional optional3, elpf elpfVar) throws Throwable {
        eieu eieuVar;
        Throwable th;
        long j5;
        int i10;
        final MessageCoreData messageCoreData;
        MessageCoreData messageCoreDataX;
        String str2;
        int iJ;
        ekrz ekrzVar;
        Uri uri3;
        MessageCoreData messageCoreData2;
        final MessageCoreData messageCoreDataF;
        String str3;
        long j6;
        int i11;
        boolean z;
        int i12;
        boolean z2;
        String str4;
        Uri uri4;
        int i13;
        int i14;
        MessageCoreData messageCoreData3;
        Uri uri5;
        boolean z3;
        int i15;
        eieu eieuVarK;
        int i16;
        ConversationIdType conversationIdType;
        int i17;
        Uri uri6;
        bqkg bqkgVarA;
        final MessageIdType messageIdTypeC;
        ckmc ckmcVar;
        ckmb ckmbVarA;
        eieu eieuVar2;
        clko clkoVar;
        int i18;
        avbo avboVar;
        eieu eieuVarK2 = eiiy.k("SentMessageProcessor::processResult");
        try {
            j5 = -1;
        } catch (Throwable th2) {
            th = th2;
            eieuVar = eieuVarK2;
        }
        try {
            try {
                if (messageIdType.c()) {
                    if (basd.l(basdVar)) {
                        messageCoreDataX = ((baxe) this.k.b()).x(basdVar);
                        if (messageCoreDataX != null && messageCoreDataX.n() != -1 && messageCoreDataX.de()) {
                            eieuVar = eieuVarK2;
                            if (i == 0) {
                                messageCoreData = messageCoreDataX;
                                i10 = 0;
                            }
                            eieuVar.close();
                            return;
                        }
                    } else {
                        i10 = i;
                        eieuVar = eieuVarK2;
                        messageCoreData = null;
                    }
                    if (((apoa) this.O.b()).a() || messageCoreData == null) {
                        str2 = "updateRevocation";
                    } else {
                        if (messageCoreData.d() != 0) {
                            str2 = "updateRevocation";
                            if (messageCoreData.d() == 1) {
                            }
                        } else {
                            str2 = "updateRevocation";
                        }
                        this.B.ifPresent(new Consumer() { // from class: ayie
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                final MessageCoreData messageCoreData4 = messageCoreData;
                                eiju eijuVarA = ((cmxq) obj).a(messageCoreData4.C());
                                final ayih ayihVar = this.a;
                                eijuVarA.k(auvh.c(new Consumer() { // from class: ayhy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj2) {
                                        if (((Boolean) obj2).booleanValue()) {
                                            MessageCoreData messageCoreData5 = messageCoreData4;
                                            ayih ayihVar2 = ayihVar;
                                            cmxr cmxrVar = ayihVar2.f;
                                            MessageIdType messageIdTypeC2 = messageCoreData5.C();
                                            int iB = ayihVar2.b(messageCoreData5);
                                            Map map = cmxrVar.b;
                                            if (!map.containsKey(messageIdTypeC2)) {
                                                map.put(messageIdTypeC2, Long.valueOf(cmxrVar.d.f().toEpochMilli()));
                                            }
                                            emjn emjnVar = (emjn) emjo.a.createBuilder();
                                            long epochMilli = cmxrVar.d.f().toEpochMilli() - ((Long) map.get(messageIdTypeC2)).longValue();
                                            emjnVar.copyOnWrite();
                                            emjo emjoVar = (emjo) emjnVar.instance;
                                            emjoVar.b |= 1;
                                            emjoVar.c = epochMilli;
                                            elho elhoVarB = ((aixn) cmxrVar.e.b()).b(iB);
                                            emjnVar.copyOnWrite();
                                            emjo emjoVar2 = (emjo) emjnVar.instance;
                                            elhoVarB.getClass();
                                            emjoVar2.d = elhoVarB;
                                            emjoVar2.b |= 2;
                                            emjo emjoVar3 = (emjo) emjnVar.build();
                                            Map map2 = cmxrVar.c;
                                            emiu emiuVar = (emiu) Map.EL.getOrDefault(map2, messageIdTypeC2, (emiu) emiv.a.createBuilder());
                                            emiuVar.copyOnWrite();
                                            emiv emivVar = (emiv) emiuVar.instance;
                                            emjoVar3.getClass();
                                            evtg evtgVar = emivVar.d;
                                            if (!evtgVar.c()) {
                                                emivVar.d = evsn.mutableCopy(evtgVar);
                                            }
                                            emivVar.d.add(emjoVar3);
                                            cqbd cqbdVarA = cmxr.a.a();
                                            cqbdVarA.I("the telephony state size is");
                                            cqbdVarA.G(((emiv) emiuVar.instance).d.size());
                                            cqbdVarA.I("for messageId:");
                                            cqbdVarA.H(messageIdTypeC2.a);
                                            cqbdVarA.r();
                                            map2.put(messageIdTypeC2, emiuVar);
                                        }
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                }), ayihVar.e);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    this.I.c(messageCoreData != null ? null : messageCoreData.aJ(), basdVar, 5, optional2);
                    if (messageCoreData != null) {
                        ekrw ekrwVarJ = h.j();
                        ekrwVarJ.X(eksq.a, "BugleDataModel");
                        ekrd ekrdVar = (ekrd) ekrwVarJ;
                        ekrdVar.X(cqnc.b, messageIdType);
                        ekrdVar.X(cqnc.f, basdVar);
                        ekrdVar.X(cqnc.M, Long.valueOf(j));
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "processResultInTrace", 615, "SentMessageProcessor.java")).q("Sent message is missing from local database.");
                        ajft ajftVarE = this.l.e();
                        if (ajftVarE != null) {
                            ajftVarE.d(uri);
                        }
                        axtl.e(0, duration, action);
                    } else {
                        bvec bvecVar = (bvec) this.N.fH().fM(elpfVar);
                        if (!messageCoreData.P().equals(bvec.UNKNOWN) && !messageCoreData.P().equals(bvecVar)) {
                            ekrw ekrwVarJ2 = h.j();
                            ekrwVarJ2.X(eksq.a, "BugleDataModel");
                            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "checkAndOverwriteXmsTransport", 1489, "SentMessageProcessor.java")).D("Overwriting message xmsTransport (current: %s, new: %s) as it is different from the one in the transport's response, this is likely caused by a fallback message being sent before receiving previous response.", messageCoreData.P(), bvecVar);
                        }
                        messageCoreData.ca(bvecVar);
                        ekrg ekrgVar = h;
                        ekrw ekrwVarE = ekrgVar.e();
                        ekrz ekrzVar2 = eksq.a;
                        ekrwVarE.X(ekrzVar2, "BugleDataModel");
                        ekrd ekrdVar2 = (ekrd) ekrwVarE;
                        ekrz ekrzVar3 = cqnc.b;
                        ekrdVar2.X(ekrzVar3, messageIdType);
                        ekrz ekrzVar4 = cqnc.f;
                        ekrdVar2.X(ekrzVar4, basdVar);
                        MessageCoreData messageCoreData4 = messageCoreData;
                        ekrdVar2.X(cqnc.C, MessageData.ay(messageCoreData4.d()));
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "processResultInTrace", 634, "SentMessageProcessor.java")).s("Process sent message result. %s", messageCoreData4.t());
                        if (messageCoreData4.cO() && this.C.o) {
                            i10 = 2;
                            iJ = -1;
                        } else if (messageCoreData4.k() != 1 || i10 == 6) {
                            iJ = i6;
                        } else {
                            ekrw ekrwVarJ3 = ekrgVar.j();
                            ekrwVarJ3.X(ekrzVar2, "BugleDataModel");
                            ekrd ekrdVar3 = (ekrd) ekrwVarJ3;
                            ekrdVar3.X(ekrzVar3, messageIdType);
                            ekrdVar3.X(ekrzVar4, basdVar);
                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "processResultInTrace", 645, "SentMessageProcessor.java")).q("already completes. Maybe was rcs fallback");
                        }
                        if (messageCoreData4.cX() && baui.k(messageCoreData4.k())) {
                            ekrw ekrwVarH = ekrgVar.h();
                            ekrwVarH.X(eksq.a, "BugleDataModel");
                            ekrd ekrdVar4 = (ekrd) ekrwVarH;
                            ekrdVar4.X(cqnc.b, messageIdType);
                            ekrdVar4.X(cqnc.f, messageCoreData4.F());
                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "processResultInTrace", 657, "SentMessageProcessor.java")).s("Display/Delivery receipt received before message sent confirmation. %s", messageCoreData4.t());
                            elof elofVar = (elof) elpg.b.createBuilder();
                            elofVar.copyOnWrite();
                            elpg elpgVar = (elpg) elofVar.instance;
                            elpgVar.i = 1;
                            elpgVar.c |= 2;
                            elofVar.copyOnWrite();
                            elpg elpgVar2 = (elpg) elofVar.instance;
                            elpgVar2.W = i8 - 1;
                            elpgVar2.d |= 524288;
                            elofVar.copyOnWrite();
                            elpg elpgVar3 = (elpg) elofVar.instance;
                            elpgVar3.Y = enywVar.h;
                            elpgVar3.d |= 2097152;
                            this.l.I(messageCoreData4, i3, j2, ainm.a(this.s), elofVar);
                            h(elofVar);
                            axtl.e(14, duration, action);
                        } else {
                            if (!messageCoreData4.dg() || i7 <= 1) {
                                ekrzVar = ekrzVar3;
                            } else {
                                cqaz.k(true);
                                int iF = messageCoreData4.f();
                                if (iF == 0) {
                                    i18 = i7 - 1;
                                } else {
                                    int i19 = iF >> 16;
                                    char c2 = (char) iF;
                                    if (c2 > i10) {
                                        iJ = messageCoreData4.j();
                                        i10 = c2;
                                    }
                                    char c3 = (char) i19;
                                    if (c3 <= 1) {
                                        avboVar = new avbo(i10, iJ);
                                        ekrzVar = ekrzVar3;
                                        if (avboVar != null) {
                                            i10 = avboVar.a;
                                            iJ = avboVar.b;
                                        }
                                    } else {
                                        i18 = c3 - 1;
                                    }
                                }
                                ConversationIdType conversationIdTypeA = messageCoreData4.A();
                                MessageIdType messageIdTypeC2 = messageCoreData4.C();
                                baxe baxeVar = (baxe) this.k.b();
                                String[] strArr = MessagesTable.a;
                                ekrzVar = ekrzVar3;
                                brdu brduVar = new brdu();
                                brduVar.ap("updateSmsSendStatus");
                                brduVar.P(iJ);
                                cqaz.k(i18 < 65535);
                                cqaz.k(i10 < 65535);
                                brduVar.B((i18 << 16) | i10);
                                if (!baxeVar.V(conversationIdTypeA, messageIdTypeC2, brduVar)) {
                                    ekrw ekrwVarJ4 = ekrgVar.j();
                                    ekrwVarJ4.X(ekrzVar2, "BugleDataModel");
                                    ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "updateSmsSendStatus", 443, "SentMessageProcessor.java")).q("failed to update SMS send status");
                                }
                                avboVar = null;
                                if (avboVar != null) {
                                }
                            }
                            int i20 = iJ;
                            int i21 = messageCoreData4.k() == 21 ? 7 : i10;
                            if (uri2 == null || !messageCoreData4.cO()) {
                                uri3 = uri2;
                                messageCoreData2 = messageCoreData4;
                                messageCoreDataF = messageCoreData2;
                            } else {
                                uri3 = uri2;
                                messageCoreData2 = messageCoreData4;
                                messageCoreDataF = f(messageCoreData2, uri3);
                                if (messageCoreDataF == null) {
                                    ekrw ekrwVarI = ekrgVar.i();
                                    ekrwVarI.X(ekrzVar2, "BugleDataModel");
                                    ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor", "processResultInTrace", 707, "SentMessageProcessor.java")).q("Unable to read sending message");
                                    messageCoreDataF = messageCoreData2;
                                    i21 = 2;
                                    uri3 = null;
                                }
                            }
                            ConversationIdType conversationIdTypeA2 = messageCoreDataF.A();
                            int iD = messageCoreDataF.d();
                            ekgb ekgbVarB = ((baqt) this.j.b()).b(conversationIdTypeA2);
                            if (i21 == 1) {
                                str3 = "com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor";
                                j6 = j2;
                                if (messageCoreDataF.cH(j6)) {
                                    i11 = iD;
                                } else {
                                    i11 = iD;
                                    if (messageCoreDataF.f() != 10004 && (i21 != 6 || messageCoreDataF.a() < ((Integer) c.e()).intValue())) {
                                        z = true;
                                    }
                                    if (i21 != 0) {
                                        eieu eieuVarK3 = eiiy.k("SentMessageProcessor::updateMessageMetadata");
                                        try {
                                            messageCoreDataF.bl(j6);
                                            eieuVar2 = eieuVarK3;
                                            try {
                                                z2 = z;
                                                if (((ekoe) ekgbVarB).c == 1 && messageCoreDataF.cZ()) {
                                                    ekrw ekrwVarH2 = ekrgVar.h();
                                                    ekrwVarH2.X(ekrzVar2, "BugleDataModel");
                                                    ekrd ekrdVar5 = (ekrd) ekrwVarH2;
                                                    ekrdVar5.X(ekrzVar, messageIdType);
                                                    str4 = str3;
                                                    i12 = i21;
                                                    uri4 = uri3;
                                                    ((ekrd) ekrdVar5.h(str4, "processResultInTrace", 733, "SentMessageProcessor.java")).s("Message is revocable. %s", messageCoreDataF.t());
                                                    messageCoreDataF.bh();
                                                    ((baxe) this.k.b()).U(messageCoreDataF);
                                                    this.y.a();
                                                    chwq chwqVar = this.q;
                                                    if (chwqVar.x(chwqVar.i(messageCoreDataF.F())) && messageCoreDataF.d() != 3 && messageCoreDataF.F().k()) {
                                                        this.r.b(conversationIdTypeA2, eljx.DELIVERY_MESSAGE_TIMEOUT);
                                                    }
                                                } else {
                                                    i12 = i21;
                                                    str4 = str3;
                                                    uri4 = uri3;
                                                }
                                                if (this.X.a() && messageCoreDataF.cC()) {
                                                    clls cllsVar = (clls) this.Y.b();
                                                    messageCoreDataF.getClass();
                                                    clkq clkqVar = cllsVar.b;
                                                    MessagePartCoreData messagePartCoreData = (MessagePartCoreData) fcva.N(messageCoreDataF.M());
                                                    if (!messagePartCoreData.be()) {
                                                        throw new IllegalArgumentException("Message is not an end of emergency message");
                                                    }
                                                    String strAb = messagePartCoreData.ab();
                                                    if (strAb == null) {
                                                        throw new IllegalArgumentException("Invalid end of emergency message text");
                                                    }
                                                    clmu clmuVar = clhr.a(strAb).c;
                                                    if (clmuVar == null) {
                                                        clmuVar = clmu.a;
                                                    }
                                                    clmt clmtVarB = clmt.b(clmuVar.c);
                                                    if (clmtVarB == null) {
                                                        clmtVarB = clmt.UNRECOGNIZED;
                                                    }
                                                    int iOrdinal = clmtVarB.ordinal();
                                                    if (iOrdinal == 1) {
                                                        clkoVar = clko.b;
                                                    } else {
                                                        if (iOrdinal != 2) {
                                                            throw new IllegalArgumentException("Unexpected help state in end of emergency content");
                                                        }
                                                        clkoVar = clko.a;
                                                    }
                                                    clko clkoVar2 = clkoVar;
                                                    String str5 = ((SelfIdentityIdImpl) messageCoreDataF.v()).a;
                                                    SelfIdentityId selfIdentityIdV = messageCoreDataF.v();
                                                    selfIdentityIdV.getClass();
                                                    ConversationIdType conversationIdTypeA3 = messageCoreDataF.A();
                                                    conversationIdTypeA3.getClass();
                                                    evvp evvpVarC = evxc.c(messageCoreDataF.o());
                                                    evvpVarC.getClass();
                                                    MessageCoreData messageCoreDataA = clkqVar.a(str5, selfIdentityIdV, conversationIdTypeA3, evvpVarC, clkoVar2);
                                                    cllsVar.a.a(messageCoreDataA);
                                                    ((baqi) cllsVar.c.b()).e(messageCoreDataF.A(), messageCoreDataF.C(), Long.valueOf(messageCoreDataA.o()), bvdk.UNARCHIVED, false);
                                                }
                                                long epochMilli = this.s.f().toEpochMilli();
                                                eieuVar2.close();
                                                if (messageCoreDataF.cO() && messageCoreDataF.u() != null && ((Boolean) ((cczi) chxx.a.get()).e()).booleanValue()) {
                                                    Uri uriU = messageCoreDataF.u();
                                                    ekrw ekrwVarH3 = ekrgVar.h();
                                                    ekrwVarH3.X(ekrzVar2, "BugleDataModel");
                                                    j5 = epochMilli;
                                                    ((ekrd) ((ekrd) ekrwVarH3).h(str4, "processResultInTrace", 757, "SentMessageProcessor.java")).D("Updating MMS transaction ID in Telephony. Message URI: %s, Message Id: %s", uriU, messageCoreDataF.D());
                                                    String strG = g(messageCoreDataF);
                                                    if (strG != null && uriU != null) {
                                                        ((cmqj) this.V.b()).J(uriU, strG);
                                                    }
                                                } else {
                                                    j5 = epochMilli;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                Throwable th4 = th;
                                                try {
                                                    eieuVar2.close();
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    th4.addSuppressed(th5);
                                                    throw th4;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            eieuVar2 = eieuVarK3;
                                        }
                                    } else {
                                        i12 = i21;
                                        z2 = z;
                                        str4 = str3;
                                        uri4 = uri3;
                                        if (z2) {
                                            messageCoreDataF.bf(j6);
                                            messageCoreDataF.bK(i2);
                                            ajhd ajhdVar = (ajhd) this.H.a.b();
                                            if (ajhdVar.Y()) {
                                                ajhdVar.ah(messageCoreDataF, i3, i4, i5, i20, 22, enxuVar, i8, i9, Optional.empty(), Optional.empty(), Optional.empty());
                                                i13 = i20;
                                                i14 = i12;
                                                messageCoreData3 = messageCoreData2;
                                                uri5 = uri4;
                                                z3 = false;
                                                long j7 = j5;
                                                i15 = i14;
                                                this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                                messageCoreDataF.bR(i13);
                                                if (this.m.F()) {
                                                    messageCoreDataF.bS(this.t.a(i3).b.getString("smsErrorDescMap", ""));
                                                }
                                                if (messageCoreDataF.cw() && !TextUtils.isEmpty(str)) {
                                                    messageCoreDataF.bp(str);
                                                }
                                                messageCoreDataF.bO(i4);
                                                if (i15 != 0) {
                                                    int i22 = ((ekoe) ekgbVarB).c;
                                                    int i23 = 0;
                                                    while (i23 < i22) {
                                                        alqm alqmVar = (alqm) ekgbVarB.get(i23);
                                                        cczv cczvVar = alvx.a;
                                                        String strP = alqmVar.p(((Boolean) new ejxr() { // from class: aluv
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejxr
                                                            public final Object get() {
                                                                return Boolean.valueOf(eotp.a("bugle.enable_mi_in_sent_message_processor", "bugle"));
                                                            }
                                                        }.get()).booleanValue());
                                                        strP.getClass();
                                                        int i24 = i22;
                                                        if (!((aquo) this.ab.b()).a() || !alqmVar.v() || !messageCoreDataF.cX()) {
                                                            i23++;
                                                            if (alqmVar.u()) {
                                                                cgbn cgbnVar = this.u;
                                                                cgbnVar.w(conversationIdTypeA2, strP);
                                                                if (((Boolean) new aluq().get()).booleanValue()) {
                                                                    cgbnVar.v(conversationIdTypeA2, alqmVar);
                                                                } else {
                                                                    cgbnVar.w(conversationIdTypeA2, strP);
                                                                }
                                                                messageCoreDataF.bd(j6);
                                                            } else {
                                                                i22 = i24;
                                                            }
                                                        } else if (((ccwi) this.ac.b()).a((String) alqmVar.e().map(new Function() { // from class: ayif
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return ((aubq) obj).d;
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        }).orElse(strP), amrb.a) == null) {
                                                            messageCoreDataF.aU(j6);
                                                        } else {
                                                            messageCoreDataF.bb(j6);
                                                        }
                                                        z3 = true;
                                                    }
                                                }
                                                if (i15 == 0 || z3) {
                                                    if (((Boolean) clgw.b.e()).booleanValue()) {
                                                        final MessageIdType messageIdTypeC3 = messageCoreDataF.C();
                                                        this.B.ifPresent(new Consumer() { // from class: ayhz
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Consumer
                                                            /* renamed from: accept */
                                                            public final void z(Object obj) {
                                                                int i25 = ayih.g;
                                                                ((cmxq) obj).e(messageIdTypeC3);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                return Consumer$CC.$default$andThen(this, consumer);
                                                            }
                                                        });
                                                    }
                                                    ckfo ckfoVar = this.T;
                                                    if (messageCoreDataF.cX()) {
                                                        ckgi ckgiVar = (ckgi) ckfoVar.b.b();
                                                        MessageIdType messageIdTypeC4 = messageCoreDataF.C();
                                                        eieuVarK = eiiy.k("RcsStillSendingMessageTracker::stopTracking");
                                                        try {
                                                            ckgiVar.f.d(messageIdTypeC4, bvdo.RCS_STILL_SENDING);
                                                            eieuVarK.close();
                                                        } finally {
                                                            try {
                                                                eieuVarK.close();
                                                                throw th;
                                                            } catch (Throwable th7) {
                                                                th.addSuppressed(th7);
                                                            }
                                                        }
                                                    }
                                                }
                                                if (this.z.c(messageCoreDataF, uri5, z3, Optional.of(new ajqo(i5, Optional.ofNullable(enxuVar), i8, i9, optional3)))) {
                                                    if (z3) {
                                                        this.x.d();
                                                        z3 = true;
                                                    } else {
                                                        if (optional.isPresent()) {
                                                            boolean zBooleanValue = ((Boolean) optional.get()).booleanValue();
                                                            baxe baxeVar2 = (baxe) this.k.b();
                                                            ConversationIdType conversationIdTypeA4 = messageCoreDataF.A();
                                                            MessageIdType messageIdTypeC5 = messageCoreDataF.C();
                                                            String[] strArr2 = MessagesTable.a;
                                                            brdu brduVar2 = new brdu();
                                                            brduVar2.ap("updateMessageRevocability");
                                                            brduVar2.h(zBooleanValue);
                                                            if (!baxeVar2.V(conversationIdTypeA4, messageIdTypeC5, brduVar2)) {
                                                                ekrw ekrwVarJ5 = h.j();
                                                                ekrwVarJ5.X(eksq.a, "BugleDataModel");
                                                                ekrd ekrdVar6 = (ekrd) ekrwVarJ5;
                                                                ekrdVar6.X(cqnc.b, messageCoreDataF.C());
                                                                ((ekrd) ekrdVar6.h(str4, "updateMessageRevocability", 424, "SentMessageProcessor.java")).q("failed to update message's canRevokeBeforeDeliveredWithRcs");
                                                            }
                                                        }
                                                        if (optional.isPresent()) {
                                                            ConversationIdType conversationIdTypeA5 = messageCoreDataF.A();
                                                            Boolean bool = (Boolean) optional.get();
                                                            bool.booleanValue();
                                                            String[] strArr3 = botm.a;
                                                            bote boteVar = new bote();
                                                            String str6 = str2;
                                                            boteVar.ap(str6);
                                                            int iIntValue = botm.g().intValue();
                                                            int iIntValue2 = botm.g().intValue();
                                                            if (iIntValue2 < 48040) {
                                                                dqru.x("rcs_session_allows_revocation", iIntValue2);
                                                            }
                                                            if (iIntValue >= 48040) {
                                                                boteVar.a.put("rcs_session_allows_revocation", bool);
                                                            }
                                                            if (!((bakt) this.i.b()).aj(conversationIdTypeA5, boteVar)) {
                                                                ekrw ekrwVarJ6 = h.j();
                                                                ekrwVarJ6.X(eksq.a, "BugleDataModel");
                                                                ekrd ekrdVar7 = (ekrd) ekrwVarJ6;
                                                                ekrdVar7.X(cqnc.s, conversationIdTypeA5);
                                                                ((ekrd) ekrdVar7.h(str4, str6, 1079, "SentMessageProcessor.java")).q("failed to update conversation's RcsSessionAllowsRevocation");
                                                            }
                                                            this.F.d(conversationIdTypeA5);
                                                        }
                                                        z3 = false;
                                                    }
                                                    if (!z2) {
                                                        i16 = i11;
                                                        this.A.c(conversationIdTypeA2, !z3, i15, i16, i3, true);
                                                        conversationIdType = conversationIdTypeA2;
                                                        i17 = i15;
                                                    }
                                                    if (z3) {
                                                        Optional optional4 = this.D;
                                                        optional4.isPresent();
                                                        Object obj = optional4.get();
                                                        ConversationIdType conversationIdTypeA6 = messageCoreDataF.A();
                                                        SelfIdentityId selfIdentityIdV2 = messageCoreDataF.v();
                                                        final MessageIdType messageIdTypeC6 = messageCoreDataF.C();
                                                        conversationIdTypeA6.getClass();
                                                        String str7 = ((SelfIdentityIdImpl) selfIdentityIdV2).a;
                                                        ejwl.b(!messageIdTypeC6.c(), "reactionMessageId is needed to revert reaction.");
                                                        eksl ekslVar = (eksl) ckvv.a.h();
                                                        ekslVar.X(cqnc.s, conversationIdTypeA6);
                                                        ekslVar.X(cqnc.p, str7);
                                                        ekslVar.X(ckmz.a, messageIdTypeC6);
                                                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/reactions/transport/failedhandler/ReactionsSendingFailedHandlerImpl", "revertReactionInDatabase", 51, "ReactionsSendingFailedHandlerImpl.java")).q("Start handling reverting message reaction.");
                                                        bqkgVarA = bqkl.a();
                                                        bqkgVarA.A("isMessageIdReaction");
                                                        bqkgVarA.f(new Function() { // from class: ckvs
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj2) {
                                                                bqkk bqkkVar = (bqkk) obj2;
                                                                eksp ekspVar = ckvv.a;
                                                                bqkkVar.b(messageIdTypeC6);
                                                                int iIntValue3 = bqkl.c().intValue();
                                                                if (iIntValue3 < 46020) {
                                                                    dqru.x("reacted_message_id", iIntValue3);
                                                                }
                                                                bqkkVar.ap(new dqpn("message_reactions.reacted_message_id", 6));
                                                                return bqkkVar;
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        });
                                                        if (!bqkgVarA.b().U()) {
                                                        }
                                                    }
                                                    if (messageCoreDataF.cX()) {
                                                    }
                                                    ekrw ekrwVarH4 = h.h();
                                                    ekrwVarH4.X(eksq.a, "BugleDataModel");
                                                    ekrd ekrdVar8 = (ekrd) ekrwVarH4;
                                                    ekrdVar8.X(cqnc.C, MessageData.ay(i16));
                                                    ekrdVar8.X(cqnc.b, messageCoreDataF.C());
                                                    ekrdVar8.X(cqnc.f, messageCoreDataF.F());
                                                    ekrdVar8.X(cqnc.s, conversationIdType);
                                                    ((ekrd) ekrdVar8.h(str4, "processResultInTrace", 929, "SentMessageProcessor.java")).A("Done sending %s, status: %s", messageCoreDataF.t(), this.n.d(i17));
                                                    ajhd ajhdVar2 = this.l;
                                                    ajft ajftVarE2 = ajhdVar2.e();
                                                    if (i17 != 0) {
                                                    }
                                                } else {
                                                    i16 = i11;
                                                    conversationIdType = conversationIdTypeA2;
                                                    i17 = i15;
                                                    if (z3 && !z2) {
                                                        Optional optional42 = this.D;
                                                        optional42.isPresent();
                                                        Object obj2 = optional42.get();
                                                        ConversationIdType conversationIdTypeA62 = messageCoreDataF.A();
                                                        SelfIdentityId selfIdentityIdV22 = messageCoreDataF.v();
                                                        final MessageIdType messageIdTypeC62 = messageCoreDataF.C();
                                                        conversationIdTypeA62.getClass();
                                                        String str72 = ((SelfIdentityIdImpl) selfIdentityIdV22).a;
                                                        ejwl.b(!messageIdTypeC62.c(), "reactionMessageId is needed to revert reaction.");
                                                        eksl ekslVar2 = (eksl) ckvv.a.h();
                                                        ekslVar2.X(cqnc.s, conversationIdTypeA62);
                                                        ekslVar2.X(cqnc.p, str72);
                                                        ekslVar2.X(ckmz.a, messageIdTypeC62);
                                                        ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/reactions/transport/failedhandler/ReactionsSendingFailedHandlerImpl", "revertReactionInDatabase", 51, "ReactionsSendingFailedHandlerImpl.java")).q("Start handling reverting message reaction.");
                                                        bqkgVarA = bqkl.a();
                                                        bqkgVarA.A("isMessageIdReaction");
                                                        bqkgVarA.f(new Function() { // from class: ckvs
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj22) {
                                                                bqkk bqkkVar = (bqkk) obj22;
                                                                eksp ekspVar = ckvv.a;
                                                                bqkkVar.b(messageIdTypeC62);
                                                                int iIntValue3 = bqkl.c().intValue();
                                                                if (iIntValue3 < 46020) {
                                                                    dqru.x("reacted_message_id", iIntValue3);
                                                                }
                                                                bqkkVar.ap(new dqpn("message_reactions.reacted_message_id", 6));
                                                                return bqkkVar;
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        });
                                                        if (!bqkgVarA.b().U()) {
                                                            bqkg bqkgVarA2 = bqkl.a();
                                                            bqkgVarA2.A("ReactionsSendingFailedHandlerImpl#getReactedMessageId");
                                                            bqkgVarA2.e(new Function() { // from class: ckvt
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj3) {
                                                                    eksp ekspVar = ckvv.a;
                                                                    return ((bqjp) obj3).d;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            });
                                                            bqkgVarA2.f(new Function() { // from class: ckvu
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj3) {
                                                                    bqkk bqkkVar = (bqkk) obj3;
                                                                    eksp ekspVar = ckvv.a;
                                                                    bqkkVar.b(messageIdTypeC62);
                                                                    return bqkkVar;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            });
                                                            bqjr bqjrVar = (bqjr) bqkgVarA2.b().p();
                                                            try {
                                                                if (bqjrVar.moveToFirst()) {
                                                                    messageIdTypeC = bqjrVar.c();
                                                                    bqjrVar.close();
                                                                } else {
                                                                    bqjrVar.close();
                                                                    messageIdTypeC = bary.a;
                                                                }
                                                                if (!messageIdTypeC.c()) {
                                                                    ckvo ckvoVarA = ckvr.a();
                                                                    ckvoVarA.A("getLastNotFailedOutgoingReactionForMessage");
                                                                    ckvoVarA.k(new ckvp((ckvq) new Function() { // from class: ckou
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        /* renamed from: andThen */
                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                            return Function$CC.$default$andThen(this, function);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        public final Object apply(Object obj3) {
                                                                            ckvq ckvqVar = (ckvq) obj3;
                                                                            ckvqVar.ap(new dqpm("messages.message_status", 4, ckvq.at(new int[]{8, 9, 13, 18, 19, 22, 24}), true));
                                                                            ckvqVar.ap(new dqwx("messages.message_status", "1", "25"));
                                                                            int iIntValue3 = ckvr.c().intValue();
                                                                            if (iIntValue3 < 46020) {
                                                                                dqru.x("reacted_message_id", iIntValue3);
                                                                            }
                                                                            ckvqVar.ap(new dqpj("message_reactions.reacted_message_id", 1, Long.valueOf(bary.a(messageIdTypeC))));
                                                                            return ckvqVar;
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                            return Function$CC.$default$compose(this, function);
                                                                        }
                                                                    }.apply(new ckvq())));
                                                                    ckvoVarA.D((String) DesugarArrays.stream(new ckvl[]{new ckvl(ckvr.b.a)}).map(new Function() { // from class: ckvn
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        /* renamed from: andThen */
                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                            return Function$CC.$default$andThen(this, function);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        public final Object apply(Object obj3) {
                                                                            return ((ckvl) obj3).a();
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                            return Function$CC.$default$compose(this, function);
                                                                        }
                                                                    }).collect(Collectors.joining(", ")));
                                                                    ckvoVarA.y(1);
                                                                    ckov ckovVar = (ckov) ckvoVarA.b().l();
                                                                    if (ckovVar == null) {
                                                                        ckmcVar = ckmc.REMOVE_REACTION;
                                                                        eksl ekslVar3 = (eksl) ckvv.a.h();
                                                                        ekslVar3.X(cqnc.s, conversationIdTypeA62);
                                                                        ekrz ekrzVar5 = cqnc.p;
                                                                        String str8 = ((SelfIdentityIdImpl) selfIdentityIdV22).a;
                                                                        ekslVar3.X(ekrzVar5, str8);
                                                                        ekslVar3.X(ckmz.d, messageIdTypeC);
                                                                        ekslVar3.X(ckmz.a, messageIdTypeC62);
                                                                        ekslVar3.X(ckmz.g, ckmcVar);
                                                                        MessageIdType messageIdType2 = messageIdTypeC;
                                                                        ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/reactions/transport/failedhandler/ReactionsSendingFailedHandlerImpl", "revertReactionInDatabase", 76, "ReactionsSendingFailedHandlerImpl.java")).q("Reverting reaction, retrieved all necessary information.");
                                                                        if (ckovVar != null) {
                                                                            ckmbVarA = ckovVar.f();
                                                                            if (ckmbVarA == null) {
                                                                                ckmbVarA = ckmg.a(ckovVar.g());
                                                                            }
                                                                        } else {
                                                                            ckmbVarA = ckmg.a(ckml.REACTION_TYPE_UNSPECIFIED);
                                                                        }
                                                                        ckmb ckmbVar = ckmbVarA;
                                                                        ckvy ckvyVar = ((ckvv) obj2).b;
                                                                        ckmh ckmhVar = (ckmh) ckmi.a.createBuilder();
                                                                        cklx cklxVar = (cklx) ckly.a.createBuilder();
                                                                        cklxVar.copyOnWrite();
                                                                        ((ckly) cklxVar.instance).b = str8;
                                                                        cklxVar.copyOnWrite();
                                                                        ((ckly) cklxVar.instance).c = true;
                                                                        ckmhVar.copyOnWrite();
                                                                        ckmi ckmiVar = (ckmi) ckmhVar.instance;
                                                                        ckly cklyVar = (ckly) cklxVar.build();
                                                                        cklyVar.getClass();
                                                                        ckmiVar.c = cklyVar;
                                                                        ckmiVar.b |= 1;
                                                                        ckvyVar.a(ckwk.a(conversationIdTypeA62, messageIdType2, ckmbVar, (ckmi) ckmhVar.build(), ckmcVar, null), bary.a);
                                                                    } else if (ckovVar.f() != null) {
                                                                        ckml ckmlVarB = ckml.b(ckovVar.f().e);
                                                                        if (ckmlVarB == null) {
                                                                            ckmlVarB = ckml.UNRECOGNIZED;
                                                                        }
                                                                        if (ckmlVarB != ckml.REACTION_TYPE_UNSPECIFIED) {
                                                                            ckmcVar = ckmc.ADD_REACTION;
                                                                        }
                                                                        eksl ekslVar32 = (eksl) ckvv.a.h();
                                                                        ekslVar32.X(cqnc.s, conversationIdTypeA62);
                                                                        ekrz ekrzVar52 = cqnc.p;
                                                                        String str82 = ((SelfIdentityIdImpl) selfIdentityIdV22).a;
                                                                        ekslVar32.X(ekrzVar52, str82);
                                                                        ekslVar32.X(ckmz.d, messageIdTypeC);
                                                                        ekslVar32.X(ckmz.a, messageIdTypeC62);
                                                                        ekslVar32.X(ckmz.g, ckmcVar);
                                                                        MessageIdType messageIdType22 = messageIdTypeC;
                                                                        ((eksl) ekslVar32.h("com/google/android/apps/messaging/shared/reactions/transport/failedhandler/ReactionsSendingFailedHandlerImpl", "revertReactionInDatabase", 76, "ReactionsSendingFailedHandlerImpl.java")).q("Reverting reaction, retrieved all necessary information.");
                                                                        if (ckovVar != null) {
                                                                        }
                                                                        ckmb ckmbVar2 = ckmbVarA;
                                                                        ckvy ckvyVar2 = ((ckvv) obj2).b;
                                                                        ckmh ckmhVar2 = (ckmh) ckmi.a.createBuilder();
                                                                        cklx cklxVar2 = (cklx) ckly.a.createBuilder();
                                                                        cklxVar2.copyOnWrite();
                                                                        ((ckly) cklxVar2.instance).b = str82;
                                                                        cklxVar2.copyOnWrite();
                                                                        ((ckly) cklxVar2.instance).c = true;
                                                                        ckmhVar2.copyOnWrite();
                                                                        ckmi ckmiVar2 = (ckmi) ckmhVar2.instance;
                                                                        ckly cklyVar2 = (ckly) cklxVar2.build();
                                                                        cklyVar2.getClass();
                                                                        ckmiVar2.c = cklyVar2;
                                                                        ckmiVar2.b |= 1;
                                                                        ckvyVar2.a(ckwk.a(conversationIdTypeA62, messageIdType22, ckmbVar2, (ckmi) ckmhVar2.build(), ckmcVar, null), bary.a);
                                                                    } else {
                                                                        if (ckovVar.g() != ckml.REACTION_TYPE_UNSPECIFIED) {
                                                                            ckmcVar = ckmc.ADD_REACTION;
                                                                        }
                                                                        eksl ekslVar322 = (eksl) ckvv.a.h();
                                                                        ekslVar322.X(cqnc.s, conversationIdTypeA62);
                                                                        ekrz ekrzVar522 = cqnc.p;
                                                                        String str822 = ((SelfIdentityIdImpl) selfIdentityIdV22).a;
                                                                        ekslVar322.X(ekrzVar522, str822);
                                                                        ekslVar322.X(ckmz.d, messageIdTypeC);
                                                                        ekslVar322.X(ckmz.a, messageIdTypeC62);
                                                                        ekslVar322.X(ckmz.g, ckmcVar);
                                                                        MessageIdType messageIdType222 = messageIdTypeC;
                                                                        ((eksl) ekslVar322.h("com/google/android/apps/messaging/shared/reactions/transport/failedhandler/ReactionsSendingFailedHandlerImpl", "revertReactionInDatabase", 76, "ReactionsSendingFailedHandlerImpl.java")).q("Reverting reaction, retrieved all necessary information.");
                                                                        if (ckovVar != null) {
                                                                        }
                                                                        ckmb ckmbVar22 = ckmbVarA;
                                                                        ckvy ckvyVar22 = ((ckvv) obj2).b;
                                                                        ckmh ckmhVar22 = (ckmh) ckmi.a.createBuilder();
                                                                        cklx cklxVar22 = (cklx) ckly.a.createBuilder();
                                                                        cklxVar22.copyOnWrite();
                                                                        ((ckly) cklxVar22.instance).b = str822;
                                                                        cklxVar22.copyOnWrite();
                                                                        ((ckly) cklxVar22.instance).c = true;
                                                                        ckmhVar22.copyOnWrite();
                                                                        ckmi ckmiVar22 = (ckmi) ckmhVar22.instance;
                                                                        ckly cklyVar22 = (ckly) cklxVar22.build();
                                                                        cklyVar22.getClass();
                                                                        ckmiVar22.c = cklyVar22;
                                                                        ckmiVar22.b |= 1;
                                                                        ckvyVar22.a(ckwk.a(conversationIdTypeA62, messageIdType222, ckmbVar22, (ckmi) ckmhVar22.build(), ckmcVar, null), bary.a);
                                                                    }
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    if (messageCoreDataF.cX()) {
                                                        auvh.h(eijx.f(new Runnable() { // from class: ayic
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                ((axka) this.a.d.b()).a(messageCoreDataF.A());
                                                            }
                                                        }, this.K));
                                                    }
                                                    ekrw ekrwVarH42 = h.h();
                                                    ekrwVarH42.X(eksq.a, "BugleDataModel");
                                                    ekrd ekrdVar82 = (ekrd) ekrwVarH42;
                                                    ekrdVar82.X(cqnc.C, MessageData.ay(i16));
                                                    ekrdVar82.X(cqnc.b, messageCoreDataF.C());
                                                    ekrdVar82.X(cqnc.f, messageCoreDataF.F());
                                                    ekrdVar82.X(cqnc.s, conversationIdType);
                                                    ((ekrd) ekrdVar82.h(str4, "processResultInTrace", 929, "SentMessageProcessor.java")).A("Done sending %s, status: %s", messageCoreDataF.t(), this.n.d(i17));
                                                    ajhd ajhdVar22 = this.l;
                                                    ajft ajftVarE22 = ajhdVar22.e();
                                                    if (i17 != 0) {
                                                        ainn ainnVarA = ainm.a(this.s);
                                                        bayi bayiVar = (bayi) this.J.b();
                                                        messageCoreDataF.getClass();
                                                        eieu eieuVarH = eiiy.h("OnMessageUpdatedCompositeListener.onProcessSendSuccess");
                                                        try {
                                                            for (bayh bayhVar : (Set) bayiVar.a.b()) {
                                                                eieu eieuVarC = bayhVar.c();
                                                                try {
                                                                    bayhVar.a(messageCoreDataF);
                                                                    fczl.a(eieuVarC, null);
                                                                } finally {
                                                                }
                                                            }
                                                            fczl.a(eieuVarH, null);
                                                            final elof elofVar2 = (elof) elpg.b.createBuilder();
                                                            elofVar2.copyOnWrite();
                                                            elpg elpgVar4 = (elpg) elofVar2.instance;
                                                            elpgVar4.i = 1;
                                                            elpgVar4.c |= 2;
                                                            elofVar2.copyOnWrite();
                                                            elpg elpgVar5 = (elpg) elofVar2.instance;
                                                            elpgVar5.W = i8 - 1;
                                                            elpgVar5.d |= 524288;
                                                            elofVar2.copyOnWrite();
                                                            elpg elpgVar6 = (elpg) elofVar2.instance;
                                                            elpgVar6.Y = enywVar.h;
                                                            elpgVar6.d |= 2097152;
                                                            if (this.X.a() && messageCoreDataF.da()) {
                                                                elpa elpaVar = messageCoreDataF.cC() ? elpa.END_OF_EMERGENCY : elpa.SOS_MESSAGE;
                                                                elofVar2.copyOnWrite();
                                                                elpg elpgVar7 = (elpg) elofVar2.instance;
                                                                elpgVar7.ay = elpaVar.e;
                                                                elpgVar7.e |= 65536;
                                                            }
                                                            optional3.ifPresent(new Consumer() { // from class: ayht
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Consumer
                                                                /* renamed from: accept */
                                                                public final void z(Object obj3) {
                                                                    elof elofVar3 = elofVar2;
                                                                    elofVar3.copyOnWrite();
                                                                    elpg elpgVar8 = (elpg) elofVar3.instance;
                                                                    evsy evsyVar = elpg.a;
                                                                    elpgVar8.ah = ((elol) obj3).d;
                                                                    elpgVar8.d |= Integer.MIN_VALUE;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                                }
                                                            });
                                                            eieuVarK = eiiy.k("SentMessageProcessor::logMessageSentOrReceived");
                                                            try {
                                                                ajhdVar22.I(messageCoreData3, i3, j7, ainnVarA, elofVar2);
                                                                h(elofVar2);
                                                                eieuVarK.close();
                                                                eieuVarK = eiiy.k("SentMessageProcessor::logSentMessageLinkAnnotationEvents");
                                                                try {
                                                                    this.o.ifPresent(new Consumer() { // from class: ayhu
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Consumer
                                                                        /* renamed from: accept */
                                                                        public final void z(Object obj3) {
                                                                            int i25 = ayih.g;
                                                                            ((aikq) obj3).b(messageCoreDataF);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                                        }
                                                                    });
                                                                    eieuVarK.close();
                                                                    if (messageCoreDataF.cO()) {
                                                                        if (ajftVarE22 != null) {
                                                                            uri6 = uri;
                                                                            ajftVarE22.b(1, uri6, j4, j3, messageCoreDataF.am());
                                                                        } else {
                                                                            uri6 = uri;
                                                                        }
                                                                        final Uri uriU2 = messageCoreDataF.u();
                                                                        if (uriU2 != null) {
                                                                            if (this.Z.a()) {
                                                                                ((awlc) this.aa.b()).d(new Consumer() { // from class: ayhv
                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    @Override // java.util.function.Consumer
                                                                                    /* renamed from: accept */
                                                                                    public final void z(Object obj3) {
                                                                                        int i25 = ayih.g;
                                                                                        messageCoreDataF.aI();
                                                                                        ((cmvv) obj3).d(uriU2);
                                                                                    }

                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                                    }
                                                                                });
                                                                            } else {
                                                                                this.G.ifPresent(new Consumer() { // from class: ayhw
                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    @Override // java.util.function.Consumer
                                                                                    /* renamed from: accept */
                                                                                    public final void z(Object obj3) {
                                                                                        int i25 = ayih.g;
                                                                                        messageCoreDataF.aI();
                                                                                        ((cmvv) obj3).d(uriU2);
                                                                                    }

                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                                    }
                                                                                });
                                                                            }
                                                                        }
                                                                    } else {
                                                                        uri6 = uri;
                                                                    }
                                                                    if (ajftVarE22 != null) {
                                                                        ajftVarE22.d(uri6);
                                                                    }
                                                                    if (!z2) {
                                                                        i(z3, messageCoreDataF);
                                                                    }
                                                                    if (z3 || z2) {
                                                                        MessageCoreData messageCoreData5 = messageCoreDataF;
                                                                        c(messageCoreData5, i4, optionalInt, i9, elpfVar);
                                                                        messageCoreDataF = messageCoreData5;
                                                                    }
                                                                    axtl.e(a(messageCoreDataF, i17), duration, action);
                                                                } finally {
                                                                }
                                                            } finally {
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            } else {
                                                ajhdVar.n();
                                            }
                                        } else {
                                            i13 = i20;
                                            long epochMilli2 = this.s.f().toEpochMilli();
                                            if (messageCoreDataF.cX()) {
                                                i14 = i12;
                                                messageCoreData3 = messageCoreData2;
                                                if (i14 == 5) {
                                                    messageCoreDataF.bg(epochMilli2);
                                                    i14 = 5;
                                                }
                                                if (messageCoreDataF.f() != 10004) {
                                                    messageCoreDataF.bK(i2);
                                                }
                                                messageCoreDataF.bz(false);
                                                ajft ajftVarE3 = this.l.e();
                                                if (!messageCoreDataF.cO() && ajftVarE3 != null) {
                                                    ajftVarE3.a(1, uri, i5);
                                                }
                                                uri5 = uri4;
                                                z3 = true;
                                                long j72 = j5;
                                                i15 = i14;
                                                this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                                messageCoreDataF.bR(i13);
                                                if (this.m.F()) {
                                                }
                                                if (messageCoreDataF.cw()) {
                                                    messageCoreDataF.bp(str);
                                                }
                                                messageCoreDataF.bO(i4);
                                                if (i15 != 0) {
                                                }
                                                if (i15 == 0) {
                                                    if (((Boolean) clgw.b.e()).booleanValue()) {
                                                    }
                                                    ckfo ckfoVar2 = this.T;
                                                    if (messageCoreDataF.cX()) {
                                                    }
                                                    if (this.z.c(messageCoreDataF, uri5, z3, Optional.of(new ajqo(i5, Optional.ofNullable(enxuVar), i8, i9, optional3)))) {
                                                    }
                                                }
                                            } else {
                                                i14 = i12;
                                                messageCoreData3 = messageCoreData2;
                                            }
                                            messageCoreDataF.bb(epochMilli2);
                                            if (messageCoreDataF.f() != 10004) {
                                            }
                                            messageCoreDataF.bz(false);
                                            ajft ajftVarE32 = this.l.e();
                                            if (!messageCoreDataF.cO()) {
                                                uri5 = uri4;
                                                z3 = true;
                                                long j722 = j5;
                                                i15 = i14;
                                                this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                                messageCoreDataF.bR(i13);
                                                if (this.m.F()) {
                                                }
                                                if (messageCoreDataF.cw()) {
                                                }
                                                messageCoreDataF.bO(i4);
                                                if (i15 != 0) {
                                                }
                                                if (i15 == 0) {
                                                }
                                            }
                                        }
                                    }
                                    i14 = i12;
                                    messageCoreData3 = messageCoreData2;
                                    uri5 = uri4;
                                    i13 = i20;
                                    z3 = false;
                                    long j7222 = j5;
                                    i15 = i14;
                                    this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                    messageCoreDataF.bR(i13);
                                    if (this.m.F()) {
                                    }
                                    if (messageCoreDataF.cw()) {
                                    }
                                    messageCoreDataF.bO(i4);
                                    if (i15 != 0) {
                                    }
                                    if (i15 == 0) {
                                    }
                                }
                                z = false;
                                if (i21 != 0) {
                                }
                                i14 = i12;
                                messageCoreData3 = messageCoreData2;
                                uri5 = uri4;
                                i13 = i20;
                                z3 = false;
                                long j72222 = j5;
                                i15 = i14;
                                this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                messageCoreDataF.bR(i13);
                                if (this.m.F()) {
                                }
                                if (messageCoreDataF.cw()) {
                                }
                                messageCoreDataF.bO(i4);
                                if (i15 != 0) {
                                }
                                if (i15 == 0) {
                                }
                            } else if (i21 == 6) {
                                i21 = 6;
                                str3 = "com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor";
                                j6 = j2;
                                if (messageCoreDataF.cH(j6)) {
                                }
                                z = false;
                                if (i21 != 0) {
                                }
                                i14 = i12;
                                messageCoreData3 = messageCoreData2;
                                uri5 = uri4;
                                i13 = i20;
                                z3 = false;
                                long j722222 = j5;
                                i15 = i14;
                                this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                messageCoreDataF.bR(i13);
                                if (this.m.F()) {
                                }
                                if (messageCoreDataF.cw()) {
                                }
                                messageCoreDataF.bO(i4);
                                if (i15 != 0) {
                                }
                                if (i15 == 0) {
                                }
                            } else {
                                i11 = iD;
                                str3 = "com/google/android/apps/messaging/shared/datamodel/action/SentMessageProcessor";
                                z = false;
                                j6 = j2;
                                if (i21 != 0) {
                                }
                                i14 = i12;
                                messageCoreData3 = messageCoreData2;
                                uri5 = uri4;
                                i13 = i20;
                                z3 = false;
                                long j7222222 = j5;
                                i15 = i14;
                                this.w.f(messageCoreDataF.C(), new avbo(i14, i13));
                                messageCoreDataF.bR(i13);
                                if (this.m.F()) {
                                }
                                if (messageCoreDataF.cw()) {
                                }
                                messageCoreDataF.bO(i4);
                                if (i15 != 0) {
                                }
                                if (i15 == 0) {
                                }
                            }
                        }
                    }
                    eieuVar.close();
                    return;
                }
                messageCoreDataX = ((baxe) this.k.b()).w(messageIdType);
                if (((apoa) this.O.b()).a()) {
                    str2 = "updateRevocation";
                    this.I.c(messageCoreData != null ? null : messageCoreData.aJ(), basdVar, 5, optional2);
                    if (messageCoreData != null) {
                    }
                }
                eieuVar.close();
                return;
            } catch (Throwable th8) {
                th = th8;
                th = th;
                try {
                    eieuVar.close();
                    throw th;
                } catch (Throwable th9) {
                    th.addSuppressed(th9);
                    throw th;
                }
            }
            eieuVar = eieuVarK2;
            messageCoreData = messageCoreDataX;
            i10 = i;
        } catch (Throwable th10) {
            th = th10;
            eieuVar = eieuVarK2;
            eieuVar.close();
            throw th;
        }
    }
}
