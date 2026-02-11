package com.google.android.apps.messaging.shared.datamodel.action;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.action.ResendMessageAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import defpackage.aika;
import defpackage.ajhd;
import defpackage.ajjx;
import defpackage.ajkb;
import defpackage.ajsn;
import defpackage.alrj;
import defpackage.aqbh;
import defpackage.aqee;
import defpackage.aubq;
import defpackage.aurx;
import defpackage.auvh;
import defpackage.avbn;
import defpackage.axcy;
import defpackage.axgh;
import defpackage.axja;
import defpackage.axtl;
import defpackage.axxy;
import defpackage.ayfb;
import defpackage.ayfc;
import defpackage.aymo;
import defpackage.aypm;
import defpackage.ayrm;
import defpackage.bajf;
import defpackage.bary;
import defpackage.baui;
import defpackage.baxe;
import defpackage.bbdl;
import defpackage.bbfk;
import defpackage.brdu;
import defpackage.bxna;
import defpackage.bydb;
import defpackage.cczi;
import defpackage.chtk;
import defpackage.cogw;
import defpackage.cqjy;
import defpackage.cqnc;
import defpackage.dqru;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.ejvr;
import defpackage.ekrz;
import defpackage.eksl;
import defpackage.eksp;
import defpackage.ekvr;
import defpackage.ekvt;
import defpackage.ekvw;
import defpackage.elgm;
import defpackage.elng;
import defpackage.elnw;
import defpackage.eosc;
import defpackage.fcsu;
import defpackage.feds;
import j$.time.Instant;
import j$.util.Optional;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ResendMessageAction extends Action<MessageCoreData> implements Parcelable {
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    public final ajhd a;
    public final fcsu b;
    public final AtomicReference c;
    public final ayfc d;
    private final fcsu f;
    private final bbdl g;
    private final cogw h;
    private final bxna i;
    private final aika j;
    private final bbfk k;
    private final bydb l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final eosc p;
    private final aqbh q;
    private final fcsu r;
    private final fcsu s;
    private static final eksp e = eksp.c("BugleDataModel");
    public static final Parcelable.Creator<Action<MessageCoreData>> CREATOR = new ayfb();

    /* compiled from: PG */
    public interface a {
        aypm ba();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ResendMessageAction(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, bbdl bbdlVar, cogw cogwVar, bxna bxnaVar, ajhd ajhdVar, aika aikaVar, bbfk bbfkVar, bydb bydbVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, MessageIdType messageIdType, MessageUsageStatisticsData messageUsageStatisticsData, fcsu fcsuVar7, eosc eoscVar, aqbh aqbhVar, fcsu fcsuVar8, fcsu fcsuVar9, AtomicReference atomicReference, fcsu fcsuVar10) {
        super(elgm.RESEND_MESSAGE_ACTION);
        this.d = new ayfc();
        this.A = fcsuVar;
        this.B = fcsuVar3;
        this.f = fcsuVar2;
        this.g = bbdlVar;
        this.h = cogwVar;
        this.i = bxnaVar;
        this.a = ajhdVar;
        this.j = aikaVar;
        this.k = bbfkVar;
        this.l = bydbVar;
        this.m = fcsuVar4;
        this.n = fcsuVar5;
        this.o = fcsuVar6;
        this.b = fcsuVar7;
        this.p = eoscVar;
        this.q = aqbhVar;
        this.r = fcsuVar8;
        this.s = fcsuVar9;
        this.c = atomicReference;
        this.C = fcsuVar10;
        this.v.v("message_id", messageIdType.b());
        this.v.t("message_usage_stats_data", messageUsageStatisticsData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ResendMessageAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object b() {
        fcsu fcsuVar;
        final int i;
        ekrz ekrzVar;
        MessageUsageStatisticsData messageUsageStatisticsData;
        MessageIdType messageIdType;
        axcy axcyVar;
        long j;
        int i2;
        aymo aymoVar = this.v;
        MessageIdType messageIdTypeB = bary.b(aymoVar.l("message_id"));
        MessageUsageStatisticsData messageUsageStatisticsData2 = (MessageUsageStatisticsData) aymoVar.h("message_usage_stats_data");
        fcsu fcsuVar2 = this.f;
        final MessageCoreData messageCoreDataW = ((baxe) fcsuVar2.b()).w(messageIdTypeB);
        if (messageCoreDataW == null) {
            eksl ekslVar = (eksl) e.i();
            ekslVar.X(cqnc.b, messageIdTypeB);
            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "executeAction", 243, "ResendMessageAction.java")).q("ResendMessageAction: Cannot resend, message not found in the database.");
            return null;
        }
        MessageData messageData = (MessageData) messageCoreDataW;
        messageData.k = messageUsageStatisticsData2;
        int i3 = messageData.j.k;
        if (i3 != 8 && i3 != 19 && i3 != 12 && ((!baui.s(i3) || !((cqjy) messageData.g.b()).q()) && i3 != 21)) {
            int i4 = messageData.j.j;
            if (i3 != 7 || (!MessageData.dh(i4) && !MessageData.cP(i4))) {
                eksl ekslVar2 = (eksl) e.j();
                ekslVar2.X(cqnc.b, messageIdTypeB);
                ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "executeAction", 419, "ResendMessageAction.java")).t("Cannot resend message, status: %s", avbn.a(messageCoreDataW.k()));
                return null;
            }
        }
        long epochMilli = this.h.f().toEpochMilli();
        String[] strArr = MessagesTable.a;
        brdu brduVar = new brdu();
        brduVar.ap("ResendMessageAction#executeAction");
        if (messageCoreDataW.cO()) {
            epochMilli = axja.a(epochMilli);
        }
        long j2 = epochMilli;
        this.l.l(messageCoreDataW);
        eksp ekspVar = e;
        eksl ekslVar3 = (eksl) ekspVar.h();
        ekrz ekrzVar2 = cqnc.b;
        ekslVar3.X(ekrzVar2, messageIdTypeB);
        ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "executeAction", 264, "ResendMessageAction.java")).z("ResendMessageAction: Resending message, changed timeStamp: %s to %s", messageCoreDataW.o(), j2);
        long j3 = j2;
        messageCoreDataW.bL(j3);
        if (this.q.a() && messageCoreDataW.da()) {
            fcsuVar = fcsuVar2;
        } else {
            long jF = this.j.f();
            messageCoreDataW.bW(jF);
            int iIntValue = MessagesTable.g().intValue();
            fcsuVar = fcsuVar2;
            int iIntValue2 = MessagesTable.g().intValue();
            if (iIntValue2 < 29100) {
                dqru.x("usage_stats_logging_id", iIntValue2);
            }
            if (iIntValue >= 29100) {
                brduVar.a.put("usage_stats_logging_id", Long.valueOf(jF));
            }
        }
        axcy axcyVarE = this.g.e(messageCoreDataW.v());
        int iE = axcyVarE == null ? -1 : axcyVarE.e();
        int i5 = 4;
        if (!messageCoreDataW.cO() && !messageCoreDataW.cX() && !messageCoreDataW.di()) {
            brduVar.U(4);
            brduVar.G(j3);
            brduVar.O(j3);
            messageUsageStatisticsData = messageUsageStatisticsData2;
            messageIdType = messageIdTypeB;
            i = iE;
        } else if (messageCoreDataW.cl()) {
            MessagePartCoreData messagePartCoreDataH = messageCoreDataW.H();
            messagePartCoreDataH.getClass();
            if (messagePartCoreDataH.H().a()) {
                i = iE;
                ekrzVar = ekrzVar2;
                List listB = this.k.b(messageCoreDataW, i, messageCoreDataW.u(), j3);
                axcyVar = axcyVarE;
                int i6 = true != listB.isEmpty() ? 10 : 4;
                ((baxe) fcsuVar.b()).Q(messageCoreDataW, listB);
                if (listB.isEmpty()) {
                    messageUsageStatisticsData = messageUsageStatisticsData2;
                    messageIdType = messageIdTypeB;
                    i2 = i6;
                    j = j3;
                } else {
                    i2 = i6;
                    messageIdType = messageIdTypeB;
                    messageUsageStatisticsData = messageUsageStatisticsData2;
                    j = j3;
                    this.i.c(listB, ((ajsn) this.s.b()).a(messageCoreDataW.A(), null, false));
                }
                i5 = i2;
            } else {
                i = iE;
                ekrzVar = ekrzVar2;
                messageUsageStatisticsData = messageUsageStatisticsData2;
                messageIdType = messageIdTypeB;
                axcyVar = axcyVarE;
                j = j3;
            }
            brduVar.U(i5);
            if (messageCoreDataW.cX()) {
                ekvr ekvrVarA = ekvw.a();
                ekvrVarA.b(cqnc.w, Integer.valueOf(i));
                ekvrVarA.b(ekrzVar, messageCoreDataW.C());
                ekvt ekvtVarA = ekvrVarA.a();
                if (axcyVar != null) {
                    try {
                        if (axcyVar.i()) {
                            ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "executeAction", 318, "ResendMessageAction.java")).q("Resending an RCS message with the default self id.");
                        }
                    } finally {
                    }
                }
                if (messageCoreDataW.ah().isEmpty()) {
                    ((eksl) ((eksl) ekspVar.e()).h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "recoverSenderSendDestination", 429, "ResendMessageAction.java")).q("RCS message doesn't have sender set on resend, attempting to recover from subId.");
                    aubq aubqVarA = i >= 0 ? ((chtk) this.B.b()).a(i) : null;
                    if (aubqVarA != null) {
                        messageCoreDataW.bP(((alrj) this.A.b()).b(aubqVarA));
                        brduVar.N(aubqVarA.d);
                    } else {
                        ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "recoverSenderSendDestination", 438, "ResendMessageAction.java")).q("Couldn't update missing sender on RCS message resend.");
                    }
                }
                ekvtVarA.close();
            }
            j3 = j;
        }
        brduVar.I(j3);
        brduVar.A(Instant.ofEpochMilli(j3));
        fcsu fcsuVar3 = this.f;
        ((baxe) fcsuVar3.b()).R(messageCoreDataW.A(), messageCoreDataW.C(), brduVar);
        bajf bajfVarA = ((axgh) this.m.b()).a(messageCoreDataW.A());
        final Integer numValueOf = bajfVarA != null ? Integer.valueOf(bajfVarA.E()) : null;
        if (((aqee) this.C.b()).a()) {
            this.a.C(messageCoreDataW, numValueOf, i, (elng) this.d.fM(((aurx) this.o.b()).C()));
        } else {
            AtomicReference atomicReference = this.c;
            if (((feds) atomicReference.get()).equals(feds.UNKNOWN_CLOUD_SYNC_STATUS)) {
                auvh.h(((aurx) this.o.b()).f().h(new ejvr() { // from class: ayfa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ResendMessageAction resendMessageAction = this.a;
                        elng elngVarL = autx.l((auml) obj);
                        resendMessageAction.c.set((feds) resendMessageAction.d.fH().fM(elngVarL));
                        resendMessageAction.a.C(messageCoreDataW, numValueOf, i, elngVarL);
                        return Optional.empty();
                    }
                }, this.p));
            } else {
                this.a.C(messageCoreDataW, numValueOf, i, (elng) this.d.fM((feds) atomicReference.get()));
            }
        }
        if (((Boolean) ((cczi) ajkb.c.get()).e()).booleanValue()) {
            ((ajjx) this.n.b()).b();
        }
        if (((Boolean) ((cczi) MessageUsageStatisticsData.b.get()).e()).booleanValue() && messageUsageStatisticsData != null) {
            messageUsageStatisticsData.o(elnw.RESEND_ATTEMPT);
        }
        this.a.U(messageCoreDataW);
        if (!this.q.a() || !messageCoreDataW.da()) {
            axxy.c(messageCoreDataW);
            axtl.d(6, this);
            return messageCoreDataW;
        }
        eksl ekslVar4 = (eksl) ekspVar.h();
        ekrz ekrzVar3 = cqnc.b;
        MessageIdType messageIdType2 = messageIdType;
        ekslVar4.X(ekrzVar3, messageIdType2);
        ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "executeAction", 388, "ResendMessageAction.java")).q("Resending satellite message by queuing directly in SendMessageAction.");
        MessageCoreData messageCoreDataW2 = ((baxe) fcsuVar3.b()).w(messageIdType2);
        ayrm ayrmVar = (ayrm) this.r.b();
        messageCoreDataW2.getClass();
        Action actionE = ayrmVar.e(messageCoreDataW2, 2);
        if (actionE != null) {
            actionE.B(this);
            return messageCoreDataW;
        }
        eksl ekslVar5 = (eksl) ekspVar.j();
        ekslVar5.X(ekrzVar3, messageIdType2);
        ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/datamodel/action/ResendMessageAction", "executeAction", 400, "ResendMessageAction.java")).q("Cannot resend satellite message, action is null.");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ResendMessage.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    public ResendMessageAction(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, bbdl bbdlVar, cogw cogwVar, bxna bxnaVar, ajhd ajhdVar, aika aikaVar, bbfk bbfkVar, bydb bydbVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, eosc eoscVar, aqbh aqbhVar, fcsu fcsuVar8, fcsu fcsuVar9, AtomicReference atomicReference, fcsu fcsuVar10, Parcel parcel) {
        super(parcel, elgm.RESEND_MESSAGE_ACTION);
        this.d = new ayfc();
        this.A = fcsuVar;
        this.B = fcsuVar3;
        this.f = fcsuVar2;
        this.g = bbdlVar;
        this.h = cogwVar;
        this.i = bxnaVar;
        this.a = ajhdVar;
        this.j = aikaVar;
        this.k = bbfkVar;
        this.l = bydbVar;
        this.m = fcsuVar4;
        this.n = fcsuVar5;
        this.o = fcsuVar6;
        this.b = fcsuVar7;
        this.p = eoscVar;
        this.q = aqbhVar;
        this.r = fcsuVar8;
        this.s = fcsuVar9;
        this.c = atomicReference;
        this.C = fcsuVar10;
    }
}
