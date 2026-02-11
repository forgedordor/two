package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import io.grpc.Status;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clkd {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteMessageProcessor");
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteMessageProcessor");
    public final fcyh a;
    private final bveg d;
    private final bbdl e;
    private final bauh f;
    private final fcsu g;
    private final clpm h;
    private final clhq i;
    private final alrj j;
    private final clox k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final cogw o;
    private final bbfn p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clkd(bveg bvegVar, bbdl bbdlVar, bauh bauhVar, fcsu fcsuVar, clpm clpmVar, fcyh fcyhVar, clhq clhqVar, alrj alrjVar, clox cloxVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cogw cogwVar, bbfn bbfnVar) {
        bvegVar.getClass();
        bbdlVar.getClass();
        bauhVar.getClass();
        fcsuVar.getClass();
        fcyhVar.getClass();
        alrjVar.getClass();
        cloxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        cogwVar.getClass();
        bbfnVar.getClass();
        this.d = bvegVar;
        this.e = bbdlVar;
        this.f = bauhVar;
        this.g = fcsuVar;
        this.h = clpmVar;
        this.a = fcyhVar;
        this.i = clhqVar;
        this.j = alrjVar;
        this.k = cloxVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.n = fcsuVar4;
        this.o = cogwVar;
        this.p = bbfnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(clng clngVar, alqm alqmVar, fcxy fcxyVar) throws Throwable {
        cljz cljzVar;
        clhq clhqVar;
        if (fcxyVar instanceof cljz) {
            cljzVar = (cljz) fcxyVar;
            int i = cljzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cljzVar.c = i - Integer.MIN_VALUE;
            } else {
                cljzVar = new cljz(this, fcxyVar);
            }
        }
        Object objE = cljzVar.a;
        Object obj = fcyl.a;
        int i2 = cljzVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            clhq clhqVar2 = this.i;
            cljzVar.d = clhqVar2;
            cljzVar.e = (alqk) alqmVar;
            cljzVar.c = 1;
            Object objB = b(clngVar, cljzVar);
            if (objB != obj) {
                objE = objB;
                clhqVar = clhqVar2;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            ConversationIdType conversationIdTypeC = ((bojh) objE).C();
            conversationIdTypeC.getClass();
            return conversationIdTypeC;
        }
        alqmVar = cljzVar.e;
        clhqVar = cljzVar.d;
        fctl.b(objE);
        cljzVar.d = null;
        cljzVar.e = null;
        cljzVar.c = 2;
        objE = clhqVar.e(alqmVar, (clod) objE, cljzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(clng clngVar, fcxy fcxyVar) throws Throwable {
        clka clkaVar;
        if (fcxyVar instanceof clka) {
            clkaVar = (clka) fcxyVar;
            int i = clkaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkaVar.c = i - Integer.MIN_VALUE;
            } else {
                clkaVar = new clka(this, fcxyVar);
            }
        }
        Object objC = clkaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clkaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            clox cloxVar = this.k;
            clkaVar.d = clngVar;
            clkaVar.c = 1;
            objC = cloxVar.c(clkaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            clngVar = clkaVar.d;
            fctl.b(objC);
        }
        clod clodVar = (clod) objC;
        clnz clnzVar = (clngVar.c == 2 ? (clmm) clngVar.d : clmm.a).e;
        if (clnzVar == null) {
            clnzVar = clnz.a;
        }
        int iA = clny.a(clnzVar.c);
        if (iA != 0 && iA == 3) {
            cloc clocVarB = cloc.b(clodVar.c);
            if (clocVarB == null) {
                clocVarB = cloc.UNRECOGNIZED;
            }
            if (clocVarB != cloc.SESSION_STATUS_DEMO) {
                Status status = Status.e;
                clmj clmjVar = clngVar.e;
                if (clmjVar == null) {
                    clmjVar = clmj.a;
                }
                String str = clmjVar.c;
                cloc clocVarB2 = cloc.b(clodVar.c);
                if (clocVarB2 == null) {
                    clocVarB2 = cloc.UNRECOGNIZED;
                }
                throw status.withDescription("Discarding datagram[id:" + str + "] because it is an incoming emergency demo message and the session status is: " + clocVarB2.name()).asException();
            }
        }
        return clodVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(clng clngVar, fcxy fcxyVar) throws Throwable {
        clkc clkcVar;
        Object objA;
        baro baroVar;
        clng clngVar2 = clngVar;
        if (fcxyVar instanceof clkc) {
            clkcVar = (clkc) fcxyVar;
            int i = clkcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                clkcVar.d = i - Integer.MIN_VALUE;
            } else {
                clkcVar = new clkc(this, fcxyVar);
            }
        }
        Object objA2 = clkcVar.b;
        Object obj = fcyl.a;
        int i2 = clkcVar.d;
        if (i2 == 0) {
            fctl.b(objA2);
            if ((clngVar2.c == 2 ? (clmm) clngVar2.d : clmm.a).c == null) {
                throw new IllegalArgumentException("EmergencyMessage has text null");
            }
            String str = (clngVar2.c == 2 ? (clmm) clngVar2.d : clmm.a).c;
            str.getClass();
            if (str.length() <= 0) {
                throw new IllegalArgumentException("EmergencyMessage has an empty text field!");
            }
            clmj clmjVar = clngVar2.e;
            if (clmjVar == null) {
                clmjVar = clmj.a;
            }
            if (clmjVar.c == null) {
                throw new IllegalArgumentException("EmergencyMessage needs to contain the datagramId");
            }
            clmj clmjVar2 = clngVar2.e;
            if (clmjVar2 == null) {
                clmjVar2 = clmj.a;
            }
            String str2 = clmjVar2.c;
            str2.getClass();
            baro baroVar2 = new baro(str2);
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("isDuplicateSatelliteMessage");
            brec brecVar = new brec();
            brecVar.U(baroVar2);
            brdrVarD.k(new brdv(brecVar));
            if (brdrVarD.b().U()) {
                throw Status.e.withDescription(a.a(str2, "The satellite message with datagramId:[", "] already exists")).asException();
            }
            clnz clnzVar = (clngVar2.c == 2 ? (clmm) clngVar2.d : clmm.a).e;
            if (clnzVar == null) {
                clnzVar = clnz.a;
            }
            int iA = clny.a(clnzVar.c);
            alqm alqmVarM = (iA != 0 && iA == 3) ? this.j.m() : this.j.l();
            objA = this.i.a(alqmVarM);
            clkcVar.e = clngVar2;
            clkcVar.f = baroVar2;
            clkcVar.a = objA;
            clkcVar.d = 1;
            objA2 = a(clngVar2, alqmVarM, clkcVar);
            if (objA2 == obj) {
                return obj;
            }
            baroVar = baroVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = clkcVar.a;
            baro baroVar3 = clkcVar.f;
            clng clngVar3 = clkcVar.e;
            fctl.b(objA2);
            objA = obj2;
            clngVar2 = clngVar3;
            baroVar = baroVar3;
        }
        ConversationIdType conversationIdType = (ConversationIdType) objA2;
        evvp evvpVar = clngVar2.f;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        cogw cogwVar = this.o;
        Instant instantD = evxd.d(evvpVar);
        Instant instantF = cogwVar.f();
        instantF.getClass();
        String str3 = (clngVar2.c == 2 ? (clmm) clngVar2.d : clmm.a).c;
        str3.getClass();
        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) objA;
        String strR = bindData.R();
        strR.getClass();
        bveg bvegVar = this.d;
        bbdl bbdlVar = this.e;
        MessageCoreData messageCoreDataN = bvegVar.n(strR, bbdlVar.d().f(), conversationIdType, instantD.toEpochMilli(), instantF.toEpochMilli(), str3, baroVar);
        messageCoreDataN.bz(((bwwe) this.n.b()).g(conversationIdType));
        Object objA3 = this.h.a(messageCoreDataN);
        if (fctk.d(objA3)) {
            Uri uri = (Uri) objA3;
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.ac, messageCoreDataN.B());
            ekrdVar.X(cqnc.ab, uri);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteMessageProcessor", "processIncomingMessageInternal", 118, "IncomingSatelliteMessageProcessor.kt")).q("Successfully inserted incoming satellite message in telephony DB");
            messageCoreDataN.bD(uri);
        }
        if (this.f.a(messageCoreDataN).c()) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ;
            ekrdVar2.X(cqnc.ac, messageCoreDataN.B());
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteMessageProcessor", "insertToBugleDatabaseAndNotifyUI", 250, "IncomingSatelliteMessageProcessor.kt")).q("Failed to insert the incoming satellite message into Bugle DB");
        } else {
            ekrw ekrwVarH2 = b.h();
            ekrwVarH2.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
            ekrdVar3.X(cqnc.ac, messageCoreDataN.B());
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteMessageProcessor", "insertToBugleDatabaseAndNotifyUI", 255, "IncomingSatelliteMessageProcessor.kt")).q("Successfully inserted incoming satellite message into Bugle DB");
        }
        this.p.b(conversationIdType, bindData, messageCoreDataN);
        ((baqi) this.m.b()).e(conversationIdType, messageCoreDataN.C(), new Long(messageCoreDataN.o()), bvdk.UNARCHIVED, false);
        ajhd ajhdVar = (ajhd) this.g.b();
        int iE = bbdlVar.d().e();
        elof elofVar = (elof) elpg.b.createBuilder();
        elofVar.copyOnWrite();
        elpg elpgVar = (elpg) elofVar.instance;
        elpgVar.i = 2;
        elpgVar.c = 2 | elpgVar.c;
        elpa elpaVar = elpa.SOS_MESSAGE;
        elofVar.copyOnWrite();
        elpg elpgVar2 = (elpg) elofVar.instance;
        elpgVar2.ay = elpaVar.e;
        elpgVar2.e |= 65536;
        boolean zCM = messageCoreDataN.cM();
        elofVar.copyOnWrite();
        elpg elpgVar3 = (elpg) elofVar.instance;
        elpgVar3.d |= 1073741824;
        elpgVar3.ag = zCM;
        ajhdVar.H(messageCoreDataN, iE, elofVar);
        ekrw ekrwVarH3 = c.h();
        ekrwVarH3.X(eksq.a, "BugleNotifications");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteMessageProcessor", "processIncomingMessageInternal", 154, "IncomingSatelliteMessageProcessor.kt")).q("Creating notification from IncomingSatelliteMessageProcessor");
        ((cgpi) this.l.b()).b(conversationIdType, Duration.ofMillis(messageCoreDataN.o()), messageCoreDataN.cM());
        return fctx.a;
    }
}
