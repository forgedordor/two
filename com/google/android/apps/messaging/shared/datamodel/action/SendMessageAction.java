package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Telephony;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.action.SendMessageAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.DeviceData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import defpackage.ains;
import defpackage.ainv;
import defpackage.aipo;
import defpackage.ajhd;
import defpackage.ajjt;
import defpackage.alqm;
import defpackage.alre;
import defpackage.alrj;
import defpackage.alve;
import defpackage.alvx;
import defpackage.anpp;
import defpackage.aqbh;
import defpackage.aqvb;
import defpackage.aqzn;
import defpackage.asbs;
import defpackage.asbu;
import defpackage.asqw;
import defpackage.asrg;
import defpackage.asrh;
import defpackage.asrq;
import defpackage.asrr;
import defpackage.athh;
import defpackage.atjz;
import defpackage.aubq;
import defpackage.aucl;
import defpackage.audu;
import defpackage.auuh;
import defpackage.auvh;
import defpackage.auvw;
import defpackage.avmr;
import defpackage.avos;
import defpackage.axcy;
import defpackage.axtl;
import defpackage.aygx;
import defpackage.ayih;
import defpackage.ayjm;
import defpackage.ayls;
import defpackage.aylx;
import defpackage.aylz;
import defpackage.aymo;
import defpackage.aypy;
import defpackage.ayql;
import defpackage.baxe;
import defpackage.bbdl;
import defpackage.bojh;
import defpackage.botb;
import defpackage.botl;
import defpackage.botm;
import defpackage.bvur;
import defpackage.bxjh;
import defpackage.cbqj;
import defpackage.cbqx;
import defpackage.cczv;
import defpackage.ceag;
import defpackage.ceah;
import defpackage.cgwx;
import defpackage.chfe;
import defpackage.chff;
import defpackage.chfg;
import defpackage.chue;
import defpackage.chuf;
import defpackage.chve;
import defpackage.chvf;
import defpackage.chvp;
import defpackage.chwn;
import defpackage.cicm;
import defpackage.cicq;
import defpackage.cicr;
import defpackage.cjnm;
import defpackage.ckfo;
import defpackage.ckgi;
import defpackage.ckwu;
import defpackage.ckxf;
import defpackage.clll;
import defpackage.cllp;
import defpackage.cmmr;
import defpackage.cmoi;
import defpackage.cmot;
import defpackage.cmoy;
import defpackage.cmpi;
import defpackage.cmqf;
import defpackage.cmqj;
import defpackage.cmxm;
import defpackage.cmxn;
import defpackage.cnqj;
import defpackage.cnqk;
import defpackage.cogw;
import defpackage.cohh;
import defpackage.coie;
import defpackage.coty;
import defpackage.coue;
import defpackage.cous;
import defpackage.coyz;
import defpackage.cpaa;
import defpackage.cpab;
import defpackage.cpac;
import defpackage.cpad;
import defpackage.cpeb;
import defpackage.cqaz;
import defpackage.cqbh;
import defpackage.cqdr;
import defpackage.cqjy;
import defpackage.cqnc;
import defpackage.crny;
import defpackage.crtr;
import defpackage.csbb;
import defpackage.ctdh;
import defpackage.ctdi;
import defpackage.ctdj;
import defpackage.ctdl;
import defpackage.ctdp;
import defpackage.dggw;
import defpackage.dqle;
import defpackage.dzfh;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.eiju;
import defpackage.eijx;
import defpackage.ejvr;
import defpackage.ejwk;
import defpackage.ejwl;
import defpackage.ejxr;
import defpackage.ejxx;
import defpackage.ejyb;
import defpackage.ekcv;
import defpackage.ekfw;
import defpackage.ekgb;
import defpackage.ekoe;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.ekrz;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.elpf;
import defpackage.emaf;
import defpackage.emwt;
import defpackage.emwy;
import defpackage.enxi;
import defpackage.enxt;
import defpackage.enxu;
import defpackage.enxv;
import defpackage.enxw;
import defpackage.eooz;
import defpackage.eosc;
import defpackage.evwl;
import defpackage.evxc;
import defpackage.eyga;
import defpackage.fcsu;
import defpackage.fcyi;
import defpackage.fdae;
import defpackage.fdjz;
import defpackage.febt;
import defpackage.fhaz;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.OptionalInt;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class SendMessageAction extends Action<Void> implements Parcelable, ayjm {
    private final fcsu A;
    private final fcsu B;
    private final eosc C;
    private final ejxr D;
    private final fcsu E;
    private final ejxr F;
    private final ejxr G;
    private final fcsu H;
    private final fcsu I;
    private final fcsu J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final fcsu N;
    private final fcsu O;
    private final fcsu P;
    private final fcsu Q;
    private final fcsu R;
    private final fcsu S;
    private final fcsu T;
    private final ejxr U;
    private final fcsu V;
    private final fcsu W;
    private final fcsu X;
    private final fcsu Y;
    private final fcsu Z;
    public final ejxr a;
    private final fcsu aa;
    private final fcsu ab;
    private final fcsu ac;
    private final fcsu ad;
    private final fcsu ae;
    private final fcsu af;
    private final fcsu ag;
    private final fcsu ah;
    private final fcsu ai;
    private final fcsu aj;
    private final fcsu ak;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    private final Context g;
    private final fcsu h;
    private final ejxr i;
    private final fcsu j;
    private final fcsu k;
    private final cogw l;
    private final fcsu m;
    private final fcsu n;
    private final ejxr o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction");
    public static final Parcelable.Creator<Action<Void>> CREATOR = new aygx();

    /* compiled from: PG */
    public interface a {
        ayql br();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SendMessageAction(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, final fcsu fcsuVar4, final fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, cogw cogwVar, fcsu fcsuVar8, fcsu fcsuVar9, final fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, eosc eoscVar, final fcsu fcsuVar16, fcsu fcsuVar17, final fcsu fcsuVar18, final fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, fcsu fcsuVar28, fcsu fcsuVar29, fcsu fcsuVar30, fcsu fcsuVar31, fcsu fcsuVar32, final fcsu fcsuVar33, fcsu fcsuVar34, fcsu fcsuVar35, fcsu fcsuVar36, fcsu fcsuVar37, fcsu fcsuVar38, fcsu fcsuVar39, fcsu fcsuVar40, fcsu fcsuVar41, fcsu fcsuVar42, fcsu fcsuVar43, fcsu fcsuVar44, fcsu fcsuVar45, fcsu fcsuVar46, fcsu fcsuVar47, fcsu fcsuVar48, fcsu fcsuVar49, Parcel parcel, fcsu fcsuVar50, fcsu fcsuVar51, fcsu fcsuVar52) {
        super(parcel, elgm.SEND_MESSAGE_ACTION);
        this.g = context;
        this.h = fcsuVar;
        this.p = fcsuVar2;
        this.i = ejxx.a(new ejxr() { // from class: aygt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (bbdl) fcsuVar4.b();
            }
        });
        this.a = ejxx.a(new ejxr() { // from class: aygu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ayih) fcsuVar5.b();
            }
        });
        this.j = fcsuVar6;
        this.k = fcsuVar7;
        this.l = cogwVar;
        this.m = fcsuVar8;
        this.n = fcsuVar9;
        this.o = ejxx.a(new ejxr() { // from class: aygv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (crny) fcsuVar10.b();
            }
        });
        this.q = fcsuVar11;
        this.r = fcsuVar12;
        this.s = fcsuVar13;
        this.A = fcsuVar14;
        this.B = fcsuVar15;
        this.C = eoscVar;
        this.D = ejxx.a(new ejxr() { // from class: aygg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (bvur) fcsuVar16.b();
            }
        });
        this.E = fcsuVar17;
        this.F = ejxx.a(new ejxr() { // from class: aygh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (coty) fcsuVar18.b();
            }
        });
        this.G = ejxx.a(new ejxr() { // from class: aygi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (cohh) fcsuVar19.b();
            }
        });
        this.H = fcsuVar20;
        this.I = fcsuVar21;
        this.J = fcsuVar22;
        this.K = fcsuVar3;
        this.L = fcsuVar23;
        this.M = fcsuVar24;
        this.b = fcsuVar25;
        this.N = fcsuVar26;
        this.O = fcsuVar27;
        this.P = fcsuVar28;
        this.Q = fcsuVar29;
        this.R = fcsuVar30;
        this.S = fcsuVar31;
        this.T = fcsuVar32;
        this.U = ejxx.a(new ejxr() { // from class: aygj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ajjt) fcsuVar33.b();
            }
        });
        this.W = fcsuVar34;
        this.V = fcsuVar35;
        this.X = fcsuVar36;
        this.c = fcsuVar37;
        this.d = fcsuVar38;
        this.Y = fcsuVar39;
        this.Z = fcsuVar40;
        this.aa = fcsuVar41;
        this.ab = fcsuVar42;
        this.ac = fcsuVar43;
        this.ad = fcsuVar44;
        this.e = fcsuVar45;
        this.af = fcsuVar47;
        this.ag = fcsuVar48;
        this.ae = fcsuVar46;
        this.ah = fcsuVar49;
        this.ai = fcsuVar50;
        this.aj = fcsuVar51;
        this.ak = fcsuVar52;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final chvf H(MessageCoreData messageCoreData, Uri uri, ekgb ekgbVar, aylx aylxVar) {
        ((coyz) this.N.b()).c(messageCoreData);
        try {
            cous cousVarA = ((coty) this.F.get()).a(messageCoreData, ekgbVar);
            if (messageCoreData == null) {
                throw new NullPointerException("Null messageCoreData");
            }
            coue coueVar = new coue(messageCoreData, cousVarA);
            N(aylxVar, febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_FILE_TRANSFER);
            try {
                chvf chvfVar = (chvf) dqle.a(((cohh) this.G.get()).b().c(coueVar));
                if (chvfVar.c() != 0 && chvfVar.c() != -1) {
                    emwt emwtVar = (emwt) emwy.a.createBuilder();
                    emwtVar.copyOnWrite();
                    emwy emwyVar = (emwy) emwtVar.instance;
                    emwyVar.e = 0;
                    emwyVar.b |= 1;
                    ((coyz) this.N.b()).a(messageCoreData, (emwy) emwtVar.build(), Optional.empty());
                }
                return chvfVar;
            } catch (InterruptedException | ExecutionException e) {
                ekrw ekrwVarI = f.i();
                ekrwVarI.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarI;
                ekrdVar.X(cqnc.f, messageCoreData.F());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "startFileTransfer", 1566, "SendMessageAction.java")).q("Cannot start RCS FT, failed to get active transport.");
                emwt emwtVar2 = (emwt) emwy.a.createBuilder();
                emwtVar2.copyOnWrite();
                emwy emwyVar2 = (emwy) emwtVar2.instance;
                emwyVar2.e = 16;
                emwyVar2.b |= 1;
                ((coyz) this.N.b()).a(messageCoreData, (emwy) emwtVar2.build(), Optional.empty());
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                throw new IllegalStateException("Failed to get active transport.", e);
            }
        } catch (IOException | IllegalArgumentException e2) {
            ekrw ekrwVarI2 = f.i();
            ekrwVarI2.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar2 = (ekrd) ekrwVarI2;
            ekrdVar2.X(cqnc.f, messageCoreData.F());
            ((ekrd) ((ekrd) ekrdVar2.g(e2)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "startFileTransfer", 1515, "SendMessageAction.java")).q("Unable to prepare file for uploading to content server.");
            emwt emwtVar3 = (emwt) emwy.a.createBuilder();
            emwtVar3.copyOnWrite();
            emwy emwyVar3 = (emwy) emwtVar3.instance;
            emwyVar3.e = 15;
            emwyVar3.b |= 1;
            int i = true != (e2 instanceof IllegalArgumentException) ? 3 : 2;
            emwtVar3.copyOnWrite();
            emwy emwyVar4 = (emwy) emwtVar3.instance;
            emwyVar4.d = Integer.valueOf(i - 1);
            emwyVar4.c = 8;
            ((coyz) this.N.b()).a(messageCoreData, (emwy) emwtVar3.build(), Optional.empty());
            chve chveVarJ = chvf.j(3, 10001);
            chue chueVar = (chue) chveVarJ;
            chueVar.c = uri;
            chveVarJ.b(1);
            enxt enxtVar = (enxt) enxu.a.createBuilder();
            enxv enxvVar = (enxv) enxw.a.createBuilder();
            enxvVar.copyOnWrite();
            enxw enxwVar = (enxw) enxvVar.instance;
            enxwVar.e = 1;
            enxwVar.b |= 4;
            enxi enxiVar = enxi.CHAT_API_UPLOAD_START_FAILED;
            enxvVar.copyOnWrite();
            enxw enxwVar2 = (enxw) enxvVar.instance;
            enxwVar2.f = enxiVar.D;
            enxwVar2.b = 8 | enxwVar2.b;
            enxw enxwVar3 = (enxw) enxvVar.build();
            enxtVar.copyOnWrite();
            enxu enxuVar = (enxu) enxtVar.instance;
            enxwVar3.getClass();
            enxuVar.c = enxwVar3;
            enxuVar.b |= 1;
            chueVar.d = (enxu) enxtVar.build();
            return chveVarJ.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final chvf I(MessageCoreData messageCoreData) {
        try {
            return chvf.i;
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException("Error during starting message processing.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgb J(ekgb ekgbVar) {
        Stream map = Collection.EL.stream(ekgbVar).map(new Function() { // from class: aygn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Parcelable.Creator<Action<Void>> creator = SendMessageAction.CREATOR;
                cczv cczvVar = alvx.a;
                return ejwk.b(((alqm) obj).k(((Boolean) new alve().get()).booleanValue()));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        return (ekgb) map.collect(ekcv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Optional K(Uri uri, int i) {
        fcsu fcsuVar = this.A;
        if (((cqjy) fcsuVar.b()).p) {
            ekrw ekrwVarJ = f.j();
            ekrwVarJ.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "getRcsPreconditionsError", 1222, "SendMessageAction.java")).q("Emulate RCS send failure for debugging");
            return Optional.of(chwn.b(true, uri));
        }
        if (((cqjy) fcsuVar.b()).q) {
            ekrw ekrwVarJ2 = f.j();
            ekrwVarJ2.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "getRcsPreconditionsError", 1228, "SendMessageAction.java")).q("Emulate RCS send permanent failure for debugging");
            return Optional.of(chwn.b(false, uri));
        }
        int iA = ((crny) this.o.get()).h(i).a();
        if (((dggw) this.p.b()).w(iA)) {
            return Optional.empty();
        }
        ekrw ekrwVarI = f.i();
        ekrwVarI.X(eksq.a, "BugleDataModel");
        ekrd ekrdVar = (ekrd) ekrwVarI;
        ekrdVar.X(cqnc.w, Integer.valueOf(iA));
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "getRcsPreconditionsError", 1238, "SendMessageAction.java")).q("Cannot send RCS on non-RCS.");
        chve chveVarJ = chvf.j(2, 10002);
        chue chueVar = (chue) chveVarJ;
        chueVar.c = uri;
        chveVarJ.b(4);
        enxt enxtVar = (enxt) enxu.a.createBuilder();
        enxv enxvVar = (enxv) enxw.a.createBuilder();
        enxvVar.copyOnWrite();
        enxw enxwVar = (enxw) enxvVar.instance;
        enxwVar.e = 1;
        enxwVar.b = 4 | enxwVar.b;
        enxi enxiVar = enxi.CHAT_API_NO_RCS_SUBSCRIPTION;
        enxvVar.copyOnWrite();
        enxw enxwVar2 = (enxw) enxvVar.instance;
        enxwVar2.f = enxiVar.D;
        enxwVar2.b |= 8;
        enxw enxwVar3 = (enxw) enxvVar.build();
        enxtVar.copyOnWrite();
        enxu enxuVar = (enxu) enxtVar.instance;
        enxwVar3.getClass();
        enxuVar.c = enxwVar3;
        enxuVar.b |= 1;
        chueVar.d = (enxu) enxtVar.build();
        return Optional.of(chveVarJ.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String L(ConversationIdType conversationIdType) {
        botb botbVarE = botm.e();
        botbVarE.A("getRcsConferenceUriForConversation");
        botbVarE.c(botm.c.ab);
        botl botlVar = new botl();
        botlVar.r(conversationIdType);
        botbVarE.h(botlVar);
        return ((bojh) botbVarE.b().m()).ad();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void M(final MessageCoreData messageCoreData, eiju eijuVar, SettableFuture settableFuture) {
        eieu eieuVarK = eiiy.k("SendMessageAction::saveForEarlySend");
        try {
            ekrw ekrwVarH = f.h();
            ekrwVarH.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "saveForEarlySend", 1783, "SendMessageAction.java")).q("Starting save for early send");
            if (eijuVar == null) {
                eijuVar = eijx.e(null);
            }
            eooz eoozVar = new eooz() { // from class: aygl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    final SendMessageAction sendMessageAction = this.a;
                    final MessageCoreData messageCoreData2 = messageCoreData;
                    return kol.a(new koi() { // from class: aygf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.koi
                        public final Object a(final kog kogVar) {
                            SendMessageAction sendMessageAction2 = sendMessageAction;
                            axrj axrjVar = (axrj) sendMessageAction2.d.b();
                            aymo aymoVar = sendMessageAction2.v;
                            axrjVar.d(new axqf(sendMessageAction2, messageCoreData2, (DeviceData) aymoVar.h("secondary_device"), (MessageUsageStatisticsData) aymoVar.h("message_usage_stats_data"), elny.b(aymoVar.a("message_source")), aymoVar.d("sent_realtime"), aymoVar.b("sub_id", -1), aymoVar.b("locked_default_sms_sub_id", -1), aymoVar.z("update_draft", true), aymoVar.l("archive"), aymoVar.z("should_refresh_notification", false), aymoVar.y("from_notification"), aymoVar.y("is_rbm_conversation"), aymoVar.y("is_early_send"), aymoVar.y("ui_has_been_notified"), new axrf() { // from class: aygo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.axrf
                                public final void a() {
                                    kogVar.b(null);
                                }
                            }));
                            return "Start save future";
                        }
                    });
                }
            };
            eosc eoscVar = this.C;
            eiju eijuVarI = eijuVar.i(eoozVar, eoscVar);
            if (!((asbu) this.ai.b()).a() || settableFuture == null) {
                ((cmoi) this.Y.b()).d(messageCoreData.F(), eijuVarI);
            } else {
                settableFuture.o(eijuVarI);
            }
            auvh.h(eijuVarI);
            auvh.h(eijuVarI.h(new ejvr() { // from class: aygm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    Void r3 = (Void) obj;
                    ((ckfo) this.a.c.b()).d(messageCoreData);
                    return r3;
                }
            }, eoscVar));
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void N(aylx aylxVar, febt febtVar) {
        ayls aylsVar = (ayls) aylxVar;
        aylsVar.c = febtVar;
        aylsVar.d = evxc.c(this.l.f().toEpochMilli());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean O(MessageCoreData messageCoreData) {
        return ((Boolean) cgwx.a.e()).booleanValue() && messageCoreData.R() != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Uri l(MessageCoreData messageCoreData, ekgb ekgbVar) {
        aymo aymoVar = this.v;
        int iB = aymoVar.b("sub_id", -1);
        String strL = aymoVar.l("sub_phone_number");
        long jO = messageCoreData.o();
        ((cmqf) this.B.b()).i(jO);
        int iD = messageCoreData.d();
        ConversationIdType conversationIdTypeA = messageCoreData.A();
        cnqj cnqjVarA = ((Boolean) avos.a.e()).booleanValue() ? ((avmr) this.P.b()).a(conversationIdTypeA) : ((bxjh) this.K.b()).a(conversationIdTypeA);
        if (iD == 1 || iD == 2) {
            cmqj cmqjVar = (cmqj) this.j.b();
            Context context = this.g;
            return cmqjVar.W(context, J(ekgbVar), messageCoreData, ((ceag) this.k.b()).a(context, messageCoreData, iB), cnqk.a(cnqjVarA), iB, strL, jO);
        }
        if (iD != 0 || !O(messageCoreData)) {
            return m(messageCoreData, ((ceag) this.k.b()).a(this.g, messageCoreData, iB), ekgbVar, cnqk.a(cnqjVarA), iB);
        }
        ejwl.n(ekgbVar.size() == 1, "Expected 1 recipient, got %s", ekgbVar.size());
        cmqj cmqjVar2 = (cmqj) this.j.b();
        Context context2 = this.g;
        Uri uri = Telephony.Sms.CONTENT_URI;
        alqm alqmVar = (alqm) ekgbVar.get(0);
        cczv cczvVar = alvx.a;
        String strK = alqmVar.k(((Boolean) new alve().get()).booleanValue());
        String strB = ((Boolean) cgwx.b.e()).booleanValue() ? ejwk.b(messageCoreData.as()) : messageCoreData.aE();
        long epochMilli = messageCoreData.ad().toEpochMilli();
        messageCoreData.aI();
        return cmqjVar2.ak(context2, uri, iB, strK, strB, epochMilli, -1, 2, cnqjVarA, messageCoreData.ae());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final Uri m(MessageCoreData messageCoreData, ceah ceahVar, ekgb ekgbVar, long j, int i) {
        Uri uriB;
        eieu eieuVarK = eiiy.k("SendMessageAction::updateMessageUri");
        try {
            if (((bvur) this.D.get()).l()) {
                try {
                    uriB = (Uri) dqle.a(((chvp) this.q.b()).h(messageCoreData, ceahVar, ekgbVar, j, L(messageCoreData.A()), i));
                } catch (InterruptedException | ExecutionException e) {
                    ekrw ekrwVarI = f.i();
                    ekrwVarI.X(eksq.a, "BugleDataModel");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "updateMessageUriInSpan", (char) 1432, "SendMessageAction.java")).q("Exception when inserting sending RCS message in telephony");
                    uriB = null;
                }
            } else {
                uriB = ((chvp) this.q.b()).b(messageCoreData, ceahVar, J(ekgbVar), j, L(messageCoreData.A()), i);
            }
            if (uriB != null) {
                ekrw ekrwVarG = f.g();
                ekrwVarG.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarG;
                ekrdVar.X(cqnc.b, messageCoreData.C());
                ekrdVar.X(cqnc.ab, uriB);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "updateMessageUriInSpan", 1452, "SendMessageAction.java")).q("Updated message with new URI.");
            }
            eieuVarK.close();
            return uriB;
        } finally {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v48, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0855 A[Catch: all -> 0x0a1d, TryCatch #20 {all -> 0x0a1d, blocks: (B:244:0x0797, B:247:0x07a7, B:249:0x07ad, B:251:0x07b3, B:253:0x07bf, B:254:0x07cb, B:256:0x07d1, B:258:0x07ed, B:260:0x07f3, B:261:0x07f5, B:263:0x07f9, B:265:0x0802, B:266:0x0804, B:269:0x0827, B:273:0x084d, B:275:0x0855, B:276:0x0858, B:257:0x07dd, B:272:0x0836), top: B:383:0x0797 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0898 A[Catch: InterruptedException -> 0x0a37, InterruptedException | ExecutionException -> 0x0a39, TRY_LEAVE, TryCatch #22 {InterruptedException | ExecutionException -> 0x0a39, blocks: (B:224:0x0738, B:278:0x0861, B:280:0x0898, B:300:0x09b2, B:312:0x09ca, B:315:0x09d4, B:316:0x09f6, B:317:0x0a13, B:310:0x09c8, B:309:0x09c5, B:336:0x0a33, B:337:0x0a36), top: B:392:0x0738 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x09d2  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0a33 A[Catch: InterruptedException -> 0x0a37, InterruptedException | ExecutionException -> 0x0a39, TRY_ENTER, TryCatch #22 {InterruptedException | ExecutionException -> 0x0a39, blocks: (B:224:0x0738, B:278:0x0861, B:280:0x0898, B:300:0x09b2, B:312:0x09ca, B:315:0x09d4, B:316:0x09f6, B:317:0x0a13, B:310:0x09c8, B:309:0x09c5, B:336:0x0a33, B:337:0x0a36), top: B:392:0x0738 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final chvf n(MessageCoreData messageCoreData, Uri uri, final int i, ekgb ekgbVar, boolean z, boolean z2, aylx aylxVar) throws Throwable {
        boolean z3;
        Optional optionalOf;
        String str;
        Optional optional;
        String str2;
        aucl auclVarC;
        SettableFuture settableFuture;
        Throwable th;
        String str3;
        SettableFuture settableFuture2;
        String str4;
        eiju eijuVarA;
        chvf chvfVarA;
        Uri uriM;
        Object objK;
        long jA;
        String str5;
        MessageCoreData messageCoreData2;
        Uri uri2;
        ekgb ekgbVar2;
        chvf chvfVar;
        eieu eieuVarK;
        final SendMessageAction sendMessageAction = this;
        final MessageCoreData messageCoreData3 = messageCoreData;
        ((ajhd) sendMessageAction.m.b()).E(messageCoreData3);
        if (messageCoreData3.cO()) {
            final ckxf ckxfVar = (ckxf) sendMessageAction.J.b();
            if (((Boolean) ckwu.a.e()).booleanValue()) {
                ckxfVar.k(new Supplier() { // from class: ckxe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        embt embtVar = (embt) embu.a.createBuilder();
                        embx embxVarA = ckxfVar.a.a(i);
                        embtVar.copyOnWrite();
                        embu embuVar = (embu) embtVar.instance;
                        embxVarA.getClass();
                        embuVar.c = embxVarA;
                        embuVar.b |= 1;
                        return (embu) embtVar.build();
                    }
                });
            }
        }
        if (messageCoreData3.di()) {
            dggw dggwVar = (dggw) sendMessageAction.p.b();
            SelfIdentityId selfIdentityIdV = messageCoreData3.v();
            ejxr ejxrVar = sendMessageAction.i;
            axcy axcyVarE = ((bbdl) ejxrVar.get()).e(selfIdentityIdV);
            if (axcyVarE == null) {
                axcyVarE = ((bbdl) ejxrVar.get()).b();
            }
            if (dggwVar.w(axcyVarE != null ? axcyVarE.e() : -1) && ((messageCoreData3.n() == -1 && !((atjz) sendMessageAction.aa.b()).r(messageCoreData3.C())) || !messageCoreData3.co())) {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        Uri uriL = (uri == null && (z3 || O(messageCoreData3))) ? sendMessageAction.l(messageCoreData3, ekgbVar) : uri;
        chvf chvfVar2 = null;
        if (((aqbh) sendMessageAction.W.b()).a() && messageCoreData3.da()) {
            if (ekgbVar.size() != 1) {
                ekrw ekrwVarJ = f.j();
                ekrwVarJ.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.b, messageCoreData3.C());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendSatelliteMessage", 1737, "SendMessageAction.java")).r("Unsupported number of remote identities for satellite message. Size: %s", ekgbVar.size());
                return chvf.j(5, 0).a();
            }
            ekrw ekrwVarH = f.h();
            ekrwVarH.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar2 = (ekrd) ekrwVarH;
            ekrdVar2.X(cqnc.b, messageCoreData3.C());
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendSatelliteMessage", 1748, "SendMessageAction.java")).q("Calling satellite api sender");
            try {
                eieuVarK = eiiy.k("SendMessageAction::sendSatelliteMessage::blockOnSatelliteApiSender");
                try {
                    cllp cllpVar = (cllp) sendMessageAction.V.b();
                    alqm alqmVar = (alqm) ekgbVar.get(0);
                    alqmVar.getClass();
                    messageCoreData3.getClass();
                    chvfVar = (chvf) dqle.a(auvw.c(cllpVar.b, fcyi.a, fdjz.a, new clll(cllpVar, alqmVar, messageCoreData3, null)));
                } catch (Throwable th2) {
                    try {
                        eieuVarK.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (InterruptedException e) {
                e = e;
            } catch (ExecutionException e2) {
                e = e2;
            }
            try {
                eieuVarK.close();
            } catch (InterruptedException | ExecutionException e3) {
                e = e3;
                chvfVar2 = chvfVar;
                ekrw ekrwVarI = f.i();
                ekrwVarI.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarI).g(e);
                ekrdVar3.X(cqnc.b, messageCoreData3.C());
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendSatelliteMessage", 1760, "SendMessageAction.java")).q("Error while calling satellite api sender");
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                auvh.d(e);
                chvfVar = chvfVar2;
                ekrw ekrwVarH2 = f.h();
                ekrwVarH2.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar4 = (ekrd) ekrwVarH2;
                ekrdVar4.X(cqnc.b, messageCoreData3.C());
                ekrd ekrdVar5 = (ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendSatelliteMessage", 1769, "SendMessageAction.java");
                chvfVar.getClass();
                ekrdVar5.r("satellite api sender call complete. Status: %s", chvfVar.c());
                if (uriL == null) {
                }
                return chvfVar.k(uriL);
            }
            ekrw ekrwVarH22 = f.h();
            ekrwVarH22.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar42 = (ekrd) ekrwVarH22;
            ekrdVar42.X(cqnc.b, messageCoreData3.C());
            ekrd ekrdVar52 = (ekrd) ekrdVar42.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendSatelliteMessage", 1769, "SendMessageAction.java");
            chvfVar.getClass();
            ekrdVar52.r("satellite api sender call complete. Status: %s", chvfVar.c());
            if (uriL == null) {
                uriL = sendMessageAction.l(messageCoreData3, ekgbVar);
            }
            return chvfVar.k(uriL);
        }
        if (z3) {
            return sendMessageAction.H(messageCoreData3, uriL, ekgbVar, aylxVar);
        }
        if (messageCoreData3.dg()) {
            cqaz.l(uriL);
            if (uriL == null) {
                ekrw ekrwVarI2 = f.i();
                ekrwVarI2.X(eksq.a, "BugleDataModel");
                ((ekrd) ((ekrd) ekrwVarI2).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "send", 824, "SendMessageAction.java")).q("Cannot send SMS with null message URI.");
                return null;
            }
            alre alreVar = (alre) sendMessageAction.X.b();
            aymo aymoVar = sendMessageAction.v;
            alqm alqmVarA = alreVar.a((evwl) aymoVar.h("remote_messaging_identity"));
            String strL = aymoVar.l("sms_service_center");
            if (messageCoreData3 == null) {
                throw new NullPointerException("Null messageCoreData");
            }
            ctdj ctdjVar = new ctdj(messageCoreData, uriL, i, alqmVarA, strL);
            sendMessageAction.N(aylxVar, febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_TELEPHONY_MANAGER_SMS);
            try {
                return (chvf) dqle.a(((ctdp) sendMessageAction.S.b()).b(ctdjVar));
            } catch (InterruptedException | ExecutionException e4) {
                ekrw ekrwVarI3 = f.i();
                ekrwVarI3.X(eksq.a, "BugleDataModel");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e4)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "send", (char) 853, "SendMessageAction.java")).q("Error during send SMS operation with SmsSender");
                if (e4 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                auvh.d(e4);
            }
        } else {
            Uri uri3 = uriL;
            if (!messageCoreData3.cO()) {
                if (messageCoreData3.cw()) {
                    sendMessageAction.N(aylxVar, febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_CLOUD_SYNC_SENDER);
                    auuh auuhVar = (auuh) sendMessageAction.I.b();
                    Context context = sendMessageAction.g;
                    MessageIdType messageIdTypeC = messageCoreData3.C();
                    String strAs = messageCoreData3.as();
                    strAs.getClass();
                    return auuhVar.a(context, i, messageIdTypeC, ekgbVar, strAs);
                }
                if (!messageCoreData3.cX()) {
                    if (!messageCoreData3.cA() || !((Boolean) cpaa.a.e()).booleanValue()) {
                        return null;
                    }
                    cpac cpacVar = (cpac) (cpac.class.equals(cpac.class) ? (cpad) cpac.class.cast(((cpab) sendMessageAction.E.b()).a.a) : null);
                    if (cpacVar == null) {
                        return null;
                    }
                    try {
                        return chvf.i;
                    } catch (ExecutionException unused) {
                        return null;
                    }
                }
                if (z2) {
                    Collection.EL.stream(ekgbVar).findFirst().ifPresent(new Consumer() { // from class: aygs
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            final ConversationIdType conversationIdTypeA = messageCoreData3.A();
                            final aspz aspzVar = (aspz) this.a.b.b();
                            cczv cczvVar = alvx.a;
                            final String strB = ejwk.b(((alqm) obj).p(((Boolean) new alve().get()).booleanValue()));
                            eijx.f(new Runnable() { // from class: aspw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String[] strArr = bmmf.a;
                                    bmmc bmmcVar = new bmmc();
                                    bmmcVar.ap("logBusinessConversationResponseIfApplicable");
                                    bmmcVar.c(aslb.REPLIED_BY_USER);
                                    final ConversationIdType conversationIdType = conversationIdTypeA;
                                    bmmcVar.af(new bmmd((bmme) new Function() { // from class: aspv
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            bmme bmmeVar = (bmme) obj2;
                                            aslb aslbVar = aslb.CREATED;
                                            int iA = aslbVar == null ? 0 : aslbVar.a();
                                            ConversationIdType conversationIdType2 = conversationIdType;
                                            bmmeVar.ap(new dqty("business_conversations_metadata.chatbot_directory_conversation_state", 1, Integer.valueOf(iA)));
                                            bmmeVar.b(conversationIdType2);
                                            return bmmeVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }.apply(new bmme())));
                                    if (bmmcVar.b().e() > 0) {
                                        aspzVar.k(5, strB);
                                    }
                                }
                            }, aspzVar.c).k(auvh.b(), eoqg.a);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                if (crtr.a()) {
                    ((csbb) sendMessageAction.aj.b()).d(messageCoreData3.F(), messageCoreData3.A());
                }
                ConversationIdType conversationIdTypeA = messageCoreData3.A();
                if (ekgbVar.isEmpty()) {
                    ekrw ekrwVarJ2 = f.j();
                    ekrwVarJ2.X(eksq.a, "BugleDataModel");
                    ekrd ekrdVar6 = (ekrd) ekrwVarJ2;
                    ekrdVar6.X(cqnc.s, conversationIdTypeA);
                    ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "getRecipientsDescriptor", 1467, "SendMessageAction.java")).q("No messaging identities in conversation");
                    optionalOf = Optional.empty();
                } else if (z) {
                    optionalOf = Optional.of(((asrh) sendMessageAction.L.b()).a(conversationIdTypeA, ekgbVar));
                } else {
                    Optional optionalE = ((alqm) ekgbVar.get(0)).e();
                    if (optionalE.isEmpty()) {
                        ekrw ekrwVarJ3 = f.j();
                        ekrwVarJ3.X(eksq.a, "BugleDataModel");
                        ekrd ekrdVar7 = (ekrd) ekrwVarJ3;
                        ekrdVar7.X(cqnc.s, conversationIdTypeA);
                        ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "getRecipientsDescriptor", 1487, "SendMessageAction.java")).q("RCS messaging identity missing in one to one conversation");
                        optionalOf = Optional.empty();
                    } else {
                        optionalOf = Optional.of(new asrg((aubq) optionalE.get()));
                    }
                }
                Optional optional2 = optionalOf;
                if (optional2.isEmpty()) {
                    ekrw ekrwVarJ4 = f.j();
                    ekrwVarJ4.X(eksq.a, "BugleDataModel");
                    ekrd ekrdVar8 = (ekrd) ekrwVarJ4;
                    ekrdVar8.X(cqnc.f, messageCoreData3.F());
                    ((ekrd) ekrdVar8.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendWithChatApi", 992, "SendMessageAction.java")).q("Invalid messaging identity. Recipient descriptor is empty.");
                    chve chveVarJ = chvf.j(1, 10005);
                    chue chueVar = (chue) chveVarJ;
                    chueVar.c = uri3;
                    chveVarJ.b(1);
                    enxt enxtVar = (enxt) enxu.a.createBuilder();
                    enxv enxvVar = (enxv) enxw.a.createBuilder();
                    enxvVar.copyOnWrite();
                    enxw enxwVar = (enxw) enxvVar.instance;
                    enxwVar.e = 1;
                    enxwVar.b |= 4;
                    enxi enxiVar = enxi.CHAT_API_INVALID_REMOTE_PARTICIPANT;
                    enxvVar.copyOnWrite();
                    enxw enxwVar2 = (enxw) enxvVar.instance;
                    enxwVar2.f = enxiVar.D;
                    enxwVar2.b |= 8;
                    enxw enxwVar3 = (enxw) enxvVar.build();
                    enxtVar.copyOnWrite();
                    enxu enxuVar = (enxu) enxtVar.instance;
                    enxwVar3.getClass();
                    enxuVar.c = enxwVar3;
                    enxuVar.b |= 1;
                    chueVar.d = (enxu) enxtVar.build();
                    objK = chveVarJ.a();
                } else {
                    Optional optionalK = sendMessageAction.K(uri3, i);
                    if (optionalK.isPresent()) {
                        if (sendMessageAction.v.y("is_early_send")) {
                            sendMessageAction.M(messageCoreData3, null, null);
                        }
                        objK = optionalK.get();
                    } else {
                        if (!messageCoreData3.cl() || messageCoreData3.cE()) {
                            str = "is_early_send";
                            optional = optional2;
                            str2 = "sendWithChatApi";
                            auclVarC = null;
                        } else {
                            ekrg ekrgVar = f;
                            ekrw ekrwVarE = ekrgVar.e();
                            ekrz ekrzVar = eksq.a;
                            ekrwVarE.X(ekrzVar, "BugleDataModel");
                            ekrd ekrdVar9 = (ekrd) ekrwVarE;
                            ekrdVar9.X(cqnc.b, messageCoreData3.C());
                            ((ekrd) ekrdVar9.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendWithChatApi", 1028, "SendMessageAction.java")).q("Sending file transfer message.");
                            MessageIdType messageIdTypeD = messageCoreData3.D();
                            if (messageIdTypeD.c()) {
                                messageIdTypeD = messageCoreData3.C();
                            }
                            atjz atjzVar = (atjz) sendMessageAction.aa.b();
                            MessagePartCoreData messagePartCoreDataH = messageCoreData3.H();
                            messagePartCoreDataH.getClass();
                            athh athhVarZ = messagePartCoreDataH.z();
                            if (athhVarZ != null) {
                                aucl auclVarB = atjzVar.b(athhVarZ);
                                if (auclVarB == null) {
                                    objK = I(messageCoreData);
                                } else {
                                    auclVarC = auclVarB;
                                    if (((aqzn) sendMessageAction.ak.b()).a()) {
                                        optional = optional2;
                                        if (((cmoi) sendMessageAction.Y.b()).c(messageCoreData3.F()) != null) {
                                            ekrw ekrwVarG = ekrgVar.g();
                                            ekrwVarG.X(eksq.a, "BugleDataModel");
                                            ekrd ekrdVar10 = (ekrd) ekrwVarG;
                                            ekrdVar10.X(cqnc.b, messageCoreData3.C());
                                            ((ekrd) ekrdVar10.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendWithChatApi", 1047, "SendMessageAction.java")).q("Early send is enabled for one attached file, skipping encryption status check.");
                                            str5 = "sendWithChatApi";
                                            str = "is_early_send";
                                        }
                                        if (auclVarC != null) {
                                            ckfo ckfoVar = (ckfo) sendMessageAction.c.b();
                                            if (ckfoVar.e(messageCoreData3) && messageCoreData3.cY() && ((anpp) ckfoVar.d.b()).d()) {
                                                if (ckfoVar.f.a()) {
                                                    ((ckgi) ckfoVar.b.b()).c(messageCoreData3.C(), ckfoVar.c.f(), ckfoVar.c(messageCoreData3.A()));
                                                } else {
                                                    ((ckgi) ckfoVar.b.b()).a(messageCoreData3.C(), ckfoVar.c.f());
                                                }
                                            }
                                        }
                                        ekrw ekrwVarE2 = ekrgVar.e();
                                        ekrwVarE2.X(eksq.a, "BugleDataModel");
                                        ekrd ekrdVar11 = (ekrd) ekrwVarE2;
                                        ekrdVar11.X(cqnc.b, messageCoreData3.C());
                                        str2 = str5;
                                        ((ekrd) ekrdVar11.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", str2, 1085, "SendMessageAction.java")).t("File already uploaded and valid. OriginalMessageId: %s", messageIdTypeD);
                                    } else {
                                        optional = optional2;
                                    }
                                    MessageCoreData messageCoreDataW = ((baxe) sendMessageAction.ab.b()).w(messageCoreData3.C());
                                    messageCoreDataW.getClass();
                                    str = "is_early_send";
                                    str5 = "sendWithChatApi";
                                    if (messageCoreData3.cB() != messageCoreDataW.cB()) {
                                        ekrw ekrwVarJ5 = ekrgVar.j();
                                        ekrwVarJ5.X(ekrzVar, "BugleDataModel");
                                        ekrd ekrdVar12 = (ekrd) ekrwVarJ5;
                                        ekrdVar12.X(coie.j, athhVarZ);
                                        ((ekrd) ekrdVar12.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "verifyMessageEncryptionStatusUnchanged", 1858, "SendMessageAction.java")).q("Message encryption status changed. Invalid existing processing information.");
                                        ((ains) sendMessageAction.ac.b()).c("Bugle.Rcs.Files.Transfer.Outgoing.MessageEncryptionChangedAfterFileProcessing.Count");
                                    } else {
                                        if (((aqvb) sendMessageAction.ad.b()).a() && messageCoreDataW.cB() && !messageCoreData3.Q().equals(messageCoreDataW.Q())) {
                                            ekrw ekrwVarJ6 = ekrgVar.j();
                                            ekrwVarJ6.X(ekrzVar, "BugleDataModel");
                                            ekrd ekrdVar13 = (ekrd) ekrwVarJ6;
                                            ekrdVar13.X(coie.j, athhVarZ);
                                            ((ekrd) ekrdVar13.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "verifyMessageEncryptionStatusUnchanged", 1872, "SendMessageAction.java")).q("Message encryption protocol changed. Invalid existing processing information.");
                                            ((ains) sendMessageAction.ac.b()).c("Bugle.Rcs.Files.Transfer.Outgoing.MessageEncryptionChangedAfterFileProcessing.Count");
                                        }
                                        if (auclVarC != null) {
                                        }
                                        ekrw ekrwVarE22 = ekrgVar.e();
                                        ekrwVarE22.X(eksq.a, "BugleDataModel");
                                        ekrd ekrdVar112 = (ekrd) ekrwVarE22;
                                        ekrdVar112.X(cqnc.b, messageCoreData3.C());
                                        str2 = str5;
                                        ((ekrd) ekrdVar112.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", str2, 1085, "SendMessageAction.java")).t("File already uploaded and valid. OriginalMessageId: %s", messageIdTypeD);
                                    }
                                    try {
                                    } catch (InterruptedException | ExecutionException e5) {
                                        ekrw ekrwVarJ7 = f.j();
                                        ekrwVarJ7.X(eksq.a, "BugleDataModel");
                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ7).g(e5)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "cancelProcessingPipeline", (char) 1199, "SendMessageAction.java")).q("Error during cancelling message processing.");
                                    }
                                    objK = sendMessageAction.I(messageCoreDataW);
                                }
                            } else {
                                str5 = "sendWithChatApi";
                                str = "is_early_send";
                                optional = optional2;
                                if (atjzVar.r(messageIdTypeD)) {
                                    auclVarC = atjzVar.c(messageIdTypeD);
                                    if (auclVarC != null) {
                                    }
                                    ekrw ekrwVarE222 = ekrgVar.e();
                                    ekrwVarE222.X(eksq.a, "BugleDataModel");
                                    ekrd ekrdVar1122 = (ekrd) ekrwVarE222;
                                    ekrdVar1122.X(cqnc.b, messageCoreData3.C());
                                    str2 = str5;
                                    ((ekrd) ekrdVar1122.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", str2, 1085, "SendMessageAction.java")).t("File already uploaded and valid. OriginalMessageId: %s", messageIdTypeD);
                                } else {
                                    objK = sendMessageAction.H(messageCoreData3, uri3, ekgbVar, aylxVar);
                                }
                            }
                        }
                        try {
                            sendMessageAction.N(aylxVar, febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_CHATAPI);
                            try {
                                eieu eieuVarK2 = eiiy.k("SendMessageAction::sendWithChatApi::sendChatMessage");
                                try {
                                    String strAz = messageCoreData3.az();
                                    chfg chffVar = strAz != null ? new chff(strAz) : null;
                                    if (messageCoreData3.cp()) {
                                        cjnm cjnmVarS = messageCoreData3.S();
                                        ejyb.e(cjnmVarS);
                                        chffVar = new chfe(cjnmVarS);
                                    }
                                    try {
                                        try {
                                            if (((asbu) sendMessageAction.ai.b()).a()) {
                                                str3 = str;
                                                if (sendMessageAction.v.y(str3)) {
                                                    SettableFuture settableFutureCreate = SettableFuture.create();
                                                    try {
                                                        ((cmoi) sendMessageAction.Y.b()).d(messageCoreData3.F(), settableFutureCreate);
                                                        settableFuture2 = settableFutureCreate;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        settableFuture = settableFutureCreate;
                                                        try {
                                                            try {
                                                                eieuVarK2.close();
                                                                throw th;
                                                            } catch (Throwable th5) {
                                                                th.addSuppressed(th5);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            if (settableFuture != null) {
                                                                settableFuture.setException(th);
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                if (((asbs) sendMessageAction.ae.b()).a() || chffVar == null || messageCoreData3.cr() || messageCoreData3.cl()) {
                                                    str4 = str2;
                                                    eijuVarA = ((cmpi) sendMessageAction.H.b()).a(messageCoreData3, (asrg) optional.get(), Optional.ofNullable(auclVarC));
                                                } else {
                                                    asrg asrgVar = (asrg) optional.orElseThrow();
                                                    final fhaz fhazVarAJ = messageCoreData3.aJ();
                                                    if (fhazVarAJ == null) {
                                                        fhazVarAJ = cqdr.a();
                                                    }
                                                    cbqx cbqxVar = asrgVar.d() ? new cbqx(asrgVar.b().c) : ((cbqj) sendMessageAction.ag.b()).c(messageCoreData3.A());
                                                    eyga eygaVarAc = messageCoreData3.ac();
                                                    if (eygaVarAc == null) {
                                                        eygaVarAc = eyga.a;
                                                    }
                                                    if ((chffVar instanceof chfe) && (eygaVarAc = ((chfe) chffVar).a.d) == null) {
                                                        eygaVarAc = eyga.a;
                                                    }
                                                    asrr asrrVar = (asrr) sendMessageAction.ah.b();
                                                    asrgVar.getClass();
                                                    try {
                                                        eiju eijuVarC = auvw.c(asrrVar.b, fcyi.a, fdjz.a, new asrq(asrrVar, asrgVar, null));
                                                        messageCoreData3 = messageCoreData;
                                                        final chfg chfgVar = chffVar;
                                                        final cbqx cbqxVar2 = cbqxVar;
                                                        final eyga eygaVar = eygaVarAc;
                                                        str4 = str2;
                                                        sendMessageAction = this;
                                                        eijuVarA = eijuVarC.i(new eooz() { // from class: aygr
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj) {
                                                                chbs chbsVar = (chbs) obj;
                                                                cher cherVar = (cher) this.a.e.b();
                                                                MessageCoreData messageCoreData4 = messageCoreData3;
                                                                chfi chfiVar = new chfi(messageCoreData4.F().f());
                                                                awjl awjlVar = chbsVar.a;
                                                                awpx awpxVar = chbsVar.b;
                                                                axcm axcmVarX = messageCoreData4.x();
                                                                cbqz cbqzVarQ = messageCoreData4.Q();
                                                                aufs aufsVar = (aufs) aufx.a.createBuilder();
                                                                aufw aufwVar = aufw.USER;
                                                                aufsVar.copyOnWrite();
                                                                aufx aufxVar = (aufx) aufsVar.instance;
                                                                aufxVar.c = aufwVar.d;
                                                                aufxVar.b |= 1;
                                                                aufu aufuVar = aufu.HIGH;
                                                                aufsVar.copyOnWrite();
                                                                aufx aufxVar2 = (aufx) aufsVar.instance;
                                                                aufxVar2.d = aufuVar.e;
                                                                aufxVar2.b |= 2;
                                                                boolean zEquals = messageCoreData4.Q().equals(cbqz.a);
                                                                aufsVar.copyOnWrite();
                                                                aufx aufxVar3 = (aufx) aufsVar.instance;
                                                                aufxVar3.b |= 4;
                                                                aufxVar3.e = zEquals;
                                                                return cherVar.d(chfiVar, axcmVarX, awjlVar, awpxVar, chfgVar, new chfo(cbqzVarQ, (aufx) aufsVar.build(), cbqxVar2), fhazVarAJ, messageCoreData4.F(), eygaVar);
                                                            }
                                                        }, sendMessageAction.C);
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        th = th;
                                                        settableFuture = settableFuture2;
                                                        eieuVarK2.close();
                                                        throw th;
                                                    }
                                                }
                                                if (sendMessageAction.v.y(str3)) {
                                                    sendMessageAction.M(messageCoreData3, eijuVarA, settableFuture2);
                                                }
                                                chvf chvfVar3 = (chvf) dqle.a(eijuVarA);
                                                eieuVarK2.close();
                                                chve chveVarF = chvfVar3.f();
                                                ((chue) chveVarF).c = uri3;
                                                chvfVarA = chveVarF.a();
                                                ekrw ekrwVarE3 = f.e();
                                                ekrwVarE3.X(eksq.a, "BugleDataModel");
                                                ekrd ekrdVar14 = (ekrd) ekrwVarE3;
                                                ekrdVar14.X(cqnc.f, messageCoreData3.F());
                                                ((ekrd) ekrdVar14.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", str4, 1155, "SendMessageAction.java")).r("Done sending message via Chat API. status: %s", ((chuf) chvfVarA).a);
                                                if (uri3 != null) {
                                                    Object obj = optional.get();
                                                    eieu eieuVarK3 = eiiy.k("SendMessageAction::insertInTelephonyForChatApi");
                                                    try {
                                                        ((cmqf) sendMessageAction.B.b()).i(messageCoreData3.o());
                                                        int i2 = ekgb.d;
                                                        ekfw ekfwVar = new ekfw();
                                                        ekgb ekgbVar3 = ((asrg) obj).a;
                                                        int size = ekgbVar3.size();
                                                        for (int i3 = 0; i3 < size; i3++) {
                                                            ekfwVar.h(((aubq) ekgbVar3.get(i3)).d);
                                                        }
                                                        ekgb ekgbVarG = ekfwVar.g();
                                                        ekgb ekgbVarZ = ((alrj) sendMessageAction.Q.b()).z((asrg) obj);
                                                        if (((Boolean) avos.a.e()).booleanValue()) {
                                                            jA = cnqk.a(((avmr) sendMessageAction.P.b()).a(messageCoreData3.A()));
                                                        } else if (((asrg) obj).d()) {
                                                            audu auduVarB = ((asrg) obj).b();
                                                            cicq cicqVarW = cicr.w();
                                                            cicqVarW.j(false);
                                                            cicqVarW.p(false);
                                                            cicqVarW.q(true);
                                                            cicqVarW.w(emaf.MESSAGE_SENDING_THREAD_ID_VERIFICATION);
                                                            aubq aubqVar = auduVarB.d;
                                                            if (aubqVar == null) {
                                                                aubqVar = aubq.a;
                                                            }
                                                            cicqVarW.s(aubqVar.d);
                                                            cicqVarW.u(auduVarB.c);
                                                            cpeb cpebVarC = ((cicm) sendMessageAction.M.b()).c(cicqVarW.D());
                                                            if (cpebVarC == null) {
                                                                throw new IllegalArgumentException("Could not find conversation for group");
                                                            }
                                                            jA = cnqk.a(cpebVarC.c());
                                                        } else {
                                                            cczv cczvVar = alvx.a;
                                                            jA = ((Boolean) new alve().get()).booleanValue() ? ((cmoy) sendMessageAction.s.b()).a((alqm) ekgbVarZ.get(0)) : ((cmot) sendMessageAction.r.b()).e((String) ekgbVarG.get(0));
                                                        }
                                                        int iB = sendMessageAction.v.b("sub_id", -1);
                                                        uriM = sendMessageAction.m(messageCoreData3, ((ceag) sendMessageAction.k.b()).a(sendMessageAction.g, messageCoreData3, iB), ekgbVarZ, jA, iB);
                                                        eieuVarK3.close();
                                                    } finally {
                                                    }
                                                } else {
                                                    uriM = uri3;
                                                }
                                                if (((chuf) chvfVarA).a == -1) {
                                                    if (z) {
                                                        ((ajhd) sendMessageAction.m.b()).G(messageCoreData3, ((crny) sendMessageAction.o.get()).h(i).a(), ekgbVar.size());
                                                    } else {
                                                        ((ajhd) sendMessageAction.m.b()).F(messageCoreData3, ((crny) sendMessageAction.o.get()).h(i).a());
                                                    }
                                                }
                                                objK = chvfVarA.k(uriM);
                                            } else {
                                                str3 = str;
                                            }
                                            eieuVarK2.close();
                                            chve chveVarF2 = chvfVar3.f();
                                            ((chue) chveVarF2).c = uri3;
                                            chvfVarA = chveVarF2.a();
                                            ekrw ekrwVarE32 = f.e();
                                            ekrwVarE32.X(eksq.a, "BugleDataModel");
                                            ekrd ekrdVar142 = (ekrd) ekrwVarE32;
                                            ekrdVar142.X(cqnc.f, messageCoreData3.F());
                                            ((ekrd) ekrdVar142.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", str4, 1155, "SendMessageAction.java")).r("Done sending message via Chat API. status: %s", ((chuf) chvfVarA).a);
                                            if (uri3 != null) {
                                            }
                                            if (((chuf) chvfVarA).a == -1) {
                                            }
                                            objK = chvfVarA.k(uriM);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            settableFuture = settableFuture2;
                                            if (settableFuture != null) {
                                            }
                                            throw th;
                                        }
                                        if (((asbs) sendMessageAction.ae.b()).a()) {
                                        }
                                        str4 = str2;
                                        eijuVarA = ((cmpi) sendMessageAction.H.b()).a(messageCoreData3, (asrg) optional.get(), Optional.ofNullable(auclVarC));
                                        if (sendMessageAction.v.y(str3)) {
                                        }
                                        chvf chvfVar32 = (chvf) dqle.a(eijuVarA);
                                    } catch (Throwable th9) {
                                        th = th9;
                                    }
                                    settableFuture2 = null;
                                } catch (Throwable th10) {
                                    th = th10;
                                    settableFuture = null;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                settableFuture = null;
                            }
                        } catch (InterruptedException | ExecutionException e6) {
                            asqw asqwVar = new asqw("Failed to get the send message future result.", e6);
                            auvh.d(asqwVar);
                            throw asqwVar;
                        }
                    }
                }
                return (chvf) objK;
            }
            Uri uriL2 = uri3 == null ? sendMessageAction.l(messageCoreData3, ekgbVar) : messageCoreData3.F().k() ? ((cmqj) sendMessageAction.j.b()).o((bbdl) sendMessageAction.i.get(), messageCoreData3) : uri3;
            if (uriL2 != null) {
                ctdh ctdhVar = new ctdh();
                int i4 = ekgb.d;
                ctdhVar.a(ekoe.a);
                ctdhVar.c = i;
                ctdhVar.e = (byte) 3;
                ctdhVar.a(ekgbVar);
                ctdhVar.b = uriL2;
                if (messageCoreData3 == null) {
                    throw new NullPointerException("Null messageCoreData");
                }
                ctdhVar.a = messageCoreData3;
                if (ctdhVar.e != 3 || (messageCoreData2 = ctdhVar.a) == null || (uri2 = ctdhVar.b) == null || (ekgbVar2 = ctdhVar.d) == null) {
                    StringBuilder sb = new StringBuilder();
                    if (ctdhVar.a == null) {
                        sb.append(" messageCoreData");
                    }
                    if (ctdhVar.b == null) {
                        sb.append(" messageUri");
                    }
                    if ((ctdhVar.e & 1) == 0) {
                        sb.append(" subId");
                    }
                    if (ctdhVar.d == null) {
                        sb.append(" recipients");
                    }
                    if ((ctdhVar.e & 2) == 0) {
                        sb.append(" isRetry");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                }
                try {
                    return (chvf) dqle.a(((ctdl) sendMessageAction.T.b()).a(new ctdi(messageCoreData2, uri2, ctdhVar.c, ekgbVar2)));
                } catch (InterruptedException | ExecutionException e7) {
                    ekrw ekrwVarI4 = f.i();
                    ekrwVarI4.X(eksq.a, "BugleDataModel");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarI4).g(e7)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "send", (char) 875, "SendMessageAction.java")).q("Error during send MMS operation with MmsSender");
                    if (e7 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    auvh.d(e7);
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("SendMessageAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final /* bridge */ /* synthetic */ Object b() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.SendMessage.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eiju e() {
        return eijx.g(new Callable() { // from class: aygp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                this.a.j();
                return null;
            }
        }, this.C);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final boolean fT() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final elpf h(MessageCoreData messageCoreData) {
        return (elpf) ((ajjt) this.U.get()).fM(messageCoreData.P());
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ayjm
    public final void j() throws Throwable {
        ainv ainvVar;
        final MessageCoreData messageCoreData;
        eieu eieuVarK;
        Throwable th;
        eieu eieuVarK2;
        Throwable th2;
        MessageCoreData messageCoreData2;
        MessageIdType messageIdTypeC;
        Uri uriU;
        int iD;
        int iB;
        ekgb ekgbVar;
        boolean zY;
        ConversationIdType conversationIdTypeA;
        boolean zY2;
        ekrd ekrdVar;
        Uri uriD;
        chvf chvfVarN;
        Uri uriD2;
        int i;
        int i2;
        enxu enxuVar;
        Uri uri;
        int i3;
        final SendMessageAction sendMessageAction = this;
        ainv ainvVarB = ((aipo) sendMessageAction.n.b()).b("Bugle.DataModel.Action.SendMessage.BackgroundWork.Latency");
        ayls aylsVar = new ayls();
        aylsVar.e = 10;
        aylsVar.f = 21;
        aylsVar.g = 4;
        try {
            try {
                try {
                    eieuVarK = eiiy.k("SendMessageAction::executeSendMessageAction");
                    try {
                        try {
                            eieuVarK2 = eiiy.k("SendMessageAction::sendMessage");
                            try {
                                aymo aymoVar = sendMessageAction.v;
                                messageCoreData2 = (MessageCoreData) aymoVar.h("message");
                                messageIdTypeC = messageCoreData2.C();
                                uriU = messageCoreData2.u();
                                iD = messageCoreData2.d();
                                iB = aymoVar.b("sub_id", -1);
                                eieu eieuVarK3 = eiiy.k("SendMessageAction::parseRecipients");
                                try {
                                    try {
                                        Stream stream = Collection.EL.stream(aymoVar.m("remote_messaging_identities"));
                                        final alre alreVar = (alre) sendMessageAction.X.b();
                                        alreVar.getClass();
                                        Stream map = stream.map(new Function() { // from class: aygq
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                return alreVar.a((evwl) obj);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        int i4 = ekgb.d;
                                        ekgbVar = (ekgb) map.collect(ekcv.a);
                                        eieuVarK3.close();
                                        aymo aymoVar2 = sendMessageAction.v;
                                        zY = aymoVar2.y("is_rcs_group");
                                        conversationIdTypeA = messageCoreData2.A();
                                        zY2 = aymoVar2.y("is_rbm_conversation");
                                        aylsVar.a = messageCoreData2.aJ();
                                        if (messageCoreData2.F().k()) {
                                            try {
                                                aylsVar.b = messageCoreData2.F();
                                            } catch (Throwable th3) {
                                                th2 = th3;
                                                try {
                                                    eieuVarK2.close();
                                                    throw th2;
                                                } catch (Throwable th4) {
                                                    th2.addSuppressed(th4);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        ekrw ekrwVarH = f.h();
                                        ekrwVarH.X(eksq.a, "BugleDataModel");
                                        ekrdVar = (ekrd) ekrwVarH;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th2 = th;
                                        eieuVarK2.close();
                                        throw th2;
                                    }
                                    try {
                                        ekrdVar.X(cqnc.C, MessageData.ay(iD));
                                        ekrdVar.X(cqnc.b, messageIdTypeC);
                                        ekrdVar.X(cqnc.s, conversationIdTypeA);
                                        ekrdVar.X(cqnc.f, messageCoreData2.F());
                                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendMessage", 639, "SendMessageAction.java")).s("Sending message: %s", messageCoreData2.t());
                                        new Bundle();
                                        uriD = null;
                                        sendMessageAction = this;
                                        ainvVar = ainvVarB;
                                        try {
                                            try {
                                                chvfVarN = sendMessageAction.n(messageCoreData2, uriU, iB, ekgbVar, zY, zY2, aylsVar);
                                            } catch (cqbh e) {
                                                ekrw ekrwVarI = f.i();
                                                ekrwVarI.X(eksq.a, "BugleDataModel");
                                                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI).g(e);
                                                ekrdVar2.X(cqnc.b, messageIdTypeC);
                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendMessage", 663, "SendMessageAction.java")).q("Failed to insert message into telephony");
                                                ((aypy) sendMessageAction.h.b()).h(messageIdTypeC, messageCoreData2.F(), uriU, null, iB, 3, 10000, -2, null, sendMessageAction.h(messageCoreData2)).z();
                                            }
                                        } catch (SecurityException e2) {
                                            iB = iB;
                                            ekrw ekrwVarI2 = f.i();
                                            ekrwVarI2.X(eksq.a, "BugleDataModel");
                                            ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarI2).g(e2);
                                            ekrdVar3.X(cqnc.b, messageIdTypeC);
                                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendMessage", 684, "SendMessageAction.java")).q("Failed to send");
                                            chvfVarN = null;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        th2 = th;
                                        eieuVarK2.close();
                                        throw th2;
                                    }
                                } finally {
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            th = th;
                            try {
                                eieuVarK.close();
                                throw th;
                            } catch (Throwable th9) {
                                th.addSuppressed(th9);
                                throw th;
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        th = th;
                        eieuVarK.close();
                        throw th;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    ((aylz) sendMessageAction.O.b()).a(aylsVar.a());
                    ainvVarB.c();
                    throw th;
                }
            } catch (cmmr e3) {
                throw e3;
            } catch (Exception e4) {
                e = e4;
                ekrw ekrwVarI3 = f.i();
                ekrwVarI3.X(eksq.a, "BugleDataModel");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "executeSendMessageAction", 604, "SendMessageAction.java")).q("Error sending message");
                aymo aymoVar3 = sendMessageAction.v;
                messageCoreData = (MessageCoreData) aymoVar3.h("message");
                final MessageIdType messageIdTypeC2 = messageCoreData.C();
                final int iB2 = aymoVar3.b("sub_id", -1);
                final long epochMilli = sendMessageAction.l.f().toEpochMilli();
                try {
                    dqle.a(((cmoi) sendMessageAction.Y.b()).a(messageCoreData.F(), sendMessageAction.C, new fdae() { // from class: aygk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() throws Throwable {
                            SendMessageAction sendMessageAction2 = this.a;
                            ayih ayihVar = (ayih) sendMessageAction2.a.get();
                            MessageCoreData messageCoreData3 = messageCoreData;
                            basd basdVarF = messageCoreData3.F();
                            long jN = messageCoreData3.n();
                            Optional optionalEmpty = Optional.empty();
                            OptionalInt optionalIntEmpty = OptionalInt.empty();
                            enyw enywVar = enyw.UNKNOWN_RCS_TYPE;
                            Duration duration = Duration.ZERO;
                            Optional optionalOf = Optional.of(febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_FAST_FAILURE);
                            long j = epochMilli;
                            ayihVar.e(messageIdTypeC2, basdVarF, jN, null, null, 2, 0, sendMessageAction2, iB2, -2, 0, j, 0L, 0L, -1, 1, null, null, 1, optionalEmpty, optionalIntEmpty, enywVar, 0, duration, optionalOf, Optional.empty(), sendMessageAction2.h(messageCoreData3));
                            return true;
                        }
                    }));
                } catch (InterruptedException | ExecutionException e5) {
                    ekrw ekrwVarI4 = f.i();
                    ekrwVarI4.X(eksq.a, "BugleDataModel");
                    ((ekrd) ((ekrd) ekrwVarI4).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "processFailure", 1653, "SendMessageAction.java")).t("Error while processing results message{id:%s}", messageCoreData.C());
                    if (e5 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    auvh.d(e5);
                }
                axtl.d(ayih.a(messageCoreData, 2), sendMessageAction);
                ((aylz) sendMessageAction.O.b()).a(aylsVar.a());
                ainvVar.c();
            }
        } catch (cmmr e6) {
            throw e6;
        } catch (Exception e7) {
            e = e7;
            ainvVar = ainvVarB;
            ekrw ekrwVarI32 = f.i();
            ekrwVarI32.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI32).g(e)).h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "executeSendMessageAction", 604, "SendMessageAction.java")).q("Error sending message");
            aymo aymoVar32 = sendMessageAction.v;
            messageCoreData = (MessageCoreData) aymoVar32.h("message");
            final MessageIdType messageIdTypeC22 = messageCoreData.C();
            final int iB22 = aymoVar32.b("sub_id", -1);
            final long epochMilli2 = sendMessageAction.l.f().toEpochMilli();
            dqle.a(((cmoi) sendMessageAction.Y.b()).a(messageCoreData.F(), sendMessageAction.C, new fdae() { // from class: aygk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() throws Throwable {
                    SendMessageAction sendMessageAction2 = this.a;
                    ayih ayihVar = (ayih) sendMessageAction2.a.get();
                    MessageCoreData messageCoreData3 = messageCoreData;
                    basd basdVarF = messageCoreData3.F();
                    long jN = messageCoreData3.n();
                    Optional optionalEmpty = Optional.empty();
                    OptionalInt optionalIntEmpty = OptionalInt.empty();
                    enyw enywVar = enyw.UNKNOWN_RCS_TYPE;
                    Duration duration = Duration.ZERO;
                    Optional optionalOf = Optional.of(febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_FAST_FAILURE);
                    long j = epochMilli2;
                    ayihVar.e(messageIdTypeC22, basdVarF, jN, null, null, 2, 0, sendMessageAction2, iB22, -2, 0, j, 0L, 0L, -1, 1, null, null, 1, optionalEmpty, optionalIntEmpty, enywVar, 0, duration, optionalOf, Optional.empty(), sendMessageAction2.h(messageCoreData3));
                    return true;
                }
            }));
            axtl.d(ayih.a(messageCoreData, 2), sendMessageAction);
            ((aylz) sendMessageAction.O.b()).a(aylsVar.a());
            ainvVar.c();
        } catch (Throwable th12) {
            th = th12;
            ((aylz) sendMessageAction.O.b()).a(aylsVar.a());
            ainvVarB.c();
            throw th;
        }
        if (chvfVarN == null) {
            ekrw ekrwVarE = f.e();
            ekrwVarE.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar4 = (ekrd) ekrwVarE;
            ekrdVar4.X(cqnc.b, messageIdTypeC);
            ekrdVar4.X(cqnc.s, conversationIdTypeA);
            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendMessage", 694, "SendMessageAction.java")).q("null result");
            i2 = -2;
            uriD2 = uriU;
            uri = null;
            enxuVar = null;
            i = 2;
            i3 = 0;
        } else {
            if (((chuf) chvf.i).a == chvfVarN.c()) {
                cmxn cmxnVar = (cmxn) sendMessageAction.R.b();
                fhaz fhazVarAJ = messageCoreData2.aJ();
                if (fhazVarAJ != null) {
                    dzfh dzfhVarA = dzfh.a(new dzfh("ToMessagePassedOnToTransport"), cmxn.a(messageCoreData2.d()));
                    String str = fhazVarAJ.b;
                    messageCoreData2.cl();
                    cmxnVar.k(str, dzfhVarA, cmxm.NOTIFICATION, cmxm.SEND_BUTTON_ACCURATE);
                }
                ekrw ekrwVarH2 = f.h();
                ekrwVarH2.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar5 = (ekrd) ekrwVarH2;
                ekrdVar5.X(cqnc.C, MessageData.ay(messageCoreData2.d()));
                ekrdVar5.X(cqnc.b, messageIdTypeC);
                ekrdVar5.X(cqnc.f, messageCoreData2.F());
                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendMessage", 704, "SendMessageAction.java")).s("Sending %s asynchronously; waiting for callback to finish processing", messageCoreData2.t());
                eieuVarK2.close();
                eieuVarK.close();
                ((aylz) sendMessageAction.O.b()).a(aylsVar.a());
                ainvVar.c();
            }
            cmxn cmxnVar2 = (cmxn) sendMessageAction.R.b();
            fhaz fhazVarAJ2 = messageCoreData2.aJ();
            if (fhazVarAJ2 != null) {
                dzfh dzfhVarA2 = dzfh.a(new dzfh("ToMessagePassedOnToTransportAndCompleted"), cmxn.a(messageCoreData2.d()));
                String str2 = fhazVarAJ2.b;
                messageCoreData2.cl();
                cmxnVar2.j(str2, dzfhVarA2, cmxn.i);
            }
            int iC = chvfVarN.c();
            int iA = chvfVarN.a();
            int iB3 = chvfVarN.b();
            enxu enxuVarG = chvfVarN.g();
            chvf chvfVar = chvfVarN;
            if (iD == 1 && !Objects.equals(uriU, chvfVar.d())) {
                uriD = chvfVar.d();
            }
            uriD2 = uriU == null ? chvfVar.d() : uriU;
            ekrw ekrwVarE2 = f.e();
            ekrwVarE2.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar6 = (ekrd) ekrwVarE2;
            ekrdVar6.X(cqnc.b, messageIdTypeC);
            ekrdVar6.X(cqnc.s, conversationIdTypeA);
            ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/datamodel/action/SendMessageAction", "sendMessage", 725, "SendMessageAction.java")).I("completed, status: %s, rawStatus: %s, resultCode: %s", Integer.valueOf(iC), Integer.valueOf(iA), Integer.valueOf(iB3));
            i = iC;
            i2 = iB3;
            enxuVar = enxuVarG;
            uri = uriD;
            i3 = iA;
        }
        ((aypy) sendMessageAction.h.b()).h(messageIdTypeC, messageCoreData2.F(), uriD2, uri, iB, i, i3, i2, enxuVar, sendMessageAction.h(messageCoreData2)).z();
        eieuVarK2.close();
        eieuVarK.close();
        ((aylz) sendMessageAction.O.b()).a(aylsVar.a());
        ainvVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    public SendMessageAction(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, final fcsu fcsuVar4, final fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, cogw cogwVar, fcsu fcsuVar8, fcsu fcsuVar9, final fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, eosc eoscVar, final fcsu fcsuVar16, fcsu fcsuVar17, final fcsu fcsuVar18, final fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, fcsu fcsuVar28, fcsu fcsuVar29, fcsu fcsuVar30, fcsu fcsuVar31, fcsu fcsuVar32, final fcsu fcsuVar33, fcsu fcsuVar34, fcsu fcsuVar35, fcsu fcsuVar36, fcsu fcsuVar37, fcsu fcsuVar38, fcsu fcsuVar39, fcsu fcsuVar40, fcsu fcsuVar41, fcsu fcsuVar42, fcsu fcsuVar43, fcsu fcsuVar44, fcsu fcsuVar45, fcsu fcsuVar46, fcsu fcsuVar47, fcsu fcsuVar48, fcsu fcsuVar49, fcsu fcsuVar50, fcsu fcsuVar51, fcsu fcsuVar52) {
        super(elgm.SEND_MESSAGE_ACTION);
        this.g = context;
        this.h = fcsuVar;
        this.p = fcsuVar2;
        this.i = ejxx.a(new ejxr() { // from class: aygt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (bbdl) fcsuVar4.b();
            }
        });
        this.a = ejxx.a(new ejxr() { // from class: aygu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ayih) fcsuVar5.b();
            }
        });
        this.j = fcsuVar6;
        this.k = fcsuVar7;
        this.l = cogwVar;
        this.m = fcsuVar8;
        this.n = fcsuVar9;
        this.o = ejxx.a(new ejxr() { // from class: aygv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (crny) fcsuVar10.b();
            }
        });
        this.q = fcsuVar11;
        this.r = fcsuVar12;
        this.s = fcsuVar13;
        this.A = fcsuVar14;
        this.B = fcsuVar15;
        this.C = eoscVar;
        this.D = ejxx.a(new ejxr() { // from class: aygg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (bvur) fcsuVar16.b();
            }
        });
        this.E = fcsuVar17;
        this.F = ejxx.a(new ejxr() { // from class: aygh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (coty) fcsuVar18.b();
            }
        });
        this.G = ejxx.a(new ejxr() { // from class: aygi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (cohh) fcsuVar19.b();
            }
        });
        this.H = fcsuVar20;
        this.I = fcsuVar21;
        this.J = fcsuVar22;
        this.K = fcsuVar3;
        this.L = fcsuVar23;
        this.M = fcsuVar24;
        this.b = fcsuVar25;
        this.N = fcsuVar26;
        this.O = fcsuVar27;
        this.P = fcsuVar28;
        this.Q = fcsuVar29;
        this.R = fcsuVar30;
        this.S = fcsuVar31;
        this.T = fcsuVar32;
        this.U = ejxx.a(new ejxr() { // from class: aygj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (ajjt) fcsuVar33.b();
            }
        });
        this.V = fcsuVar36;
        this.W = fcsuVar35;
        this.X = fcsuVar34;
        this.c = fcsuVar37;
        this.d = fcsuVar38;
        this.Y = fcsuVar39;
        this.Z = fcsuVar40;
        this.aa = fcsuVar41;
        this.ab = fcsuVar42;
        this.ac = fcsuVar43;
        this.ad = fcsuVar44;
        this.e = fcsuVar45;
        this.ae = fcsuVar46;
        this.af = fcsuVar47;
        this.ag = fcsuVar48;
        this.ah = fcsuVar49;
        this.ai = fcsuVar50;
        this.aj = fcsuVar51;
        this.ak = fcsuVar52;
    }
}
