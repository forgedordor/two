package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.label.data.classification.SuperSortLabel;
import com.google.android.apps.messaging.shared.datamodel.action.DeleteConversationAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import defpackage.admg;
import defpackage.afcq;
import defpackage.afct;
import defpackage.afcu;
import defpackage.afcv;
import defpackage.afcw;
import defpackage.aijz;
import defpackage.ajfo;
import defpackage.auue;
import defpackage.auuh;
import defpackage.avnq;
import defpackage.axmz;
import defpackage.aymo;
import defpackage.ayoy;
import defpackage.bahv;
import defpackage.bakt;
import defpackage.barn;
import defpackage.baxe;
import defpackage.bbca;
import defpackage.bbfn;
import defpackage.bote;
import defpackage.botm;
import defpackage.brap;
import defpackage.brdr;
import defpackage.brdv;
import defpackage.brec;
import defpackage.bsgt;
import defpackage.bsje;
import defpackage.bsjl;
import defpackage.bvdk;
import defpackage.bxgj;
import defpackage.bxjh;
import defpackage.bxlc;
import defpackage.cczi;
import defpackage.cdww;
import defpackage.cgoq;
import defpackage.cgpi;
import defpackage.chwq;
import defpackage.cmop;
import defpackage.cmqj;
import defpackage.cnqj;
import defpackage.cokd;
import defpackage.cqaz;
import defpackage.cqbd;
import defpackage.cqca;
import defpackage.cqce;
import defpackage.cqdn;
import defpackage.cqnc;
import defpackage.crtr;
import defpackage.crvx;
import defpackage.crwg;
import defpackage.crwr;
import defpackage.cryo;
import defpackage.csiw;
import defpackage.csof;
import defpackage.dqru;
import defpackage.dqxe;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.ekgb;
import defpackage.ekqh;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.elha;
import defpackage.elka;
import defpackage.elki;
import defpackage.fcsu;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class DeleteConversationAction extends Action<Void> implements Parcelable {
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    public final fcsu a;
    private final Context d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final aijz j;
    private final chwq k;
    private final Optional l;
    private final cmqj m;
    private final cmop n;
    private final ajfo o;
    private final bxlc p;
    private final bbfn q;
    private final bahv r;
    private final auuh s;
    private static final cqce b = cqce.g("BugleDataModel", "DeleteConversationAction");
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/DeleteConversationAction");
    public static final Parcelable.Creator<Action<Void>> CREATOR = new axmz();

    /* compiled from: PG */
    public interface a {
        ayoy aR();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DeleteConversationAction(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, aijz aijzVar, chwq chwqVar, Optional optional, cmqj cmqjVar, fcsu fcsuVar7, cmop cmopVar, ajfo ajfoVar, bxlc bxlcVar, bbfn bbfnVar, bahv bahvVar, auuh auuhVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, Parcel parcel) {
        super(parcel, elgm.DELETE_CONVERSATION_ACTION);
        this.d = context;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = aijzVar;
        this.k = chwqVar;
        this.l = optional;
        this.m = cmqjVar;
        this.a = fcsuVar7;
        this.n = cmopVar;
        this.o = ajfoVar;
        this.p = bxlcVar;
        this.q = bbfnVar;
        this.r = bahvVar;
        this.s = auuhVar;
        this.A = fcsuVar8;
        this.B = fcsuVar6;
        this.C = fcsuVar9;
        this.D = fcsuVar10;
        this.E = fcsuVar11;
        this.F = fcsuVar12;
        this.G = fcsuVar13;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("DeleteConversationAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final /* bridge */ /* synthetic */ Object b() {
        v();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.DeleteConversation.ExcuteAction.Latency";
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v46, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v69, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c1  */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle fP() {
        Bundle bundle;
        SuperSortLabel superSortLabel;
        String[] strArrF;
        Runnable runnable;
        boolean z;
        boolean z2;
        final SuperSortLabel superSortLabel2;
        boolean zG;
        brdv brdvVar;
        try {
            aymo aymoVar = this.v;
            final ConversationIdType conversationIdTypeB = barn.b(aymoVar.l("conversation_id"));
            if (conversationIdTypeB.b()) {
                bundle = null;
                b.n("conversationId is empty.");
            } else {
                SuperSortLabel superSortLabelA = SuperSortLabel.a(aymoVar.a("supersort_filter"));
                final long jD = aymoVar.d("cutoff_timestamp");
                if (((Boolean) ((cczi) crtr.b.get()).e()).booleanValue()) {
                    ((Optional) this.A.b()).ifPresent(new Consumer() { // from class: axmx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            ((csiw) obj).a(conversationIdTypeB, true, csir.c);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                final boolean zS = ((baxe) this.h.b()).S(conversationIdTypeB);
                final bvdk bvdkVarS = ((bakt) this.g.b()).s(conversationIdTypeB);
                final elki elkiVarE = this.j.e(conversationIdTypeB);
                elka elkaVarB = elka.b(aymoVar.a("conversation_origin"));
                if (elkaVarB == null) {
                    elkaVarB = elka.CONVERSATION_FROM_DELETION_LOGGING;
                }
                final elka elkaVar = elkaVarB;
                bundle = null;
                if (((Boolean) ((cczi) crvx.a.get()).e()).booleanValue()) {
                    ekgb ekgbVarE = bbca.e(conversationIdTypeB);
                    if (ekgbVarE.size() == 1) {
                        superSortLabel = superSortLabelA;
                        ((crwg) this.G.b()).b(((crwr) this.F.b()).a(Long.parseLong(((ParticipantsTable.BindData) ekgbVarE.get(0)).R())));
                    } else {
                        superSortLabel = superSortLabelA;
                    }
                    ((cryo) this.E.b()).e(conversationIdTypeB, csof.b(conversationIdTypeB));
                    Runnable runnable2 = new Runnable() { // from class: axmt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((avnq) this.a.a.b()).a(elkiVarE, conversationIdTypeB, elkaVar, zS, bvdkVarS);
                        }
                    };
                    boolean zY = aymoVar.y("conversation_only_if_empty");
                    cnqj cnqjVarA = ((bxjh) this.B.b()).a(conversationIdTypeB);
                    fcsu fcsuVar = this.f;
                    boolean zD = ((auue) fcsuVar.b()).d(conversationIdTypeB, cnqjVarA);
                    if (zD) {
                        if (jD != Long.MAX_VALUE) {
                            String[] strArr = MessagesTable.a;
                            brec brecVar = new brec();
                            brecVar.T(jD);
                            brdvVar = new brdv(brecVar);
                        } else {
                            brdvVar = null;
                        }
                        strArrF = ((auue) fcsuVar.b()).f(conversationIdTypeB, brdvVar);
                    } else {
                        strArrF = null;
                    }
                    eieu eieuVarK = eiiy.k("FileTransferDatabaseOperations#getConversationFileTransferSessionIds");
                    try {
                        cqaz.h();
                        cqaz.l(conversationIdTypeB);
                        brdr brdrVarD = MessagesTable.d();
                        brdrVarD.A("getConversationFileTransferSessionIds");
                        brdrVarD.h(new Function() { // from class: cokc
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
                                eksp ekspVar = cokd.a;
                                brecVar2.m(conversationIdTypeB);
                                int iIntValue = MessagesTable.g().intValue();
                                if (iIntValue < 10004) {
                                    dqru.x("rcs_file_transfer_session_id", iIntValue);
                                }
                                brecVar2.ap(new dqty("messages.rcs_file_transfer_session_id", 2, -1L));
                                return brecVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        brap brapVar = (brap) brdrVarD.b().q(MessagesTable.c.I);
                        try {
                            ekgb ekgbVarY = brapVar.y();
                            brapVar.close();
                            eieuVarK.close();
                            brdr brdrVarD2 = MessagesTable.d();
                            brdrVarD2.f(new Function() { // from class: axmu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return ((bran) obj).a;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            brec brecVar2 = new brec();
                            brecVar2.m(conversationIdTypeB);
                            brecVar2.T(jD);
                            brdrVarD2.g(brecVar2);
                            dqxe dqxeVarB = brdrVarD2.b();
                            if (admg.a() && superSortLabel.b()) {
                                afct afctVarA = afcw.a();
                                runnable = runnable2;
                                afcq[] afcqVarArr = {(afcq) new Function() { // from class: axmv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return ((afcp) obj).a;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }.apply(afcw.c)};
                                int iIntValue = afcw.c().intValue();
                                z = zY;
                                z2 = zD;
                                if (((Integer) afcw.b.getOrDefault(afcqVarArr[0].toString(), -1)).intValue() > iIntValue) {
                                    dqru.x("columnReference.toString()", iIntValue);
                                }
                                afctVarA.m(afcqVarArr);
                                superSortLabel2 = superSortLabel;
                                afctVarA.k(new afcu((afcv) new Function() { // from class: axmw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        afcv afcvVar = (afcv) obj;
                                        Parcelable.Creator<Action<Void>> creator = DeleteConversationAction.CREATOR;
                                        afcvVar.ap(new dqpj("messages.conversation_id", 1, Long.valueOf(barn.a(conversationIdTypeB))));
                                        afcvVar.ap(new dqty("messages.received_timestamp", 10, Long.valueOf(jD)));
                                        afcvVar.ap(new dqty("message_labels.label", 1, Integer.valueOf(superSortLabel2.i)));
                                        return afcvVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }.apply(new afcv())));
                                dqxeVarB = afctVarA.b();
                            } else {
                                runnable = runnable2;
                                z = zY;
                                z2 = zD;
                                superSortLabel2 = superSortLabel;
                            }
                            bsje bsjeVarC = PartsTable.c();
                            bsjeVarC.A("cleanupParts");
                            bsjl bsjlVar = new bsjl();
                            bsjlVar.i(conversationIdTypeB);
                            bsjlVar.x();
                            bsjlVar.o(dqxeVarB);
                            bsjeVarC.g(bsjlVar);
                            bsgt bsgtVar = (bsgt) bsjeVarC.b().p();
                            while (bsgtVar.moveToNext()) {
                                try {
                                    cmop cmopVar = this.n;
                                    Uri uriI = bsgtVar.i();
                                    if (uriI != null) {
                                        cqca.l("Bugle", "Clearing cache for ".concat(uriI.toString()));
                                        ((bxgj) cmopVar.a.b()).c(1).e(uriI.toString());
                                    }
                                    if (!z && elha.b(bsgtVar.c()) != elha.GIF_CHOOSER) {
                                        this.r.f(bsgtVar).ah();
                                    }
                                } finally {
                                }
                            }
                            bsgtVar.close();
                            elka elkaVarB2 = elka.b(this.v.a("conversation_origin"));
                            elka elkaVar2 = elka.CONVERSATION_FROM_CMS_ACTION;
                            if (z) {
                                zG = ((cdww) this.e.b()).g(conversationIdTypeB);
                            } else if ((elkaVarB2 == elkaVar2 ? ((cdww) this.e.b()).f(conversationIdTypeB, superSortLabel2, jD) : ((cdww) this.e.b()).e(conversationIdTypeB, superSortLabel2, jD)).c()) {
                                cqce cqceVar = b;
                                cqbd cqbdVarC = cqceVar.c();
                                cqbdVarC.I("Deleted local");
                                cqbdVarC.c(conversationIdTypeB);
                                cqbdVarC.z("cutoffTimestamp", jD);
                                cqbdVarC.r();
                                if (!ekgbVarY.isEmpty()) {
                                    cqbd cqbdVarC2 = cqceVar.c();
                                    cqbdVarC2.I("Deleting RCS engine file transfers associated with");
                                    cqbdVarC2.c(conversationIdTypeB);
                                    cqbdVarC2.r();
                                    ekqh it = ekgbVarY.iterator();
                                    while (it.hasNext()) {
                                        this.k.v(((Long) it.next()).longValue());
                                    }
                                }
                                zG = true;
                            } else {
                                zG = false;
                            }
                            if (z) {
                                eieuVarK = eiiy.k("DeleteDatabaseOperations#resetConversationDeleteTimestamp");
                                try {
                                    String[] strArr2 = botm.a;
                                    bote boteVar = new bote();
                                    boteVar.ap("resetConversationDeleteTimestamp");
                                    boteVar.o(0L);
                                    boteVar.ad(new Function() { // from class: cdwp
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
                                            botlVar.r(conversationIdTypeB);
                                            return botlVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    boteVar.b().e();
                                    eieuVarK.close();
                                } finally {
                                }
                            } else {
                                ((cdww) this.e.b()).h(conversationIdTypeB, jD);
                            }
                            if (zG) {
                                ekrw ekrwVarH = c.h();
                                ekrwVarH.X(eksq.a, "BugleNotifications");
                                ekrd ekrdVar = (ekrd) ekrwVarH;
                                ekrdVar.X(cqnc.r, conversationIdTypeB.toString());
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/DeleteConversationAction", "doBackgroundWork", 392, "DeleteConversationAction.java")).q("Deleting conversation, canceling IM notification (action)");
                                ((cgpi) this.C.b()).a(conversationIdTypeB);
                                ((cgoq) this.D.b()).d(conversationIdTypeB);
                                this.p.d(conversationIdTypeB);
                                this.l.ifPresent(new Consumer() { // from class: axmy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj) {
                                        ((cqdn) obj).g();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                if (cnqjVarA.c()) {
                                    if (this.m.N(cnqjVarA.a(), jD)) {
                                        cqbd cqbdVarC3 = b.c();
                                        cqbdVarC3.I("Deleted telephony");
                                        cqbdVarC3.A("threadId", cnqjVarA);
                                        cqbdVarC3.z("cutoffTimestamp", jD);
                                        cqbdVarC3.r();
                                    } else {
                                        cqbd cqbdVarE = b.e();
                                        cqbdVarE.I("there were no messages to delete. telephony:");
                                        cqbdVarE.c(conversationIdTypeB);
                                        cqbdVarE.A("threadId", cnqjVarA);
                                        cqbdVarE.z("cutoffTimestamp", jD);
                                        cqbdVarE.I("[might have been a conversation with just a draft].");
                                        cqbdVarE.r();
                                    }
                                } else if (!z2) {
                                    cqbd cqbdVarE2 = b.e();
                                    cqbdVarE2.I("Local conversation");
                                    cqbdVarE2.c(conversationIdTypeB);
                                    cqbdVarE2.I("has an invalid telephony thread id; will delete messages individually.");
                                    cqbdVarE2.r();
                                    ConversationIdType conversationIdTypeB2 = barn.b(this.v.l("conversation_id"));
                                    cqaz.l(conversationIdTypeB2);
                                    ArrayList arrayList = new ArrayList();
                                    brdr brdrVarD3 = MessagesTable.d();
                                    brdrVarD3.A("deleteConversationMessagesFromTelephony");
                                    brec brecVar3 = new brec();
                                    brecVar3.m(conversationIdTypeB2);
                                    brdrVarD3.g(brecVar3);
                                    brdrVarD3.c(MessagesTable.c.o);
                                    brap brapVar2 = (brap) brdrVarD3.b().p();
                                    while (brapVar2.moveToNext()) {
                                        try {
                                            try {
                                                arrayList.add(brapVar2.o());
                                            } catch (Exception e) {
                                                cqbd cqbdVarB = b.b();
                                                cqbdVarB.I("Could not parse message uri:");
                                                cqbdVarB.I(brapVar2.o());
                                                cqbdVarB.s(e);
                                            }
                                        } finally {
                                        }
                                    }
                                    brapVar2.close();
                                    int size = arrayList.size();
                                    boolean z3 = true;
                                    for (int i = 0; i < size; i++) {
                                        Uri uri = (Uri) arrayList.get(i);
                                        if (this.m.a(uri, "Bugle.Telephony.Delete.SmsBulk.Latency") > 0) {
                                            cqbd cqbdVarA = b.a();
                                            cqbdVarA.I("Deleted telephony message:");
                                            cqbdVarA.A("messageUri", uri);
                                            cqbdVarA.r();
                                        } else {
                                            cqbd cqbdVarE3 = b.e();
                                            cqbdVarE3.I("Could not delete telephony message:");
                                            cqbdVarE3.A("messageUri", uri);
                                            cqbdVarE3.r();
                                            z3 = false;
                                        }
                                    }
                                    if (!z3) {
                                        b.r("doBackgroundWork: not all message deleted.");
                                        this.q.a();
                                    }
                                } else if (strArrF != null) {
                                    this.s.b(this.d, strArrF);
                                }
                                runnable.run();
                            } else if (!z) {
                                cqbd cqbdVarE4 = b.e();
                                cqbdVarE4.I("Could not delete local");
                                cqbdVarE4.c(conversationIdTypeB);
                                cqbdVarE4.r();
                                this.q.a();
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
            }
            return bundle;
        } finally {
            this.o.e(ajfo.h);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DeleteConversationAction(Context context, fcsu<cdww> fcsuVar, fcsu<auue> fcsuVar2, fcsu<bakt> fcsuVar3, fcsu<baxe> fcsuVar4, fcsu<cokd> fcsuVar5, fcsu<bxjh> fcsuVar6, aijz aijzVar, chwq chwqVar, Optional<cqdn> optional, cmqj cmqjVar, fcsu<avnq> fcsuVar7, cmop cmopVar, ajfo ajfoVar, bxlc bxlcVar, bbfn bbfnVar, bahv bahvVar, auuh auuhVar, fcsu<Optional<csiw>> fcsuVar8, fcsu<cgpi> fcsuVar9, fcsu<cgoq> fcsuVar10, fcsu<cryo> fcsuVar11, fcsu<crwr> fcsuVar12, fcsu<crwg> fcsuVar13, ConversationIdType conversationIdType, long j, SuperSortLabel superSortLabel, elka elkaVar, boolean z) {
        super(elgm.DELETE_CONVERSATION_ACTION);
        this.d = context;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = aijzVar;
        this.k = chwqVar;
        this.l = optional;
        this.m = cmqjVar;
        this.a = fcsuVar7;
        this.n = cmopVar;
        this.o = ajfoVar;
        this.p = bxlcVar;
        this.q = bbfnVar;
        this.r = bahvVar;
        this.s = auuhVar;
        this.A = fcsuVar8;
        this.C = fcsuVar9;
        this.D = fcsuVar10;
        this.E = fcsuVar11;
        this.F = fcsuVar12;
        this.G = fcsuVar13;
        if (!conversationIdType.b()) {
            this.v.v("conversation_id", conversationIdType.a());
        }
        this.v.s("cutoff_timestamp", j);
        this.v.r("conversation_origin", elkaVar == null ? -1 : elkaVar.u);
        this.v.p("conversation_only_if_empty", z);
        this.v.r("supersort_filter", superSortLabel.i);
        this.B = fcsuVar6;
    }
}
