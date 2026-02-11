package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.chatsession.ChatSessionMessageEvent;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ciwi {
    public static final cqce a = cqce.g("BugleDataModel", "RcsDeliveryReportProcessor");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor");
    private final fcsu A;
    private final fcsu B;
    private final eosc C;
    private final eosc D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final apto H;
    private final awlc I;
    public final ajhd c;
    public final cogw d;
    public final fcsu e;
    public final fcsu f;
    public final dqsn g;
    public final cqjy h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final awlc n;
    public final asbq o;
    private final cteb p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final ains t;
    private final Optional u;
    private final auau v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ciwi(cteb ctebVar, ajhd ajhdVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, ains ainsVar, dqsn dqsnVar, cqjy cqjyVar, Optional optional, auau auauVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar16, awlc awlcVar, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, apto aptoVar, awlc awlcVar2, asbq asbqVar) {
        this.p = ctebVar;
        this.c = ajhdVar;
        this.d = cogwVar;
        this.e = fcsuVar3;
        this.s = fcsuVar4;
        this.A = fcsuVar5;
        this.t = ainsVar;
        this.g = dqsnVar;
        this.h = cqjyVar;
        this.u = optional;
        this.v = auauVar;
        this.w = fcsuVar6;
        this.x = fcsuVar7;
        this.y = fcsuVar8;
        this.z = fcsuVar9;
        this.i = fcsuVar10;
        this.j = fcsuVar11;
        this.q = fcsuVar;
        this.r = fcsuVar2;
        this.B = fcsuVar12;
        this.k = fcsuVar13;
        this.f = fcsuVar14;
        this.l = fcsuVar15;
        this.C = eoscVar;
        this.D = eoscVar2;
        this.m = fcsuVar16;
        this.n = awlcVar;
        this.E = fcsuVar17;
        this.F = fcsuVar18;
        this.G = fcsuVar19;
        this.H = aptoVar;
        this.I = awlcVar2;
        this.o = asbqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String d(ChatSessionMessageEvent chatSessionMessageEvent) {
        String str = chatSessionMessageEvent.a;
        if (str == null) {
            throw new IllegalStateException("RcsDeliveryReportProcessor: User ID of sender was null.");
        }
        fcsu fcsuVar = this.s;
        ParticipantsTable.BindData bindDataC = ((bbca) fcsuVar.b()).c(str);
        if (bindDataC == null) {
            return ((bbca) fcsuVar.b()).j(bbbd.f(str));
        }
        String strR = bindDataC.R();
        strR.getClass();
        return strR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(ConversationIdType conversationIdType, aubq aubqVar, aubq aubqVar2, boolean z) {
        ekrd ekrdVarI = a.i();
        ekrdVarI.X(cqnc.I, aubqVar.d);
        ((ekrd) ekrdVarI.h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "logAndDisableEncryptionForRemoteRegistration", 728, "RcsDeliveryReportProcessor.java")).t("Disable [isGroup=%s] encryption on the remote instance.", Boolean.valueOf(z));
        ((bagy) this.G.b()).a(aubqVar2, conversationIdType).c(aubqVar, z, elyd.RECEIVED_PLAINTEXT_DELIVERY_RECEIPT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(MessageCoreData messageCoreData, ConversationIdType conversationIdType, enyw enywVar) {
        ainn ainnVarA = ainm.a(this.d);
        Optional optionalEmpty = Optional.empty();
        bajf bajfVarA = ((axgh) this.q.b()).a(conversationIdType);
        if (bajfVarA != null) {
            optionalEmpty = Optional.of(Integer.valueOf(bajfVarA.E()));
        }
        this.c.ab(messageCoreData, optionalEmpty, enywVar, ainnVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final ChatSessionMessageEvent chatSessionMessageEvent, final cbqz cbqzVar, final basd basdVar, final elpg elpgVar) {
        final basd basdVarA = basd.a(chatSessionMessageEvent.c);
        return ((ciza) this.F.b()).a(ciyz.DELIVERED).i(new eooz() { // from class: ciwg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ciwi ciwiVar = this.a;
                cmoi cmoiVar = (cmoi) ciwiVar.l.b();
                final basd basdVar2 = basdVarA;
                cmoiVar.e(basdVar2, 2);
                if (chatSessionMessageEvent.h == 50035) {
                    final MessageIdType messageIdType = bary.a;
                    ekrg ekrgVar = ciwi.b;
                    ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "updateStatusInUiWithoutDb", 377, "RcsDeliveryReportProcessor.java")).t("Setting delivered status in status tracker using rcsMessageId only for rcsMessageId: %s", basdVar2);
                    if (((byej) ciwiVar.m.b()).c(basdVar2, 2)) {
                        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "updateStatusInUiWithoutDb", 390, "RcsDeliveryReportProcessor.java")).q("Successfully updated status in status tracker to delivered; now notifying UI.");
                        eieu eieuVarK = eiiy.k("RcsDeliveryReportProcessor::onMessageStatusChanging");
                        try {
                            ciwiVar.n.d(new Consumer() { // from class: ciwd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj2) {
                                    ((byee) obj2).c(messageIdType, basdVar2);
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
                    } else {
                        ((ekrd) ((ekrd) ciwi.b.e()).h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "updateStatusInUiWithoutDb", 397, "RcsDeliveryReportProcessor.java")).q("Status in status tracker was unchanged.");
                    }
                }
                return ((cmoi) ciwiVar.l.b()).b(basdVar2);
            }
        }, this.D).h(new ejvr() { // from class: ciwh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                final ciwi ciwiVar = this.a;
                final ChatSessionMessageEvent chatSessionMessageEvent2 = chatSessionMessageEvent;
                final cbqz cbqzVar2 = cbqzVar;
                final basd basdVar2 = basdVar;
                final elpg elpgVar2 = elpgVar;
                return (Void) ciwiVar.g.b(new ejxr() { // from class: ciwb
                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        final int i;
                        eieu eieuVarK = eiiy.k("RcsDeliveryReportProcessor.processInternal");
                        final elpg elpgVar3 = elpgVar2;
                        basd basdVar3 = basdVar2;
                        final ChatSessionMessageEvent chatSessionMessageEvent3 = chatSessionMessageEvent2;
                        final cbqz cbqzVar3 = cbqzVar2;
                        final ciwi ciwiVar2 = ciwiVar;
                        try {
                            if (ciwiVar2.h.s) {
                                cqbd cqbdVarA = ciwi.a.a();
                                cqbdVarA.I("Ignoring received RCS IMDN for debugging");
                                cqbdVarA.r();
                            } else {
                                final long epochMilli = ciwiVar2.d.f().toEpochMilli();
                                basd basdVarA2 = basd.a(chatSessionMessageEvent3.c);
                                final MessageCoreData messageCoreDataY = ((baxe) ciwiVar2.e.b()).y(basdVarA2);
                                fhaz fhazVarAJ = messageCoreDataY == null ? null : messageCoreDataY.aJ();
                                if (messageCoreDataY == null) {
                                    ((ains) ciwiVar2.f.b()).c("Bugle.Rcs.Chat.Message.DeliveryReport.Nonexistent.Counts");
                                    if (((eoth) ((asbe) ciwiVar2.o).a.b()).a("bugle.enable_log_imdn_for_non_existent_message")) {
                                        int i2 = chatSessionMessageEvent3.h;
                                        ciwiVar2.c.s(basdVarA2, i2 != 50032 ? i2 != 50035 ? 3 : 1 : 10);
                                    }
                                }
                                if (((Boolean) cmxp.d.e()).booleanValue()) {
                                    String strF = basdVar3.f();
                                    if (fhazVarAJ != null) {
                                        String str = fhazVarAJ.b;
                                        fcsu fcsuVar = ciwiVar2.k;
                                        ((cmxn) fcsuVar.b()).c(strF, str);
                                        ((cmxn) fcsuVar.b()).e(str, 10, cmxn.k);
                                    }
                                }
                                int i3 = chatSessionMessageEvent3.h;
                                if (i3 == 50032) {
                                    ciwiVar2.b(fhazVarAJ, chatSessionMessageEvent3, febt.BUGLE_SENDING_INTERNAL_STATUS_DISPLAYED);
                                    i = 11;
                                } else if (i3 != 50035) {
                                    ciwiVar2.b(fhazVarAJ, chatSessionMessageEvent3, febt.BUGLE_SENDING_INTERNAL_STATUS_DELIVERY_EVENT_UNHANDLED);
                                    cqbd cqbdVarE = ciwi.a.e();
                                    cqbdVarE.I("Unhandled delivery event");
                                    cqbdVarE.I(chatSessionMessageEvent3);
                                    cqbdVarE.r();
                                } else {
                                    ciwiVar2.b(fhazVarAJ, chatSessionMessageEvent3, febt.BUGLE_SENDING_INTERNAL_STATUS_DELIVERED);
                                    i = 2;
                                }
                                if (messageCoreDataY == null) {
                                    cqbd cqbdVarB = ciwi.a.b();
                                    cqbdVarB.I("cannot find");
                                    cqbdVarB.d(bary.b(chatSessionMessageEvent3.c));
                                    cqbdVarB.r();
                                } else {
                                    ciwiVar2.g.d("RcsDeliveryReportProcessor#executeAction", new Runnable() { // from class: ciwc
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            MessageCoreData messageCoreDataW;
                                            ciwi ciwiVar3 = ciwiVar2;
                                            MessageCoreData messageCoreData = messageCoreDataY;
                                            ChatSessionMessageEvent chatSessionMessageEvent4 = chatSessionMessageEvent3;
                                            cbqz cbqzVar4 = cbqzVar3;
                                            long j = epochMilli;
                                            int i4 = i;
                                            elpg elpgVar4 = elpgVar3;
                                            ciwiVar3.c(messageCoreData, chatSessionMessageEvent4, cbqzVar4, j, i4, elpgVar4);
                                            if (messageCoreData.D().c()) {
                                                return;
                                            }
                                            MessageIdType messageIdTypeD = messageCoreData.D();
                                            if (messageIdTypeD.c() || (messageCoreDataW = ((baxe) ciwiVar3.e.b()).w(messageIdTypeD)) == null) {
                                                return;
                                            }
                                            ciwiVar3.c(messageCoreDataW, chatSessionMessageEvent4, cbqzVar4, j, i4, elpgVar4);
                                        }
                                    });
                                    ((bxlc) ciwiVar2.j.b()).j(messageCoreDataY.A(), messageCoreDataY.C());
                                    if (i == 2) {
                                        bayi bayiVar = (bayi) ciwiVar2.i.b();
                                        eieu eieuVarH = eiiy.h("OnMessageUpdatedCompositeListener.onProcessDeliveredSuccess");
                                        try {
                                            for (bayg baygVar : (Set) bayiVar.b.b()) {
                                                eieu eieuVarA = baygVar.a();
                                                try {
                                                    baygVar.b(messageCoreDataY);
                                                    fczl.a(eieuVarA, null);
                                                } catch (Throwable th) {
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th2) {
                                                        fczl.a(eieuVarA, th);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            fczl.a(eieuVarH, null);
                                        } finally {
                                        }
                                    }
                                }
                            }
                            eieuVarK.close();
                            return null;
                        } finally {
                        }
                    }
                });
            }
        }, this.C);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(fhaz fhazVar, ChatSessionMessageEvent chatSessionMessageEvent, febt febtVar) {
        ((aylz) this.w.b()).c(fhazVar, basd.a(chatSessionMessageEvent.c), 7, Optional.of(febtVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final MessageCoreData messageCoreData, final ChatSessionMessageEvent chatSessionMessageEvent, final cbqz cbqzVar, long j, int i, elpg elpgVar) {
        final long j2;
        final long j3;
        if (!cbqzVar.equals(messageCoreData.Q())) {
            this.I.d(new Consumer() { // from class: ciwe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    ((civy) obj).a(messageCoreData, cbqzVar, chatSessionMessageEvent);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        if (messageCoreData.cB() && !cbqzVar.d() && chatSessionMessageEvent.h == 50035) {
            cqce cqceVar = a;
            cqceVar.r("Etouffee message was not successfully delivered.");
            MessageIdType messageIdTypeD = messageCoreData.D();
            if (messageIdTypeD.c() || messageIdTypeD.equals(messageCoreData.C())) {
                ((bxjg) this.A.b()).a(messageCoreData.A(), messageCoreData.C(), d(chatSessionMessageEvent), Instant.ofEpochMilli(j));
            }
            ajqy ajqyVarP = ajrb.p();
            ajqyVarP.c(messageCoreData.C());
            ajqyVarP.g(embo.RECIPIENT_DID_NOT_DECRYPT);
            ajqyVarP.h(19);
            fcsu fcsuVar = this.y;
            if (!((bvur) fcsuVar.b()).h() || !chatSessionMessageEvent.d) {
                ajqyVarP.f(this.v.a());
            }
            ((ajrc) this.E.b()).c(ajqyVarP.a());
            if (!bvdi.d(((bakt) this.x.b()).c(messageCoreData.A()))) {
                e(messageCoreData.A(), (aubq) Collection.EL.stream(((baqt) this.r.b()).b(messageCoreData.A())).map(new Function() { // from class: civz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((alqm) obj).e();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).flatMap(new Function() { // from class: ciwa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((Optional) obj).stream();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).findFirst().orElseThrow(), messageCoreData.w(), false);
            } else if (((bvur) fcsuVar.b()).h()) {
                this.t.e("Bugle.Etouffee.Conversation.Encryption.Update", bwvi.DOWNGRADE_GROUP_PLAIN_TEXT_DELIVERY_IMDN.u);
                aubq aubqVarW = messageCoreData.w();
                String str = chatSessionMessageEvent.a;
                if (TextUtils.isEmpty(str)) {
                    ((ekrd) cqceVar.k().h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "disableGroupEncryptionOnly", 697, "RcsDeliveryReportProcessor.java")).q("Report sender id is empty.");
                } else {
                    e(messageCoreData.A(), ((asqx) this.B.b()).a(str, false), aubqVarW, true);
                }
                ConversationIdType conversationIdTypeA = messageCoreData.A();
                ekrd ekrdVarI = cqceVar.i();
                ekrdVarI.X(cqnc.s, conversationIdTypeA);
                ((ekrd) ekrdVarI.h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "disableGroupEncryptionOnly", 711, "RcsDeliveryReportProcessor.java")).q("Disable encryption on the group conversation.");
                ((bvus) this.z.b()).h(aubqVarW, conversationIdTypeA, 0, bwvi.DEFAULT);
            } else {
                ((ekrd) cqceVar.i().h("com/google/android/apps/messaging/shared/rcs/incoming/RcsDeliveryReportProcessor", "disableEncryptionForConversation", 659, "RcsDeliveryReportProcessor.java")).r("Disabling encryption for group conversration, but e2ee is not enabled. Participant count: %d.", ((ekoe) ((baqt) this.r.b()).b(messageCoreData.A())).c);
            }
            this.t.c("Bugle.Etouffee.Plaintext.Report.Delivery.Counts");
            return;
        }
        if (messageCoreData.cB() && cbqzVar.equals(cbqz.a) && chatSessionMessageEvent.h == 50032) {
            a.r("Etouffee message received an IMDN display report.");
            this.t.c("Bugle.Etouffee.Plaintext.Report.Read.Counts");
            return;
        }
        int iK = messageCoreData.k();
        final String strD = d(chatSessionMessageEvent);
        final MessageIdType messageIdTypeC = messageCoreData.C();
        basd basdVarF = messageCoreData.F();
        if (chatSessionMessageEvent.h == 50035) {
            ajhd ajhdVar = this.c;
            ajhdVar.z(messageCoreData, strD);
            enyw enywVarB = enyw.b(elpgVar.Y);
            if (enywVarB == null) {
                enywVarB = enyw.UNKNOWN_RCS_TYPE;
            }
            ajhdVar.t(basdVarF, messageCoreData, 1, enywVarB);
            j3 = j;
            j2 = 0;
        } else {
            ajhd ajhdVar2 = this.c;
            ajhdVar2.A(messageCoreData, strD);
            enyw enywVarB2 = enyw.b(elpgVar.Y);
            if (enywVarB2 == null) {
                enywVarB2 = enyw.UNKNOWN_RCS_TYPE;
            }
            ajhdVar2.t(basdVarF, messageCoreData, 10, enywVarB2);
            j2 = j;
            j3 = 0;
        }
        cqbd cqbdVarC = a.c();
        cqbdVarC.I("Received RCS Delivery Report");
        cqbdVarC.o(messageIdTypeC, messageCoreData.A());
        cqbdVarC.h(basdVarF);
        cqbdVarC.r();
        final bxjg bxjgVar = (bxjg) this.A.b();
        final ConversationIdType conversationIdTypeA2 = messageCoreData.A();
        eieu eieuVarK = eiiy.k("ReportOperations#updateDeliveryReport");
        try {
            cqaz.h();
            ((dqsn) bxjgVar.b.b()).d("ReportOperations#updateDeliveryReport", new Runnable() { // from class: bxjf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    final MessageIdType messageIdType = messageIdTypeC;
                    final String str2 = strD;
                    eieu eieuVarK2 = eiiy.k("ReportOperations#getReportTimesForParticipant");
                    try {
                        btbo btboVarB = btbt.b();
                        btboVarB.A("getReportTimesForParticipant");
                        btboVarB.e(new Function() { // from class: bxje
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                btbs btbsVar = (btbs) obj;
                                btbsVar.b(messageIdType);
                                btbsVar.c(Long.parseLong(str2));
                                return btbsVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        btai btaiVarA = (btai) btboVarB.b().l();
                        if (btaiVarA == null) {
                            btaiVarA = new btal().a();
                        }
                        eieuVarK2.close();
                        long j4 = j3;
                        btak btakVarP = btaiVarA.p();
                        btakVarP.d(messageIdType);
                        btakVarP.e(Long.parseLong(str2));
                        if (j4 != 0) {
                            btakVarP.g(j4);
                        }
                        long j5 = j2;
                        if (j5 != 0) {
                            btakVarP.f(j5);
                            if (btakVarP.d == 0) {
                                btakVarP.g(j5);
                            }
                        }
                        ConversationIdType conversationIdType = conversationIdTypeA2;
                        bxjg bxjgVar2 = bxjgVar;
                        btakVarP.b(Optional.empty());
                        final btai btaiVarA2 = btakVarP.a();
                        final dqsy dqsyVarC = btbt.c();
                        dqru.b(btbt.c(), "read_reports", btaiVarA2, new Function() { // from class: btag
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Long.valueOf(dqsyVarC.Q("read_reports", (dqst) obj, 5));
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Consumer() { // from class: btab
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                btaiVarA2.t((Long) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        ((bxlc) bxjgVar2.a.b()).l(conversationIdType, messageIdType, "read_reports");
                    } catch (Throwable th) {
                        try {
                            eieuVarK2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
            eieuVarK.close();
            int iK2 = messageCoreData.k();
            if (i == 2) {
                if (baui.c(iK2)) {
                    long jR = j3 - messageCoreData.r();
                    if (jR > 0) {
                        this.t.g("Bugle.Rcs.Chat.Message.Delivery.Latency", jR);
                    }
                    if (messageCoreData.d() != 3) {
                        this.t.c("Bugle.Rcs.Chat.Message.Fallback.Duplicate.Counts");
                    }
                } else if (messageCoreData.d() != 3) {
                }
                this.u.ifPresent(new Consumer() { // from class: ciwf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        MessageCoreData messageCoreData2 = messageCoreData;
                        messageCoreData2.u();
                        messageCoreData2.aI();
                        ((cdzq) obj).b();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                baxe baxeVar = (baxe) this.e.b();
                ConversationIdType conversationIdTypeA3 = messageCoreData.A();
                String[] strArr = MessagesTable.a;
                brdu brduVar = new brdu();
                brduVar.ap("updateEventStatus-messages");
                brduVar.U(i);
                brduVar.z(3);
                baxeVar.R(conversationIdTypeA3, messageIdTypeC, brduVar);
            } else if (i == 11 && (baui.c(iK2) || iK2 == 2)) {
                this.u.ifPresent(new Consumer() { // from class: ciwf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        MessageCoreData messageCoreData2 = messageCoreData;
                        messageCoreData2.u();
                        messageCoreData2.aI();
                        ((cdzq) obj).b();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                baxe baxeVar2 = (baxe) this.e.b();
                ConversationIdType conversationIdTypeA32 = messageCoreData.A();
                String[] strArr2 = MessagesTable.a;
                brdu brduVar2 = new brdu();
                brduVar2.ap("updateEventStatus-messages");
                brduVar2.U(i);
                brduVar2.z(3);
                baxeVar2.R(conversationIdTypeA32, messageIdTypeC, brduVar2);
            }
            ConversationIdType conversationIdTypeA4 = messageCoreData.A();
            bakt baktVar = (bakt) this.x.b();
            String[] strArr3 = botm.a;
            bote boteVar = new bote();
            boteVar.ap("updateEventStatus-conversations");
            boteVar.U(Optional.empty());
            baktVar.aj(conversationIdTypeA4, boteVar);
            if (!this.H.a()) {
                this.p.c(conversationIdTypeA4, 4);
            }
            if (i == 2) {
                if (iK != 11) {
                    enyw enywVarB3 = enyw.b(elpgVar.Y);
                    if (enywVarB3 == null) {
                        enywVarB3 = enyw.UNKNOWN_RCS_TYPE;
                    }
                    f(messageCoreData, conversationIdTypeA4, enywVarB3);
                    return;
                }
                return;
            }
            if (i != 11 || iK == 2) {
                return;
            }
            enyw enywVarB4 = enyw.b(elpgVar.Y);
            if (enywVarB4 == null) {
                enywVarB4 = enyw.UNKNOWN_RCS_TYPE;
            }
            f(messageCoreData, conversationIdTypeA4, enywVarB4);
        } finally {
        }
    }
}
