package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clmh extends cayv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler");
    private static final Map c = fcwa.g(new fcti(clnt.OUTCOME_SUCCESS, fcwa.g(new fcti(clmt.HELP_NOT_LONGER_NEED, clko.b), new fcti(clmt.WAITING_FOR_HELP, clko.a))), new fcti(clnt.OUTCOME_FAILURE, fcwa.g(new fcti(clmt.HELP_NOT_LONGER_NEED, clko.d), new fcti(clmt.WAITING_FOR_HELP, clko.c))));
    public final bauh b;
    private final fdjx d;
    private final clhc e;
    private final cllj f;
    private final clkq g;
    private final bbdl h;
    private final clpm i;
    private final Optional j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final clhq n;
    private final alrj o;
    private final clox p;
    private final fcsu q;
    private final clow r;
    private final fcsu s;
    private final apsl t;
    private final fcsu u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clmh(fdjx fdjxVar, clhc clhcVar, bauh bauhVar, cllj clljVar, clkq clkqVar, bbdl bbdlVar, clpm clpmVar, Optional optional, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, clhq clhqVar, alrj alrjVar, clox cloxVar, fcsu fcsuVar4, clow clowVar, fcsu fcsuVar5, apsl apslVar, fcsu fcsuVar6) {
        fdjxVar.getClass();
        clhcVar.getClass();
        bauhVar.getClass();
        bbdlVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        alrjVar.getClass();
        cloxVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        apslVar.getClass();
        fcsuVar6.getClass();
        this.d = fdjxVar;
        this.e = clhcVar;
        this.b = bauhVar;
        this.f = clljVar;
        this.g = clkqVar;
        this.h = bbdlVar;
        this.i = clpmVar;
        this.j = optional;
        this.k = fcsuVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.n = clhqVar;
        this.o = alrjVar;
        this.p = cloxVar;
        this.q = fcsuVar4;
        this.r = clowVar;
        this.s = fcsuVar5;
        this.t = apslVar;
        this.u = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(ConversationIdType conversationIdType, final MessageCoreData messageCoreData, clnt clntVar, elpa elpaVar, final MessageCoreData messageCoreData2) {
        Object objA = this.i.a(messageCoreData);
        if (fctk.d(objA)) {
            final Uri uri = (Uri) objA;
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.ab, uri);
            ekrdVar.X(cqnc.ac, messageCoreData.B());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "insertIntoTelephonyDatabase", 390, "RetrieveQuestionnaireWorkHandler.kt")).q("Successfully inserted the satellite message in Telephony DB");
            messageCoreData.bD(uri);
            if (this.t.a()) {
                ((awlc) this.u.b()).d(new Consumer() { // from class: cllx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        cmvv cmvvVar = (cmvv) obj;
                        ekrg ekrgVar = clmh.a;
                        cmvvVar.getClass();
                        messageCoreData.aI();
                        cmvvVar.d(uri);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            } else {
                Optional optional = this.j;
                final fdap fdapVar = new fdap() { // from class: clly
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        cmvv cmvvVar = (cmvv) obj;
                        ekrg ekrgVar = clmh.a;
                        cmvvVar.getClass();
                        messageCoreData.aI();
                        cmvvVar.d(uri);
                        return fctx.a;
                    }
                };
                optional.ifPresent(new Consumer() { // from class: cllz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        ekrg ekrgVar = clmh.a;
                        fdapVar.invoke(obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        }
        ((dqsn) this.q.b()).d("RetrieveQuestionnaireWorkHandler#insertToBugleDatabaseAndNotifyUI", new Runnable() { // from class: clma
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bauh bauhVar = this.a.b;
                MessageCoreData messageCoreData3 = messageCoreData;
                if (bauhVar.a(messageCoreData3).c()) {
                    ekrw ekrwVarJ = clmh.a.j();
                    ekrwVarJ.X(eksq.a, "BugleSatellite");
                    ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                    ekrdVar2.X(cqnc.ac, messageCoreData3.B());
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "insertIntoBugleDatabase$lambda$16", 356, "RetrieveQuestionnaireWorkHandler.kt")).q("Failed to insert outgoing satellite message");
                } else {
                    ekrw ekrwVarH2 = clmh.a.h();
                    ekrwVarH2.X(eksq.a, "BugleSatellite");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                    ekrdVar3.X(cqnc.ac, messageCoreData3.B());
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "insertIntoBugleDatabase$lambda$16", 361, "RetrieveQuestionnaireWorkHandler.kt")).q("Successfully inserted outgoing satellite message");
                }
                MessageCoreData messageCoreData4 = messageCoreData2;
                if (bauhVar.a(messageCoreData4).c()) {
                    ekrw ekrwVarJ2 = clmh.a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSatellite");
                    ekrd ekrdVar4 = (ekrd) ekrwVarJ2;
                    ekrdVar4.X(cqnc.ac, messageCoreData3.B());
                    ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "insertIntoBugleDatabase$lambda$16", 370, "RetrieveQuestionnaireWorkHandler.kt")).r("Failed to insert tombstone [status: %s] for satellite message", messageCoreData4.k());
                    return;
                }
                ekrw ekrwVarH3 = clmh.a.h();
                ekrwVarH3.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar5 = (ekrd) ekrwVarH3;
                ekrdVar5.X(cqnc.ac, messageCoreData3.B());
                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "insertIntoBugleDatabase$lambda$16", 375, "RetrieveQuestionnaireWorkHandler.kt")).r("Successfully inserted the satellite tombstone [status: %s] for satellite message", messageCoreData4.k());
            }
        });
        ((baqi) this.s.b()).e(conversationIdType, messageCoreData2.C(), Long.valueOf(messageCoreData2.o()), bvdk.UNARCHIVED, false);
        ajhd ajhdVar = (ajhd) this.k.b();
        if (clntVar != clnt.OUTCOME_SUCCESS) {
            ajek ajekVar = new ajek();
            ajekVar.e(messageCoreData);
            ajekVar.h(this.h.d().e());
            ajekVar.f(-2);
            ajekVar.b(-1);
            ajekVar.c(0);
            ajekVar.d = 1;
            ajekVar.d(0);
            ajekVar.g(elpaVar);
            ajhdVar.D(ajekVar.a());
            return;
        }
        int iE = this.h.d().e();
        elof elofVar = (elof) elpg.b.createBuilder();
        elofVar.getClass();
        elhf.h(2, elofVar);
        elhf.c(messageCoreData.cM(), elofVar);
        elpaVar.getClass();
        elofVar.copyOnWrite();
        elpg elpgVar = (elpg) elofVar.instance;
        elpgVar.ay = elpaVar.e;
        elpgVar.e |= 65536;
        ajhdVar.H(messageCoreData, iE, (elof) elhf.a(elofVar).toBuilder());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        fcsu fcsuVar = this.l;
        caxz caxzVarL = caya.l();
        caxzVarL.c((int) ((Number) fcsuVar.b()).longValue());
        caxzVarL.f(pza.a);
        Object objB = this.m.b();
        objB.getClass();
        caxzVarL.g(((Number) objB).longValue());
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("RetrieveQuestionnaireWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = evrl.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ((evrl) evuhVar).getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new clmf(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(alqm alqmVar, clod clodVar, fcxy fcxyVar) throws Throwable {
        clmc clmcVar;
        if (fcxyVar instanceof clmc) {
            clmcVar = (clmc) fcxyVar;
            int i = clmcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clmcVar.c = i - Integer.MIN_VALUE;
            } else {
                clmcVar = new clmc(this, fcxyVar);
            }
        }
        Object objE = clmcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clmcVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            clhq clhqVar = this.n;
            clmcVar.d = (alqk) alqmVar;
            clmcVar.c = 1;
            objE = clhqVar.e(alqmVar, clodVar, clmcVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            alqmVar = clmcVar.d;
            fctl.b(objE);
        }
        ConversationIdType conversationIdTypeC = ((bojh) objE).C();
        conversationIdTypeC.getClass();
        return new clmb(conversationIdTypeC, this.h.d().f(), this.n.a(alqmVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(clod clodVar, List list, alqm alqmVar, fcxy fcxyVar) throws Throwable {
        clmd clmdVar;
        List<clmy> list2;
        Object objK;
        clko clkoVar;
        clmh clmhVar = this;
        if (fcxyVar instanceof clmd) {
            clmdVar = (clmd) fcxyVar;
            int i = clmdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                clmdVar.d = i - Integer.MIN_VALUE;
            } else {
                clmdVar = new clmd(clmhVar, fcxyVar);
            }
        }
        Object obj = clmdVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = clmdVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (list.isEmpty()) {
                throw new IllegalArgumentException("endOfEmergencySignals must not be empty!");
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "processEndOfEmergencies", 250, "RetrieveQuestionnaireWorkHandler.kt")).r("Retrieved %d end of emergency messages.", list.size());
            list2 = list;
            clmdVar.a = list2;
            clmdVar.d = 1;
            objK = clmhVar.k(alqmVar, clodVar, clmdVar);
            if (objK == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = clmdVar.a;
            fctl.b(obj);
            objK = obj;
            list2 = obj2;
        }
        clmb clmbVar = (clmb) objK;
        ConversationIdType conversationIdType = clmbVar.a;
        SelfIdentityId selfIdentityId = clmbVar.b;
        ParticipantsTable.BindData bindData = clmbVar.c;
        for (clmy clmyVar : list2) {
            clkq clkqVar = clmhVar.g;
            clmyVar.getClass();
            clnt clntVarB = clnt.b(clmyVar.f);
            if (clntVarB == null) {
                clntVarB = clnt.UNRECOGNIZED;
            }
            int i3 = clntVarB == clnt.OUTCOME_SUCCESS ? 1 : 8;
            evvp evvpVar = clmyVar.e;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            long jA = clkp.a(evvpVar);
            clmv clmvVar = (clmv) clmw.a.createBuilder();
            clmvVar.getClass();
            clmu clmuVar = clmyVar.d;
            if (clmuVar == null) {
                clmuVar = clmu.a;
            }
            clmuVar.getClass();
            clmvVar.copyOnWrite();
            clmw clmwVar = (clmw) clmvVar.instance;
            clmwVar.c = clmuVar;
            clmwVar.b |= 1;
            clnt clntVarB2 = clnt.b(clmyVar.f);
            if (clntVarB2 == null) {
                clntVarB2 = clnt.UNRECOGNIZED;
            }
            clntVarB2.getClass();
            clmvVar.copyOnWrite();
            clmw clmwVar2 = (clmw) clmvVar.instance;
            clmwVar2.d = clntVarB2.a();
            clmwVar2.b |= 2;
            evsn evsnVarBuild = clmvVar.build();
            evsnVarBuild.getClass();
            clmw clmwVar3 = (clmw) evsnVarBuild;
            clmj clmjVar = clmyVar.c;
            if (clmjVar == null) {
                clmjVar = clmj.a;
            }
            MessageCoreData messageCoreDataQ = clkqVar.a.q(selfIdentityId, conversationIdType, i3, jA, clmwVar3, new baro(clmjVar.c));
            clnt clntVarB3 = clnt.b(clmyVar.f);
            if (clntVarB3 == null) {
                clntVarB3 = clnt.UNRECOGNIZED;
            }
            clntVarB3.getClass();
            clnt clntVar = clntVarB3;
            elpa elpaVar = elpa.END_OF_EMERGENCY;
            ConversationIdType conversationIdType2 = conversationIdType;
            SelfIdentityId selfIdentityId2 = selfIdentityId;
            String strR = bindData.R();
            strR.getClass();
            evvp evvpVar2 = clmyVar.e;
            if (evvpVar2 == null) {
                evvpVar2 = evvp.a;
            }
            evvp evvpVar3 = evvpVar2;
            evvpVar3.getClass();
            Map map = c;
            clnt clntVarB4 = clnt.b(clmyVar.f);
            if (clntVarB4 == null) {
                clntVarB4 = clnt.UNRECOGNIZED;
            }
            Map map2 = (Map) map.get(clntVarB4);
            if (map2 == null) {
                clkoVar = clko.e;
            } else {
                clmu clmuVar2 = clmyVar.d;
                if (clmuVar2 == null) {
                    clmuVar2 = clmu.a;
                }
                clmt clmtVarB = clmt.b(clmuVar2.c);
                if (clmtVarB == null) {
                    clmtVarB = clmt.UNRECOGNIZED;
                }
                clkoVar = (clko) map2.get(clmtVarB);
                if (clkoVar == null) {
                }
            }
            MessageCoreData messageCoreDataA = clkqVar.a(strR, selfIdentityId2, conversationIdType2, evvpVar3, clkoVar);
            selfIdentityId = selfIdentityId2;
            clmhVar.o(conversationIdType2, messageCoreDataQ, clntVar, elpaVar, messageCoreDataA);
            clmhVar = this;
            conversationIdType = conversationIdType2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:115:0x002e */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r0v26. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r13v3. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0202, code lost:
    
        if (r0.a(r2) == r3) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0155, code lost:
    
        if (n(r0, r14, r11, r2) != r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cd, code lost:
    
        if (n(r4, r11, r0, r2) == r3) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01dc  */
    /* JADX WARN: Type inference failed for: r17v0, types: [clmh] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(fcxy fcxyVar) {
        clme clmeVar;
        cloq cloqVar;
        clop clopVarB;
        clnv clnvVar;
        ArrayList arrayList;
        clnv clnvVar2;
        clod clodVar;
        ArrayList arrayList2;
        clnv clnvVar3;
        evtg evtgVar;
        clod clodVar2;
        if (fcxyVar instanceof clme) {
            clmeVar = (clme) fcxyVar;
            int i = clmeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                clmeVar.d = i - Integer.MIN_VALUE;
            } else {
                clmeVar = new clme(this, fcxyVar);
            }
        }
        Object objC = clmeVar.b;
        fcyl fcylVar = fcyl.a;
        ?? r4 = clmeVar.d;
        try {
            switch (r4) {
                case 0:
                    fctl.b(objC);
                    eieu eieuVarH = eiiy.h("OutgoingSatelliteApi.retrieveEmergencyQuestionnaire");
                    clhc clhcVar = this.e;
                    clmeVar.a = eieuVarH;
                    clmeVar.d = 1;
                    objC = clhcVar.c(clmeVar);
                    r4 = eieuVarH;
                    if (objC != fcylVar) {
                        clnv clnvVar4 = (clnv) objC;
                        fczl.a(r4, null);
                        cloqVar = clnvVar4.c;
                        if (cloqVar == null) {
                            cloqVar = cloq.a;
                        }
                        clopVarB = clop.b(cloqVar.c);
                        if (clopVarB == null) {
                            clopVarB = clop.UNRECOGNIZED;
                        }
                        if (clopVarB == clop.SUCCESS) {
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleSatellite");
                            ekrd ekrdVar = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "processPendingWorkItem", 142, "RetrieveQuestionnaireWorkHandler.kt");
                            cloq cloqVar2 = clnvVar4.c;
                            if (cloqVar2 == null) {
                                cloqVar2 = cloq.a;
                            }
                            clop clopVarB2 = clop.b(cloqVar2.c);
                            if (clopVarB2 == null) {
                                clopVarB2 = clop.UNRECOGNIZED;
                            }
                            ekrdVar.t("Failed to retrieve emergency questionnaires from Stargate APK. [status: %s]", clopVarB2);
                            return cbcw.m();
                        }
                        if (!clnvVar4.d.isEmpty() || !clnvVar4.e.isEmpty()) {
                            clox cloxVar = this.p;
                            clmeVar.a = clnvVar4;
                            clmeVar.d = 2;
                            Object objC2 = cloxVar.c(clmeVar);
                            if (objC2 != fcylVar) {
                                clnvVar = clnvVar4;
                                objC = objC2;
                                clod clodVar3 = (clod) objC;
                                evtg evtgVar2 = clnvVar.d;
                                evtgVar2.getClass();
                                arrayList = new ArrayList();
                                for (Object obj : evtgVar2) {
                                    clnz clnzVar = ((clmr) obj).f;
                                    if (clnzVar == null) {
                                        clnzVar = clnz.a;
                                    }
                                    int iA = clny.a(clnzVar.c);
                                    if (iA != 0 && iA == 4) {
                                        arrayList.add(obj);
                                    }
                                }
                                if (true == arrayList.isEmpty()) {
                                    arrayList = null;
                                }
                                if (arrayList != null) {
                                    alqm alqmVarL = this.o.l();
                                    clmeVar.a = clnvVar;
                                    clmeVar.e = clodVar3;
                                    clmeVar.d = 3;
                                    break;
                                }
                                clnvVar2 = clnvVar;
                                clodVar = clodVar3;
                                evtg evtgVar3 = clnvVar2.d;
                                evtgVar3.getClass();
                                arrayList2 = new ArrayList();
                                for (Object obj2 : evtgVar3) {
                                    clnz clnzVar2 = ((clmr) obj2).f;
                                    if (clnzVar2 == null) {
                                        clnzVar2 = clnz.a;
                                    }
                                    int iA2 = clny.a(clnzVar2.c);
                                    if (iA2 != 0 && iA2 == 3) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                if (true == arrayList2.isEmpty()) {
                                    arrayList2 = null;
                                }
                                if (arrayList2 != null) {
                                    cloc clocVarB = cloc.b(clodVar.c);
                                    if (clocVarB == null) {
                                        clocVarB = cloc.UNRECOGNIZED;
                                    }
                                    if (clocVarB == cloc.SESSION_STATUS_DEMO) {
                                        alqm alqmVarM = this.o.m();
                                        clmeVar.a = clnvVar2;
                                        clmeVar.e = clodVar;
                                        clmeVar.d = 4;
                                        break;
                                    } else {
                                        ekrw ekrwVarJ2 = a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleSatellite");
                                        ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "processPendingWorkItem", 179, "RetrieveQuestionnaireWorkHandler.kt")).r("Discarding %d demo questionnaires as emergency demo mode is not active", arrayList2.size());
                                    }
                                }
                                clnvVar3 = clnvVar2;
                                evtgVar = clnvVar3.e;
                                evtgVar.getClass();
                                if (true == evtgVar.isEmpty()) {
                                    evtgVar = null;
                                }
                                if (evtgVar == null) {
                                    alqm alqmVarL2 = this.o.l();
                                    clodVar2 = null;
                                    clmeVar.a = null;
                                    clmeVar.e = null;
                                    clmeVar.d = 5;
                                    if (l(clodVar, evtgVar, alqmVarL2, clmeVar) != fcylVar) {
                                    }
                                } else {
                                    clodVar2 = null;
                                }
                                clow clowVar = this.r;
                                clmeVar.a = clodVar2;
                                clmeVar.e = clodVar2;
                                clmeVar.d = 6;
                                break;
                            }
                        } else {
                            ekrw ekrwVarJ3 = a.j();
                            ekrwVarJ3.X(eksq.a, "BugleSatellite");
                            ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "processPendingWorkItem", 152, "RetrieveQuestionnaireWorkHandler.kt")).q("Retrieved empty emergency questionnaires list from Stargate APK.");
                            return cbcw.i();
                        }
                    }
                    return fcylVar;
                case 1:
                    Closeable closeable = (Closeable) clmeVar.a;
                    fctl.b(objC);
                    r4 = closeable;
                    clnv clnvVar42 = (clnv) objC;
                    fczl.a(r4, null);
                    cloqVar = clnvVar42.c;
                    if (cloqVar == null) {
                    }
                    clopVarB = clop.b(cloqVar.c);
                    if (clopVarB == null) {
                    }
                    if (clopVarB == clop.SUCCESS) {
                    }
                    break;
                case 2:
                    clnvVar = (clnv) clmeVar.a;
                    fctl.b(objC);
                    clod clodVar32 = (clod) objC;
                    evtg evtgVar22 = clnvVar.d;
                    evtgVar22.getClass();
                    arrayList = new ArrayList();
                    while (r13.hasNext()) {
                    }
                    if (true == arrayList.isEmpty()) {
                    }
                    if (arrayList != null) {
                    }
                    clnvVar2 = clnvVar;
                    clodVar = clodVar32;
                    evtg evtgVar32 = clnvVar2.d;
                    evtgVar32.getClass();
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    if (true == arrayList2.isEmpty()) {
                    }
                    if (arrayList2 != null) {
                    }
                    clnvVar3 = clnvVar2;
                    evtgVar = clnvVar3.e;
                    evtgVar.getClass();
                    if (true == evtgVar.isEmpty()) {
                    }
                    if (evtgVar == null) {
                    }
                    clow clowVar2 = this.r;
                    clmeVar.a = clodVar2;
                    clmeVar.e = clodVar2;
                    clmeVar.d = 6;
                    break;
                case 3:
                    clodVar = clmeVar.e;
                    clnvVar2 = (clnv) clmeVar.a;
                    fctl.b(objC);
                    evtg evtgVar322 = clnvVar2.d;
                    evtgVar322.getClass();
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    if (true == arrayList2.isEmpty()) {
                    }
                    if (arrayList2 != null) {
                    }
                    clnvVar3 = clnvVar2;
                    evtgVar = clnvVar3.e;
                    evtgVar.getClass();
                    if (true == evtgVar.isEmpty()) {
                    }
                    if (evtgVar == null) {
                    }
                    clow clowVar22 = this.r;
                    clmeVar.a = clodVar2;
                    clmeVar.e = clodVar2;
                    clmeVar.d = 6;
                    break;
                case 4:
                    clodVar = clmeVar.e;
                    clnvVar3 = (clnv) clmeVar.a;
                    fctl.b(objC);
                    evtgVar = clnvVar3.e;
                    evtgVar.getClass();
                    if (true == evtgVar.isEmpty()) {
                    }
                    if (evtgVar == null) {
                    }
                    clow clowVar222 = this.r;
                    clmeVar.a = clodVar2;
                    clmeVar.e = clodVar2;
                    clmeVar.d = 6;
                    break;
                case 5:
                    fctl.b(objC);
                    clodVar2 = null;
                    clow clowVar2222 = this.r;
                    clmeVar.a = clodVar2;
                    clmeVar.e = clodVar2;
                    clmeVar.d = 6;
                    break;
                case 6:
                    fctl.b(objC);
                    return cbcw.i();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(clod clodVar, List list, alqm alqmVar, fcxy fcxyVar) throws Throwable {
        clmg clmgVar;
        List<clmr> list2;
        Object objK;
        clmh clmhVar = this;
        alqm alqmVar2 = alqmVar;
        if (fcxyVar instanceof clmg) {
            clmgVar = (clmg) fcxyVar;
            int i = clmgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                clmgVar.d = i - Integer.MIN_VALUE;
            } else {
                clmgVar = new clmg(clmhVar, fcxyVar);
            }
        }
        Object obj = clmgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = clmgVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (list.isEmpty()) {
                throw new IllegalArgumentException("emergencyQuestionnaires must not be empty!");
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/questionnaireretriever/RetrieveQuestionnaireWorkHandler", "processQuestionnaires", 217, "RetrieveQuestionnaireWorkHandler.kt")).r("Retrieved %d emergency questionnaires.", list.size());
            list2 = list;
            clmgVar.a = list2;
            clmgVar.e = (alqk) alqmVar2;
            clmgVar.d = 1;
            objK = clmhVar.k(alqmVar2, clodVar, clmgVar);
            if (objK == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            alqmVar2 = clmgVar.e;
            Object obj2 = clmgVar.a;
            fctl.b(obj);
            objK = obj;
            list2 = obj2;
        }
        alqm alqmVar3 = alqmVar2;
        clmb clmbVar = (clmb) objK;
        ConversationIdType conversationIdType = clmbVar.a;
        SelfIdentityId selfIdentityId = clmbVar.b;
        ParticipantsTable.BindData bindData = clmbVar.c;
        for (clmr clmrVar : list2) {
            cllj clljVar = clmhVar.f;
            clmrVar.getClass();
            alqmVar3.getClass();
            evvp evvpVar = clmrVar.e;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            long epochMilli = evxd.d(evvpVar).toEpochMilli();
            evtg<clmq> evtgVar = clmrVar.d;
            evtgVar.getClass();
            StringBuilder sb = new StringBuilder();
            if (alpd.b(alqmVar3.n())) {
                sb.append(clljVar.a.getString(R.string.satellite_questionnaire_header_demo));
            } else {
                sb.append(clljVar.a.getString(R.string.satellite_questionnaire_header));
            }
            for (clmq clmqVar : evtgVar) {
                sb.append("\n • ");
                sb.append(clmqVar.c);
                sb.append(" - ");
                sb.append(clmqVar.d);
            }
            String string = sb.toString();
            clmj clmjVar = clmrVar.c;
            if (clmjVar == null) {
                clmjVar = clmj.a;
            }
            bveg bvegVar = clljVar.b;
            ConversationIdType conversationIdType2 = conversationIdType;
            MessageCoreData messageCoreDataR = bvegVar.r(selfIdentityId, conversationIdType2, epochMilli, string, new baro(clmjVar.c));
            clnt clntVar = clnt.OUTCOME_SUCCESS;
            elpa elpaVar = elpa.QUESTIONNAIRE;
            SelfIdentityId selfIdentityId2 = selfIdentityId;
            String strR = bindData.R();
            strR.getClass();
            evvp evvpVar2 = clmrVar.e;
            if (evvpVar2 == null) {
                evvpVar2 = evvp.a;
            }
            evvpVar2.getClass();
            MessageCoreData messageCoreDataK = bvegVar.k(strR, selfIdentityId2, conversationIdType2, 239, evxd.d(evvpVar2).toEpochMilli(), clljVar.a.getString(R.string.satellite_messaging_conversation_tombstone_text));
            selfIdentityId = selfIdentityId2;
            conversationIdType = conversationIdType2;
            clmhVar.o(conversationIdType, messageCoreDataR, clntVar, elpaVar, messageCoreDataK);
            clmhVar = this;
        }
        return fctx.a;
    }
}
