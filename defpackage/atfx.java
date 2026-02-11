package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.android.rcs.client.messaging.data.AutoValue_ContentType;
import com.google.android.rcs.client.messaging.data.ContentType;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atfx implements atgt {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor");
    private final aqzv A;
    private final fcsu B;
    private final ains C;
    private final aqzt D;
    private final aqza E;
    private final aqzz F;
    private final arag G;
    private final aral H;
    private final aqzx I;
    private final aqzn J;
    private final fcsu K;
    private final arac L;
    private final atjm M;
    public final fdjx b;
    public final atjz c;
    public final fcsu d;
    public final cqsu e;
    public final ConcurrentMap f;
    public final dqsn g;
    public final cqtc h;
    public final fcsu i;
    public final atjo j;
    public final cqmz k;
    public final araa l;
    public final aqzy m;
    private final fcyh n;
    private final fcyh o;
    private final atho p;
    private final atew q;
    private final atje r;
    private final atih s;
    private final athw t;
    private final atip u;
    private final atfa v;
    private final athb w;
    private final cogw x;
    private final coii y;
    private final bxfu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atfx(fdjx fdjxVar, fdjx fdjxVar2, fcyh fcyhVar, fcyh fcyhVar2, atho athoVar, atew atewVar, atjm atjmVar, atje atjeVar, atih atihVar, athw athwVar, atip atipVar, atfa atfaVar, athb athbVar, atjz atjzVar, fcsu fcsuVar, cqsu cqsuVar, cogw cogwVar, ConcurrentMap concurrentMap, dqsn dqsnVar, cqtc cqtcVar, fcsu fcsuVar2, atjo atjoVar, coii coiiVar, bxfu bxfuVar, aqzv aqzvVar, fcsu fcsuVar3, ains ainsVar, cqmz cqmzVar, aqzt aqztVar, aqza aqzaVar, aqzz aqzzVar, arag aragVar, aral aralVar, aqzx aqzxVar, aqzn aqznVar, araa araaVar, aqzy aqzyVar, fcsu fcsuVar4, arac aracVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        atjzVar.getClass();
        fcsuVar.getClass();
        cqsuVar.getClass();
        cogwVar.getClass();
        concurrentMap.getClass();
        dqsnVar.getClass();
        cqtcVar.getClass();
        fcsuVar2.getClass();
        coiiVar.getClass();
        bxfuVar.getClass();
        aqzvVar.getClass();
        fcsuVar3.getClass();
        ainsVar.getClass();
        cqmzVar.getClass();
        aqztVar.getClass();
        aragVar.getClass();
        aralVar.getClass();
        aqznVar.getClass();
        fcsuVar4.getClass();
        aracVar.getClass();
        this.b = fdjxVar;
        this.n = fcyhVar;
        this.o = fcyhVar2;
        this.p = athoVar;
        this.q = atewVar;
        this.M = atjmVar;
        this.r = atjeVar;
        this.s = atihVar;
        this.t = athwVar;
        this.u = atipVar;
        this.v = atfaVar;
        this.w = athbVar;
        this.c = atjzVar;
        this.d = fcsuVar;
        this.e = cqsuVar;
        this.x = cogwVar;
        this.f = concurrentMap;
        this.g = dqsnVar;
        this.h = cqtcVar;
        this.i = fcsuVar2;
        this.j = atjoVar;
        this.y = coiiVar;
        this.z = bxfuVar;
        this.A = aqzvVar;
        this.B = fcsuVar3;
        this.C = ainsVar;
        this.k = cqmzVar;
        this.D = aqztVar;
        this.E = aqzaVar;
        this.F = aqzzVar;
        this.G = aragVar;
        this.H = aralVar;
        this.I = aqzxVar;
        this.J = aqznVar;
        this.l = araaVar;
        this.m = aqzyVar;
        this.K = fcsuVar4;
        this.L = aracVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object m(atfx atfxVar, atha athaVar, boolean z, boolean z2, long j, boolean z3, long j2, fcxy fcxyVar) throws Throwable {
        return atfxVar.n(athaVar, z, z2, j, z3, false, "video/avc", null, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    private final Object o(MessagePartCoreData messagePartCoreData, fcxy fcxyVar) throws Throwable {
        if (!messagePartCoreData.bp() || messagePartCoreData.R() == null) {
            return false;
        }
        if (messagePartCoreData.bj()) {
            String strR = messagePartCoreData.R();
            strR.getClass();
            ContentType contentTypeF = auby.f(strR);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "shouldResizeMessagePart", 916, "FileTransferProcessor.kt")).D("Original content type: %s. Resolved content type: %s", messagePartCoreData.R(), contentTypeF);
            return k(contentTypeF, fcxyVar);
        }
        if (messagePartCoreData.bx()) {
            Uri uriT = messagePartCoreData.t();
            uriT.getClass();
            return p(uriT, fcxyVar);
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleFileTransfer");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "shouldResizeMessagePart", 926, "FileTransferProcessor.kt")).q("Attachment is neither image nor video so no resizing.");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object p(Uri uri, fcxy fcxyVar) {
        return fdin.a(this.n, new atfr(this, uri, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(athk athkVar, final atha athaVar, atii atiiVar) throws Throwable {
        this.C.c("Bugle.FileProcessing.Starts");
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrz ekrzVar = coie.j;
        athh athhVar = athaVar.b;
        ekrdVar.X(ekrzVar, athhVar);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "startPipeline", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "FileTransferProcessor.kt")).I("Adding processing pipeline to in progress map. Processing request: contentUri = %s, contentType = %s, encryptionProtocol = %s.", atiiVar.a, atiiVar.b, Long.valueOf(cbqy.a(atiiVar.k)));
        fdlt fdltVar = new fdlt(null);
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        fdkf fdkfVarB = fdin.b(this.b, eicg.a(fcyiVar), fdjzVar, new atfs(null, this, fdltVar, athaVar, athhVar, athkVar, atiiVar));
        if (this.l.a()) {
            fdkfVarB.hK(new fdap() { // from class: atfb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) throws Throwable {
                    Throwable th = (Throwable) obj;
                    if (th != null) {
                        atha athaVar2 = athaVar;
                        if (!(th instanceof CancellationException)) {
                            atfx atfxVar = this.a;
                            if (!((eoth) ((aqxx) atfxVar.m).a.b()).a("bugle.log_file_processing_event_when_pipeline_fails_with_exception")) {
                                throw th;
                            }
                            atjp atjpVar = athaVar2.e;
                            atjpVar.m = 7;
                            atfxVar.j.a(athaVar2.b, Long.valueOf(atjpVar.c), atjpVar);
                            throw th;
                        }
                        ekrw ekrwVarH2 = atfx.a.h();
                        ekrwVarH2.X(eksq.a, "BugleFileTransfer");
                        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                        ekrdVar2.X(coie.j, athaVar2.b);
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "handleInvokeOnCompletion", 284, "FileTransferProcessor.kt")).q("Pipeline execution was cancelled.");
                    }
                    return fctx.a;
                }
            });
            fdltVar.R(fctx.a);
        }
        this.f.put(athhVar, new athf(athkVar, athaVar, fdkfVarB));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean r(MessageCoreData messageCoreData) {
        int[] iArrDn = MessageData.dn();
        int iK = messageCoreData.k();
        int i = 0;
        while (true) {
            if (i >= 5) {
                break;
            }
            if (iK != iArrDn[i]) {
                i++;
            } else if (i >= 0) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.Z(eksk.MEDIUM);
                ekrdVar.X(cqnc.b, messageCoreData.C());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "isMessageInSuccessfulOutgoingStatus", 955, "FileTransferProcessor.kt")).r("The message was already marked with one of the successful statuses (status = %s). Skipping processing.", messageCoreData.k());
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atgt
    public final Object a(athh athhVar, fcxy fcxyVar) {
        athf athfVar = (athf) this.f.get(athhVar);
        if (athfVar == null) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "cancelProcessing", 858, "FileTransferProcessor.kt")).q("Processing id missing from map while cancelling processing.");
            return fctx.a;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
        ekrdVar2.X(coie.j, athhVar);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "cancelProcessing", 861, "FileTransferProcessor.kt")).q("Cancelling processing.");
        Object objA = fdin.a(eicg.a(this.n), new atfc(null, athfVar, this, athhVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContentType contentType, Uri uri, fcxy fcxyVar) throws Throwable {
        atfg atfgVar;
        if (fcxyVar instanceof atfg) {
            atfgVar = (atfg) fcxyVar;
            int i = atfgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfgVar.c = i - Integer.MIN_VALUE;
            } else {
                atfgVar = new atfg(this, fcxyVar);
            }
        }
        Object objA = atfgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atfgVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (le.z(contentType.toString())) {
                return true;
            }
            if (!le.m(contentType.toString())) {
                return false;
            }
            fcyh fcyhVarA = eicg.a(this.n);
            atff atffVar = new atff(null, this, contentType, uri);
            atfgVar.c = 1;
            objA = fdin.a(fcyhVarA, atffVar, atfgVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return Boolean.valueOf(!((Boolean) objA).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v17, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atfi atfiVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof atfi) {
            atfiVar = (atfi) fcxyVar;
            int i = atfiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfiVar.d = i - Integer.MIN_VALUE;
            } else {
                atfiVar = new atfi(this, fcxyVar);
            }
        }
        Object objA = atfiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = atfiVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            messageCoreData.aW(this.x.f().toEpochMilli(), comc.UPLOAD);
            if (this.J.a() && ((cmoi) this.K.b()).c(messageCoreData.F()) != null) {
                ekrw ekrwVarG = a.g();
                ekrwVarG.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarG;
                ekrdVar.X(cqnc.b, messageCoreData.C());
                ekrz ekrzVar = coie.j;
                MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
                ekrdVar.X(ekrzVar, messagePartCoreDataH != null ? messagePartCoreDataH.z() : null);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "markMessageInProgress", 523, "FileTransferProcessor.kt")).q("Skipping updating message in DB because of early send.");
                return fctx.a;
            }
            fcyh fcyhVarA = eicg.a(this.o);
            atfh atfhVar = new atfh(null, this, messageCoreData);
            atfiVar.a = messageCoreData;
            atfiVar.d = 1;
            objA = fdin.a(fcyhVarA, atfhVar, atfiVar);
            messageCoreData2 = messageCoreData;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = atfiVar.a;
            fctl.b(objA);
            messageCoreData2 = obj;
        }
        if (((Boolean) objA).booleanValue()) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar2 = (ekrd) ekrwVarH;
            ekrdVar2.X(cqnc.b, messageCoreData2.C());
            ekrz ekrzVar2 = coie.j;
            MessagePartCoreData messagePartCoreDataH2 = messageCoreData2.H();
            ekrdVar2.X(ekrzVar2, messagePartCoreDataH2 != null ? messagePartCoreDataH2.z() : null);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "markMessageInProgress", 535, "FileTransferProcessor.kt")).q("File transfer starting. Marked message in progress.");
        } else {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar3 = (ekrd) ekrwVarJ;
            ekrdVar3.X(cqnc.b, messageCoreData2.C());
            ekrz ekrzVar3 = coie.j;
            MessagePartCoreData messagePartCoreDataH3 = messageCoreData2.H();
            ekrdVar3.X(ekrzVar3, messagePartCoreDataH3 != null ? messagePartCoreDataH3.z() : null);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "markMessageInProgress", 541, "FileTransferProcessor.kt")).q("File transfer starting. Failed to mark message in progress.");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e8, code lost:
    
        if (defpackage.fdxs.c(r11, r0) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atgt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(athh athhVar, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atfj atfjVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof atfj) {
            atfjVar = (atfj) fcxyVar;
            int i = atfjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfjVar.d = i - Integer.MIN_VALUE;
            } else {
                atfjVar = new atfj(this, fcxyVar);
            }
        }
        Object obj = atfjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = atfjVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            athf athfVar = (athf) this.f.get(athhVar);
            if (athfVar != null) {
                if (((aqzr) this.B.b()).a()) {
                    athfVar.b.e.d = true;
                }
                athk athkVar = athfVar.a;
                atfjVar.e = athhVar;
                atfjVar.a = messageCoreData;
                atfjVar.d = 1;
                messageCoreData2 = messageCoreData;
                if (athkVar.g(atfjVar) != fcylVar) {
                }
                return fcylVar;
            }
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "pauseProcessing", 574, "FileTransferProcessor.kt")).q("Processing id missing from map while pausing processing.");
            messageCoreData2 = messageCoreData;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = atfjVar.a;
            athhVar = atfjVar.e;
            fctl.b(obj);
            messageCoreData2 = obj2;
        }
        final athh athhVar2 = athhVar;
        final MessageCoreData messageCoreData3 = messageCoreData2;
        final coii coiiVar = this.y;
        final long epochMilli = coiiVar.d.f().toEpochMilli();
        messageCoreData3.aV(epochMilli, comc.UPLOAD);
        eksl ekslVar = (eksl) coii.a.h();
        ekslVar.X(coie.j, athhVar2);
        ekslVar.X(cqnc.b, messageCoreData3.C());
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/transfer/FileTransferPausedCallbackHandler", "markMessagePaused", 69, "FileTransferPausedCallbackHandler.java")).q("File transfer paused. Marking message paused.");
        eiju eijuVarF = eijx.f(new Runnable() { // from class: coif
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                baxe baxeVar = (baxe) coiiVar.c.b();
                MessageCoreData messageCoreData4 = messageCoreData3;
                ConversationIdType conversationIdTypeA = messageCoreData4.A();
                MessageIdType messageIdTypeC = messageCoreData4.C();
                String[] strArr = MessagesTable.a;
                brdu brduVar = new brdu();
                brduVar.ap("updateFileTransferMessagePaused");
                brduVar.O(epochMilli);
                brduVar.U(messageCoreData4.k());
                if (baxeVar.V(conversationIdTypeA, messageIdTypeC, brduVar)) {
                    return;
                }
                athh athhVar3 = athhVar2;
                eksl ekslVar2 = (eksl) coii.a.j();
                ekslVar2.X(coie.j, athhVar3);
                ekslVar2.X(cqnc.b, messageCoreData4.C());
                ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/transfer/FileTransferPausedCallbackHandler", "markMessagePaused", 88, "FileTransferPausedCallbackHandler.java")).q("Failed to update message status for paused message.");
            }
        }, coiiVar.b);
        eijuVarF.getClass();
        atfjVar.e = null;
        atfjVar.a = null;
        atfjVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(athj athjVar, fcxy fcxyVar) {
        atfk atfkVar;
        athh athhVarC;
        atha athaVar;
        long j;
        Uri uri;
        boolean z;
        atfx atfxVar;
        ContentType contentType;
        athj athjVar2;
        atha athaVar2;
        Object objP;
        atha athaVar3;
        Uri uri2;
        long j2;
        ContentType contentType2;
        long j3;
        Uri uri3;
        atha athaVar4;
        ?? r1;
        Object objB;
        atfx atfxVar2;
        athh athhVar;
        athj athjVar3;
        Uri uri4;
        Object obj;
        ContentType contentType3;
        long j4;
        atha athaVar5;
        atha athaVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN;
        athj athjVar4;
        ContentType contentType4;
        Object obj2;
        athh athhVar2;
        atha athaVar7;
        if (fcxyVar instanceof atfk) {
            atfkVar = (atfk) fcxyVar;
            int i = atfkVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfkVar.g = i - Integer.MIN_VALUE;
            } else {
                atfkVar = new atfk(this, fcxyVar);
            }
        }
        atfk atfkVar2 = atfkVar;
        Object obj3 = atfkVar2.e;
        fcyl fcylVar = fcyl.a;
        int i2 = atfkVar2.g;
        if (i2 == 0) {
            fctl.b(obj3);
            fcsu fcsuVar = this.w.a;
            athhVarC = athg.c();
            athe atheVar = (athe) fcsuVar.b();
            atheVar.getClass();
            athaVar = new atha(atheVar, athhVarC, null, 0);
            aubq aubqVar = athjVar.g;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            athaVar.d = aubqVar;
            athaVar.e.a(2);
            j = athjVar.e;
            if (j <= 0) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(coie.j, athhVarC);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "preprocess", 157, "FileTransferProcessor.kt")).q("Max file size bytes is not set in the processing request.");
                j = 104857600;
            }
            String str = athjVar.c;
            str.getClass();
            uri = Uri.parse(str);
            aubx aubxVar = athjVar.d;
            if (aubxVar == null) {
                aubxVar = aubx.a;
            }
            aubxVar.getClass();
            ContentType contentTypeD = auby.d(aubxVar);
            z = false;
            if (athjVar.h) {
                atfkVar2.h = athjVar;
                atfkVar2.i = athhVarC;
                atfkVar2.j = athaVar;
                atfkVar2.a = uri;
                atfkVar2.m = (AutoValue_ContentType) contentTypeD;
                atfkVar2.k = this;
                atfkVar2.l = athaVar;
                atfkVar2.b = j;
                atfkVar2.g = 1;
                if (!le.m(contentTypeD.toString()) && !le.z(contentTypeD.toString())) {
                    objP = false;
                } else if (le.m(contentTypeD.toString())) {
                    objP = k(contentTypeD, atfkVar2);
                } else if (le.z(contentTypeD.toString())) {
                    objP = p(uri, atfkVar2);
                } else {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleFileTransfer");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "shouldResizeDraftAttachment", 900, "FileTransferProcessor.kt")).q("Attachment is neither image nor video so no resizing.");
                    objP = false;
                }
                if (objP != fcylVar) {
                    atfxVar = this;
                    athaVar3 = athaVar;
                    athjVar2 = athjVar;
                    athaVar2 = athaVar3;
                    uri2 = uri;
                    obj3 = objP;
                    j2 = j;
                    contentType2 = contentTypeD;
                }
                return fcylVar;
            }
            atfxVar = this;
            contentType = contentTypeD;
            athjVar2 = athjVar;
            athaVar2 = athaVar;
            long j5 = j;
            contentType2 = contentType;
            j3 = j5;
            uri3 = uri;
            athaVar3 = athaVar;
            athaVar4 = athaVar2;
            r1 = z;
            atfkVar2.h = athjVar2;
            atfkVar2.i = athhVarC;
            atfkVar2.j = athaVar3;
            atfkVar2.a = uri3;
            atfkVar2.m = (AutoValue_ContentType) contentType2;
            atfkVar2.k = atfxVar;
            atfkVar2.l = athaVar4;
            atfkVar2.b = j3;
            atfkVar2.d = r1;
            atfkVar2.c = j3;
            atfkVar2.g = 2;
            objB = b(contentType2, uri3, atfkVar2);
            if (objB != fcylVar) {
                atfxVar2 = atfxVar;
                athhVar = athhVarC;
                athjVar3 = athjVar2;
                uri4 = uri3;
                atha athaVar8 = athaVar4;
                obj = objB;
                contentType3 = contentType2;
                j4 = j3;
                athaVar5 = athaVar3;
                athaVar6 = athaVar8;
                z2 = r1;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (athjVar3.f) {
                }
                z3 = z;
                z4 = true;
                if (z4 == z2) {
                }
                String str2 = athjVar3.i;
                str2.getClass();
                Boolean boolValueOf = Boolean.valueOf(athjVar3.k);
                atfkVar2.h = athjVar3;
                atfkVar2.i = athhVar;
                atfkVar2.j = athaVar5;
                atfkVar2.a = uri4;
                atfkVar2.m = (AutoValue_ContentType) contentType3;
                atfkVar2.k = null;
                atfkVar2.l = null;
                atfkVar2.g = 3;
                atha athaVar9 = athaVar5;
                athj athjVar5 = athjVar3;
                boolean z5 = z3;
                athh athhVar3 = athhVar;
                objN = atfxVar2.n(athaVar6, false, z, j4, zBooleanValue, z5, str2, boolValueOf, atfkVar2);
                if (objN != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AutoValue_ContentType autoValue_ContentType = atfkVar2.m;
                obj2 = atfkVar2.a;
                athaVar7 = atfkVar2.j;
                athhVar2 = atfkVar2.i;
                athjVar4 = atfkVar2.h;
                fctl.b(obj3);
                contentType4 = autoValue_ContentType;
                athaVar7.getClass();
                cbqz cbqzVar = cbqz.a;
                q((athk) obj3, athaVar7, new atii((Uri) obj2, contentType4, null, null, null, null, null, null, null, null, new cbqz(athjVar4.j), null, 3068));
                return athhVar2;
            }
            j4 = atfkVar2.c;
            ?? r12 = atfkVar2.d;
            atha athaVar10 = atfkVar2.l;
            atfx atfxVar3 = atfkVar2.k;
            AutoValue_ContentType autoValue_ContentType2 = atfkVar2.m;
            ?? r13 = atfkVar2.a;
            atha athaVar11 = atfkVar2.j;
            athh athhVar4 = atfkVar2.i;
            athjVar3 = atfkVar2.h;
            fctl.b(obj3);
            z = false;
            athaVar5 = athaVar11;
            atfxVar2 = atfxVar3;
            uri4 = r13;
            athhVar = athhVar4;
            athaVar6 = athaVar10;
            obj = obj3;
            contentType3 = autoValue_ContentType2;
            z2 = r12;
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            if (athjVar3.f || (athjVar3.b & 16) == 0) {
                z3 = z;
                z4 = true;
            } else {
                z4 = true;
                z3 = true;
            }
            if (z4 == z2) {
                z = z4;
            }
            String str22 = athjVar3.i;
            str22.getClass();
            Boolean boolValueOf2 = Boolean.valueOf(athjVar3.k);
            atfkVar2.h = athjVar3;
            atfkVar2.i = athhVar;
            atfkVar2.j = athaVar5;
            atfkVar2.a = uri4;
            atfkVar2.m = (AutoValue_ContentType) contentType3;
            atfkVar2.k = null;
            atfkVar2.l = null;
            atfkVar2.g = 3;
            atha athaVar92 = athaVar5;
            athj athjVar52 = athjVar3;
            boolean z52 = z3;
            athh athhVar32 = athhVar;
            objN = atfxVar2.n(athaVar6, false, z, j4, zBooleanValue2, z52, str22, boolValueOf2, atfkVar2);
            if (objN != fcylVar) {
                athjVar4 = athjVar52;
                contentType4 = contentType3;
                obj3 = objN;
                obj2 = uri4;
                athhVar2 = athhVar32;
                athaVar7 = athaVar92;
                athaVar7.getClass();
                cbqz cbqzVar2 = cbqz.a;
                q((athk) obj3, athaVar7, new atii((Uri) obj2, contentType4, null, null, null, null, null, null, null, null, new cbqz(athjVar4.j), null, 3068));
                return athhVar2;
            }
            return fcylVar;
        }
        j2 = atfkVar2.b;
        athaVar2 = atfkVar2.l;
        atfxVar = atfkVar2.k;
        contentType2 = atfkVar2.m;
        ?? r11 = atfkVar2.a;
        athaVar3 = atfkVar2.j;
        athhVarC = atfkVar2.i;
        athjVar2 = atfkVar2.h;
        fctl.b(obj3);
        z = false;
        uri2 = r11;
        if (((Boolean) obj3).booleanValue()) {
            j3 = j2;
            athaVar4 = athaVar2;
            r1 = 1;
            uri3 = uri2;
            atfkVar2.h = athjVar2;
            atfkVar2.i = athhVarC;
            atfkVar2.j = athaVar3;
            atfkVar2.a = uri3;
            atfkVar2.m = (AutoValue_ContentType) contentType2;
            atfkVar2.k = atfxVar;
            atfkVar2.l = athaVar4;
            atfkVar2.b = j3;
            atfkVar2.d = r1;
            atfkVar2.c = j3;
            atfkVar2.g = 2;
            objB = b(contentType2, uri3, atfkVar2);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        uri = uri2;
        contentType = contentType2;
        j = j2;
        athaVar = athaVar3;
        long j52 = j;
        contentType2 = contentType;
        j3 = j52;
        uri3 = uri;
        athaVar3 = athaVar;
        athaVar4 = athaVar2;
        r1 = z;
        atfkVar2.h = athjVar2;
        atfkVar2.i = athhVarC;
        atfkVar2.j = athaVar3;
        atfkVar2.a = uri3;
        atfkVar2.m = (AutoValue_ContentType) contentType2;
        atfkVar2.k = atfxVar;
        atfkVar2.l = athaVar4;
        atfkVar2.b = j3;
        atfkVar2.d = r1;
        atfkVar2.c = j3;
        atfkVar2.g = 2;
        objB = b(contentType2, uri3, atfkVar2);
        if (objB != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0180, code lost:
    
        if (g(r2, r1, 0, r13) != r3) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0362  */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v27, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    @Override // defpackage.atgt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atfl atflVar;
        MessagePartCoreData messagePartCoreData;
        fdci fdciVar;
        Object obj;
        atha athaVarA;
        Object obj2;
        Uri uri;
        atha athaVar;
        ContentType contentType;
        long j;
        int i;
        atfx atfxVar;
        Object obj3;
        ContentType contentType2;
        atha athaVar2;
        fdci fdciVar2;
        MessagePartCoreData messagePartCoreData2;
        athk athkVar;
        Object objB;
        atfx atfxVar2;
        atha athaVar3;
        fdci fdciVar3;
        MessagePartCoreData messagePartCoreData3;
        Object obj4;
        long j2;
        atha athaVar4;
        Object obj5;
        boolean z;
        ContentType contentType3;
        long j3;
        Object objM;
        Object obj6;
        Object obj7;
        athk athkVar2;
        athh athhVar;
        bvdq bvdqVarF;
        Object obj8;
        ContentType contentType4;
        atha athaVar5;
        ?? r8;
        MessageCoreData messageCoreData2 = messageCoreData;
        if (fcxyVar instanceof atfl) {
            atflVar = (atfl) fcxyVar;
            int i2 = atflVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atflVar.m = i2 - Integer.MIN_VALUE;
            } else {
                atflVar = new atfl(this, fcxyVar);
            }
        }
        atfl atflVar2 = atflVar;
        Object objO = atflVar2.k;
        fcyl fcylVar = fcyl.a;
        switch (atflVar2.m) {
            case 0:
                fctl.b(objO);
                MessagePartCoreData messagePartCoreDataH = messageCoreData2.H();
                if (messagePartCoreDataH == null) {
                    throw new IllegalArgumentException("Can't process message without attachment.");
                }
                if (!r(messageCoreData2)) {
                    atflVar2.a = messageCoreData2;
                    atflVar2.b = messagePartCoreDataH;
                    atflVar2.m = 1;
                    if (c(messageCoreData2, atflVar2) != fcylVar) {
                        messagePartCoreData = messagePartCoreDataH;
                        fdciVar = new fdci();
                        MessagePartCoreData messagePartCoreDataH2 = messageCoreData2.H();
                        fdciVar.a = messagePartCoreDataH2 == null ? messagePartCoreDataH2.z() : null;
                        obj = fdciVar.a;
                        if (obj == null) {
                            athf athfVar = (athf) this.f.get(obj);
                            if (athfVar == null) {
                                ekrw ekrwVarH = a.h();
                                ekrwVarH.X(eksq.a, "BugleFileTransfer");
                                ekrd ekrdVar = (ekrd) ekrwVarH;
                                ekrdVar.X(coie.j, fdciVar.a);
                                ekrdVar.X(cqnc.b, messageCoreData2.C());
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "process", 396, "FileTransferProcessor.kt")).q("Processing id missing from map. Resuming processing.");
                                athh athhVar2 = (athh) fdciVar.a;
                                atflVar2.a = null;
                                atflVar2.b = null;
                                atflVar2.m = 2;
                                break;
                            } else {
                                ekrw ekrwVarH2 = a.h();
                                ekrwVarH2.X(eksq.a, "BugleFileTransfer");
                                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                                ekrdVar2.X(coie.j, fdciVar.a);
                                ekrdVar2.X(cqnc.b, messageCoreData2.C());
                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "process", 407, "FileTransferProcessor.kt")).q("Processing pipeline in progress found. Updating message information for processing continuation.");
                                if (this.G.a()) {
                                    athfVar.b.e.c = messageCoreData2.t();
                                }
                                atha athaVar6 = athfVar.b;
                                messageCoreData2.getClass();
                                athaVar6.f.set(messageCoreData2);
                                Set<atji> set = (Set) athaVar6.a.a.get(athaVar6.b);
                                if (set != null) {
                                    for (atji atjiVar : set) {
                                        if (athaVar6.a() != null) {
                                            fdis fdisVar = atjiVar.a;
                                            if (!fdisVar.k()) {
                                                atjl atjlVar = atjiVar.b;
                                                atjlVar.b.a(atjlVar.c);
                                                fdisVar.w(true);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            ekrg ekrgVar = a;
                            ekrw ekrwVarH3 = ekrgVar.h();
                            ekrz ekrzVar = eksq.a;
                            ekrwVarH3.X(ekrzVar, "BugleFileTransfer");
                            ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                            ekrdVar3.X(cqnc.b, messageCoreData2.C());
                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "process", 421, "FileTransferProcessor.kt")).q("Processing id is null. Creating new pipeline.");
                            fdciVar.a = athg.c();
                            messagePartCoreData.aD((athh) fdciVar.a);
                            athaVarA = this.w.a((athh) fdciVar.a, messageCoreData2, 0);
                            atjp atjpVar = athaVarA.e;
                            atjpVar.a(3);
                            if (this.G.a()) {
                                atjpVar.c = messageCoreData2.t();
                            }
                            String strR = messagePartCoreData.R();
                            if (strR == null) {
                                throw new IllegalStateException("Content type is null for " + fdciVar.a + ".");
                            }
                            ContentType contentTypeF = auby.f(strR);
                            ekrw ekrwVarH4 = ekrgVar.h();
                            ekrwVarH4.X(ekrzVar, "BugleFileTransfer");
                            ekrd ekrdVar4 = (ekrd) ekrwVarH4;
                            ekrdVar4.X(coie.j, fdciVar.a);
                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "process", 438, "FileTransferProcessor.kt")).D("Original content type: %s. Resolved content type: %s", strR, contentTypeF);
                            Uri uriT = messagePartCoreData.t();
                            if (uriT == null) {
                                throw new IllegalStateException("Content uri is null for " + fdciVar.a + ".");
                            }
                            long jP = (!this.H.a() || messagePartCoreData.p() > 0) ? messagePartCoreData.p() : 104857600L;
                            atflVar2.a = messageCoreData2;
                            atflVar2.b = messagePartCoreData;
                            atflVar2.c = fdciVar;
                            atflVar2.d = athaVarA;
                            atflVar2.e = contentTypeF;
                            atflVar2.f = uriT;
                            atflVar2.n = this;
                            atflVar2.o = athaVarA;
                            atflVar2.g = jP;
                            atflVar2.i = 1;
                            atflVar2.m = 4;
                            objO = o(messagePartCoreData, atflVar2);
                            if (objO != fcylVar) {
                                obj2 = messageCoreData2;
                                uri = uriT;
                                athaVar = athaVarA;
                                contentType = contentTypeF;
                                j = jP;
                                i = 1;
                                atfxVar = this;
                                boolean zBooleanValue = ((Boolean) objO).booleanValue();
                                atflVar2.a = obj2;
                                atflVar2.b = messagePartCoreData;
                                atflVar2.c = fdciVar;
                                atflVar2.d = athaVarA;
                                atflVar2.e = contentType;
                                atflVar2.f = uri;
                                atflVar2.n = atfxVar;
                                atflVar2.o = athaVar;
                                atflVar2.g = j;
                                atflVar2.i = i;
                                atflVar2.j = zBooleanValue;
                                atflVar2.h = j;
                                atflVar2.m = 5;
                                objB = b(contentType, uri, atflVar2);
                                if (objB != fcylVar) {
                                    atfxVar2 = atfxVar;
                                    athaVar3 = athaVar;
                                    fdciVar3 = fdciVar;
                                    messagePartCoreData3 = messagePartCoreData;
                                    obj4 = objB;
                                    j2 = j;
                                    athaVar4 = athaVarA;
                                    obj5 = obj2;
                                    z = zBooleanValue;
                                    contentType3 = contentType;
                                    j3 = j2;
                                    boolean z2 = 1 == i;
                                    boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                    atflVar2.a = obj5;
                                    atflVar2.b = messagePartCoreData3;
                                    atflVar2.c = fdciVar3;
                                    atflVar2.d = athaVar4;
                                    atflVar2.e = contentType3;
                                    atflVar2.f = uri;
                                    Uri uri2 = uri;
                                    atflVar2.n = null;
                                    atflVar2.o = null;
                                    atflVar2.m = 6;
                                    Object obj9 = obj5;
                                    atfx atfxVar3 = atfxVar2;
                                    MessagePartCoreData messagePartCoreData4 = messagePartCoreData3;
                                    boolean z3 = z2;
                                    fdci fdciVar4 = fdciVar3;
                                    objM = m(atfxVar3, athaVar3, z3, z, j3, zBooleanValue2, j2, atflVar2);
                                    if (objM != fcylVar) {
                                        obj6 = obj9;
                                        fdciVar2 = fdciVar4;
                                        objO = objM;
                                        contentType2 = contentType3;
                                        athaVar2 = athaVar4;
                                        messagePartCoreData2 = messagePartCoreData4;
                                        obj3 = uri2;
                                        athkVar = (athk) objO;
                                        obj7 = obj6;
                                        athk athkVar3 = athkVar;
                                        Object obj10 = obj3;
                                        athkVar2 = athkVar3;
                                        athhVar = (athh) fdciVar2.a;
                                        bvdqVarF = messagePartCoreData2.F();
                                        atflVar2.a = obj7;
                                        atflVar2.b = athaVar2;
                                        atflVar2.c = contentType2;
                                        atflVar2.d = obj10;
                                        atflVar2.e = athkVar2;
                                        atflVar2.f = null;
                                        atflVar2.m = 7;
                                        if (l(messagePartCoreData2, athhVar, bvdqVarF, atflVar2) != fcylVar) {
                                            obj8 = obj10;
                                            contentType4 = contentType2;
                                            athaVar5 = athaVar2;
                                            r8 = obj7;
                                            athaVar5.getClass();
                                            cbqz cbqzVarQ = r8.Q();
                                            cbqzVarQ.getClass();
                                            q(athkVar2, athaVar5, new atii((Uri) obj8, contentType4, null, null, null, null, null, null, null, null, cbqzVarQ, null, 3068));
                                            return fctx.a;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return fcylVar;
                }
                return fctx.a;
            case 1:
                MessagePartCoreData messagePartCoreData5 = (MessagePartCoreData) atflVar2.b;
                ?? r4 = atflVar2.a;
                fctl.b(objO);
                messagePartCoreData = messagePartCoreData5;
                messageCoreData2 = r4;
                fdciVar = new fdci();
                MessagePartCoreData messagePartCoreDataH22 = messageCoreData2.H();
                fdciVar.a = messagePartCoreDataH22 == null ? messagePartCoreDataH22.z() : null;
                obj = fdciVar.a;
                if (obj == null) {
                }
                return fcylVar;
            case 2:
                fctl.b(objO);
                return fctx.a;
            case 3:
                obj3 = atflVar2.f;
                contentType2 = (ContentType) atflVar2.e;
                athaVar2 = (atha) atflVar2.d;
                fdciVar2 = (fdci) atflVar2.c;
                messagePartCoreData2 = (MessagePartCoreData) atflVar2.b;
                Object obj11 = atflVar2.a;
                fctl.b(objO);
                athkVar = (athk) objO;
                obj7 = obj11;
                athk athkVar32 = athkVar;
                Object obj102 = obj3;
                athkVar2 = athkVar32;
                athhVar = (athh) fdciVar2.a;
                bvdqVarF = messagePartCoreData2.F();
                atflVar2.a = obj7;
                atflVar2.b = athaVar2;
                atflVar2.c = contentType2;
                atflVar2.d = obj102;
                atflVar2.e = athkVar2;
                atflVar2.f = null;
                atflVar2.m = 7;
                if (l(messagePartCoreData2, athhVar, bvdqVarF, atflVar2) != fcylVar) {
                }
                return fcylVar;
            case 4:
                int i3 = atflVar2.i;
                long j4 = atflVar2.g;
                athaVar = atflVar2.o;
                atfx atfxVar4 = atflVar2.n;
                ?? r82 = atflVar2.f;
                contentType = (ContentType) atflVar2.e;
                athaVarA = (atha) atflVar2.d;
                fdciVar = (fdci) atflVar2.c;
                messagePartCoreData = (MessagePartCoreData) atflVar2.b;
                obj2 = atflVar2.a;
                fctl.b(objO);
                i = i3;
                atfxVar = atfxVar4;
                uri = r82;
                j = j4;
                boolean zBooleanValue3 = ((Boolean) objO).booleanValue();
                atflVar2.a = obj2;
                atflVar2.b = messagePartCoreData;
                atflVar2.c = fdciVar;
                atflVar2.d = athaVarA;
                atflVar2.e = contentType;
                atflVar2.f = uri;
                atflVar2.n = atfxVar;
                atflVar2.o = athaVar;
                atflVar2.g = j;
                atflVar2.i = i;
                atflVar2.j = zBooleanValue3;
                atflVar2.h = j;
                atflVar2.m = 5;
                objB = b(contentType, uri, atflVar2);
                if (objB != fcylVar) {
                }
                return fcylVar;
            case 5:
                long j5 = atflVar2.h;
                boolean z4 = atflVar2.j;
                i = atflVar2.i;
                long j6 = atflVar2.g;
                atha athaVar7 = atflVar2.o;
                atfx atfxVar5 = atflVar2.n;
                ?? r15 = atflVar2.f;
                ContentType contentType5 = (ContentType) atflVar2.e;
                atha athaVar8 = (atha) atflVar2.d;
                fdci fdciVar5 = (fdci) atflVar2.c;
                MessagePartCoreData messagePartCoreData6 = (MessagePartCoreData) atflVar2.b;
                Object obj12 = atflVar2.a;
                fctl.b(objO);
                athaVar3 = athaVar7;
                z = z4;
                obj4 = objO;
                obj5 = obj12;
                j3 = j5;
                uri = r15;
                athaVar4 = athaVar8;
                contentType3 = contentType5;
                fdciVar3 = fdciVar5;
                messagePartCoreData3 = messagePartCoreData6;
                atfxVar2 = atfxVar5;
                j2 = j6;
                if (1 == i) {
                }
                boolean zBooleanValue22 = ((Boolean) obj4).booleanValue();
                atflVar2.a = obj5;
                atflVar2.b = messagePartCoreData3;
                atflVar2.c = fdciVar3;
                atflVar2.d = athaVar4;
                atflVar2.e = contentType3;
                atflVar2.f = uri;
                Uri uri22 = uri;
                atflVar2.n = null;
                atflVar2.o = null;
                atflVar2.m = 6;
                Object obj92 = obj5;
                atfx atfxVar32 = atfxVar2;
                MessagePartCoreData messagePartCoreData42 = messagePartCoreData3;
                boolean z32 = z2;
                fdci fdciVar42 = fdciVar3;
                objM = m(atfxVar32, athaVar3, z32, z, j3, zBooleanValue22, j2, atflVar2);
                if (objM != fcylVar) {
                }
                return fcylVar;
            case 6:
                obj3 = atflVar2.f;
                contentType2 = (ContentType) atflVar2.e;
                athaVar2 = (atha) atflVar2.d;
                fdciVar2 = (fdci) atflVar2.c;
                messagePartCoreData2 = (MessagePartCoreData) atflVar2.b;
                Object obj13 = atflVar2.a;
                fctl.b(objO);
                obj6 = obj13;
                athkVar = (athk) objO;
                obj7 = obj6;
                athk athkVar322 = athkVar;
                Object obj1022 = obj3;
                athkVar2 = athkVar322;
                athhVar = (athh) fdciVar2.a;
                bvdqVarF = messagePartCoreData2.F();
                atflVar2.a = obj7;
                atflVar2.b = athaVar2;
                atflVar2.c = contentType2;
                atflVar2.d = obj1022;
                atflVar2.e = athkVar2;
                atflVar2.f = null;
                atflVar2.m = 7;
                if (l(messagePartCoreData2, athhVar, bvdqVarF, atflVar2) != fcylVar) {
                }
                return fcylVar;
            case 7:
                athkVar2 = (athk) atflVar2.e;
                obj8 = (Uri) atflVar2.d;
                ContentType contentType6 = (ContentType) atflVar2.c;
                atha athaVar9 = (atha) atflVar2.b;
                Object obj14 = atflVar2.a;
                fctl.b(objO);
                r8 = obj14;
                athaVar5 = athaVar9;
                contentType4 = contentType6;
                athaVar5.getClass();
                cbqz cbqzVarQ2 = r8.Q();
                cbqzVarQ2.getClass();
                q(athkVar2, athaVar5, new atii((Uri) obj8, contentType4, null, null, null, null, null, null, null, null, cbqzVarQ2, null, 3068));
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(athh athhVar, MessageCoreData messageCoreData, int i, fcxy fcxyVar) throws Throwable {
        atfm atfmVar;
        MessageCoreData messageCoreData2;
        int i2;
        atha athaVarA;
        atha athaVar;
        MessagePartCoreData messagePartCoreData;
        MessageCoreData messageCoreData3;
        int i3;
        Uri uri;
        ContentType contentType;
        atfx atfxVar;
        long jP;
        Object objB;
        atha athaVar2;
        boolean z;
        ContentType contentType2;
        MessageCoreData messageCoreData4;
        MessagePartCoreData messagePartCoreData2;
        atha athaVar3;
        atfx atfxVar2;
        Uri uri2;
        Object objM;
        MessageCoreData messageCoreData5;
        ContentType contentType3;
        Uri uri3;
        atha athaVar4;
        athk athkVar;
        athh athhVar2 = athhVar;
        if (fcxyVar instanceof atfm) {
            atfmVar = (atfm) fcxyVar;
            int i4 = atfmVar.j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                atfmVar.j = i4 - Integer.MIN_VALUE;
            } else {
                atfmVar = new atfm(this, fcxyVar);
            }
        }
        atfm atfmVar2 = atfmVar;
        Object obj = atfmVar2.h;
        fcyl fcylVar = fcyl.a;
        int i5 = atfmVar2.j;
        if (i5 == 0) {
            fctl.b(obj);
            atjz atjzVar = this.c;
            atfmVar2.a = athhVar2;
            messageCoreData2 = messageCoreData;
            atfmVar2.b = messageCoreData2;
            i2 = i;
            atfmVar2.e = i2;
            atfmVar2.j = 1;
            if (atjzVar.i(athhVar2, atfmVar2) != fcylVar) {
            }
            return fcylVar;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                contentType3 = (ContentType) atfmVar2.d;
                athaVar4 = (atha) atfmVar2.c;
                uri3 = (Uri) atfmVar2.b;
                messageCoreData5 = (MessageCoreData) atfmVar2.a;
                fctl.b(obj);
                athkVar = (athk) obj;
                ContentType contentType4 = contentType3;
                Uri uri4 = uri3;
                athaVar4.getClass();
                cbqz cbqzVarQ = messageCoreData5.Q();
                cbqzVarQ.getClass();
                q(athkVar, athaVar4, new atii(uri4, contentType4, null, null, null, null, null, null, null, null, cbqzVarQ, null, 3068));
                return fctx.a;
            }
            if (i5 == 3) {
                int i6 = atfmVar2.e;
                atha athaVar5 = atfmVar2.l;
                atfxVar = atfmVar2.k;
                contentType = atfmVar2.m;
                athaVar = (atha) atfmVar2.d;
                uri = (Uri) atfmVar2.c;
                MessagePartCoreData messagePartCoreData3 = (MessagePartCoreData) atfmVar2.b;
                messageCoreData3 = (MessageCoreData) atfmVar2.a;
                fctl.b(obj);
                i3 = i6;
                athaVarA = athaVar5;
                messagePartCoreData = messagePartCoreData3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                atha athaVar6 = athaVar;
                jP = messagePartCoreData.p();
                atfmVar2.a = messageCoreData3;
                atfmVar2.b = messagePartCoreData;
                atfmVar2.c = uri;
                atfmVar2.d = athaVar6;
                atfmVar2.m = (AutoValue_ContentType) contentType;
                atfmVar2.k = atfxVar;
                atfmVar2.l = athaVarA;
                atfmVar2.e = i3;
                atfmVar2.f = zBooleanValue;
                atfmVar2.g = jP;
                atfmVar2.j = 4;
                objB = b(contentType, uri, atfmVar2);
                if (objB != fcylVar) {
                    Uri uri5 = uri;
                    athaVar2 = athaVarA;
                    z = zBooleanValue;
                    contentType2 = contentType;
                    messageCoreData4 = messageCoreData3;
                    messagePartCoreData2 = messagePartCoreData;
                    athaVar3 = athaVar6;
                    atfxVar2 = atfxVar;
                    uri2 = uri5;
                    if (i3 == 0) {
                    }
                    boolean zBooleanValue2 = ((Boolean) objB).booleanValue();
                    long jP2 = messagePartCoreData2.p();
                    atfmVar2.a = messageCoreData4;
                    atfmVar2.b = uri2;
                    atfmVar2.c = athaVar3;
                    atfmVar2.d = contentType2;
                    atfmVar2.m = null;
                    atfmVar2.k = null;
                    atfmVar2.l = null;
                    atfmVar2.j = 5;
                    Uri uri6 = uri2;
                    boolean z2 = z;
                    MessageCoreData messageCoreData6 = messageCoreData4;
                    objM = m(atfxVar2, athaVar2, z, z2, jP, zBooleanValue2, jP2, atfmVar2);
                    if (objM != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i5 != 4) {
                if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                contentType3 = (ContentType) atfmVar2.d;
                athaVar4 = (atha) atfmVar2.c;
                uri3 = (Uri) atfmVar2.b;
                messageCoreData5 = (MessageCoreData) atfmVar2.a;
                fctl.b(obj);
                athkVar = (athk) obj;
                ContentType contentType42 = contentType3;
                Uri uri42 = uri3;
                athaVar4.getClass();
                cbqz cbqzVarQ2 = messageCoreData5.Q();
                cbqzVarQ2.getClass();
                q(athkVar, athaVar4, new atii(uri42, contentType42, null, null, null, null, null, null, null, null, cbqzVarQ2, null, 3068));
                return fctx.a;
            }
            long j = atfmVar2.g;
            z = atfmVar2.f;
            i3 = atfmVar2.e;
            atha athaVar7 = atfmVar2.l;
            atfx atfxVar3 = atfmVar2.k;
            AutoValue_ContentType autoValue_ContentType = atfmVar2.m;
            atha athaVar8 = (atha) atfmVar2.d;
            Uri uri7 = (Uri) atfmVar2.c;
            MessagePartCoreData messagePartCoreData4 = (MessagePartCoreData) atfmVar2.b;
            MessageCoreData messageCoreData7 = (MessageCoreData) atfmVar2.a;
            fctl.b(obj);
            objB = obj;
            contentType2 = autoValue_ContentType;
            atfxVar2 = atfxVar3;
            athaVar2 = athaVar7;
            jP = j;
            messageCoreData4 = messageCoreData7;
            uri2 = uri7;
            athaVar3 = athaVar8;
            messagePartCoreData2 = messagePartCoreData4;
            boolean z3 = i3 == 0;
            boolean zBooleanValue22 = ((Boolean) objB).booleanValue();
            long jP22 = messagePartCoreData2.p();
            atfmVar2.a = messageCoreData4;
            atfmVar2.b = uri2;
            atfmVar2.c = athaVar3;
            atfmVar2.d = contentType2;
            atfmVar2.m = null;
            atfmVar2.k = null;
            atfmVar2.l = null;
            atfmVar2.j = 5;
            Uri uri62 = uri2;
            boolean z22 = z;
            MessageCoreData messageCoreData62 = messageCoreData4;
            objM = m(atfxVar2, athaVar2, z3, z22, jP, zBooleanValue22, jP22, atfmVar2);
            if (objM != fcylVar) {
                messageCoreData5 = messageCoreData62;
                contentType3 = contentType2;
                obj = objM;
                uri3 = uri62;
                athaVar4 = athaVar3;
                athkVar = (athk) obj;
                ContentType contentType422 = contentType3;
                Uri uri422 = uri3;
                athaVar4.getClass();
                cbqz cbqzVarQ22 = messageCoreData5.Q();
                cbqzVarQ22.getClass();
                q(athkVar, athaVar4, new atii(uri422, contentType422, null, null, null, null, null, null, null, null, cbqzVarQ22, null, 3068));
                return fctx.a;
            }
            return fcylVar;
        }
        int i7 = atfmVar2.e;
        messageCoreData2 = (MessageCoreData) atfmVar2.b;
        athh athhVar3 = (athh) atfmVar2.a;
        fctl.b(obj);
        i2 = i7;
        athhVar2 = athhVar3;
        MessagePartCoreData messagePartCoreDataH = messageCoreData2.H();
        if (messagePartCoreDataH == null) {
            throw new IllegalArgumentException("Can't process message without attachment.");
        }
        String strR = messagePartCoreDataH.R();
        if (strR == null) {
            throw new IllegalStateException(a.h(athhVar2, "Content type is null for ", "."));
        }
        Uri uriT = messagePartCoreDataH.t();
        if (uriT == null) {
            throw new IllegalStateException(a.h(athhVar2, "Content uri is null for ", "."));
        }
        athaVarA = this.w.a(athhVar2, messageCoreData2, i2);
        atjp atjpVar = athaVarA.e;
        atjpVar.b = i2;
        atjpVar.a(4);
        if (this.G.a()) {
            atjpVar.c = messageCoreData2.t();
        }
        ContentType contentTypeF = auby.f(strR);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleFileTransfer");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "restartProcessingFromScratch", 797, "FileTransferProcessor.kt")).D("Restarting processing from scratch. Original content type: %s. Resolved content type: %s", strR, contentTypeF);
        atfmVar2.a = messageCoreData2;
        atfmVar2.b = messagePartCoreDataH;
        atfmVar2.c = uriT;
        atfmVar2.d = athaVarA;
        atfmVar2.m = (AutoValue_ContentType) contentTypeF;
        atfmVar2.k = this;
        atfmVar2.l = athaVarA;
        atfmVar2.e = 1;
        atfmVar2.j = 3;
        Object objO = o(messagePartCoreDataH, atfmVar2);
        if (objO != fcylVar) {
            athaVar = athaVarA;
            messagePartCoreData = messagePartCoreDataH;
            messageCoreData3 = messageCoreData2;
            obj = objO;
            i3 = 1;
            uri = uriT;
            contentType = contentTypeF;
            atfxVar = this;
            boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
            atha athaVar62 = athaVar;
            jP = messagePartCoreData.p();
            atfmVar2.a = messageCoreData3;
            atfmVar2.b = messagePartCoreData;
            atfmVar2.c = uri;
            atfmVar2.d = athaVar62;
            atfmVar2.m = (AutoValue_ContentType) contentType;
            atfmVar2.k = atfxVar;
            atfmVar2.l = athaVarA;
            atfmVar2.e = i3;
            atfmVar2.f = zBooleanValue3;
            atfmVar2.g = jP;
            atfmVar2.j = 4;
            objB = b(contentType, uri, atfmVar2);
            if (objB != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
    
        if (j(r7, r8, r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(athh athhVar, int i, fcxy fcxyVar) throws Throwable {
        atfo atfoVar;
        if (fcxyVar instanceof atfo) {
            atfoVar = (atfo) fcxyVar;
            int i2 = atfoVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atfoVar.d = i2 - Integer.MIN_VALUE;
            } else {
                atfoVar = new atfo(this, fcxyVar);
            }
        }
        Object objA = atfoVar.b;
        Object obj = fcyl.a;
        int i3 = atfoVar.d;
        if (i3 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.o);
            atfn atfnVar = new atfn(null, this, athhVar);
            atfoVar.e = athhVar;
            atfoVar.a = i;
            atfoVar.d = 1;
            objA = fdin.a(fcyhVarA, atfnVar, atfoVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        i = atfoVar.a;
        athhVar = atfoVar.e;
        fctl.b(objA);
        MessageCoreData messageCoreData = (MessageCoreData) objA;
        if (((eoth) ((aqxz) this.F).a.b()).a("bugle.perform_graceful_return_on_empty_message_core_data")) {
            if (messageCoreData == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(coie.j, athhVar);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "resumeProcessing", 595, "FileTransferProcessor.kt")).q("MessageCoreData is null.");
                return fctx.a;
            }
        } else if (messageCoreData == null) {
            throw new IllegalStateException(a.h(athhVar, "MessageCoreData is null for ", "."));
        }
        atfoVar.e = null;
        atfoVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atgt
    public final Object i(athh athhVar, int i, MessageCoreData messageCoreData, fcxy fcxyVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v35, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v39, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v41, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
    
        if (f(r2, r4) == r5) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0203, code lost:
    
        if (defpackage.fdbq.f(r2, defpackage.bvug.a) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02fa, code lost:
    
        if (defpackage.fctx.a == r5) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0329, code lost:
    
        if (g(r6, r2, r1, r4) != r5) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(athh athhVar, int i, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atfp atfpVar;
        int i2;
        MessageCoreData messageCoreData2;
        atjy atjyVar;
        athh athhVar2;
        MessageCoreData messageCoreData3;
        MessageCoreData messageCoreData4;
        int i3;
        athh athhVar3;
        aubx aubxVar;
        boolean zI;
        Object atiiVar;
        MessageCoreData messageCoreData5;
        athh athhVar4;
        int i4;
        atii atiiVar2;
        MessageCoreData messageCoreData6;
        athh athhVar5 = athhVar;
        MessageCoreData messageCoreData7 = messageCoreData;
        if (fcxyVar instanceof atfp) {
            atfpVar = (atfp) fcxyVar;
            int i5 = atfpVar.e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                atfpVar.e = i5 - Integer.MIN_VALUE;
            } else {
                atfpVar = new atfp(this, fcxyVar);
            }
        }
        Object objJ = atfpVar.c;
        Object obj = fcyl.a;
        switch (atfpVar.e) {
            case 0:
                fctl.b(objJ);
                if (!r(messageCoreData7)) {
                    athf athfVar = (athf) this.f.get(athhVar5);
                    if (athfVar != null && !athfVar.a.l()) {
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleFileTransfer");
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrdVar.X(coie.j, athhVar5);
                        ekrdVar.X(cqnc.b, messageCoreData7.C());
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "resumeProcessingInternal", 625, "FileTransferProcessor.kt")).q("Processing pipeline that is not paused found. Continuing processing.");
                        atfpVar.e = 1;
                        break;
                    } else if (this.A.a()) {
                        atjz atjzVar = this.c;
                        atfpVar.f = athhVar5;
                        atfpVar.a = messageCoreData7;
                        i2 = i;
                        atfpVar.b = i2;
                        atfpVar.e = 2;
                        objJ = atjzVar.j(athhVar5, atfpVar);
                        messageCoreData2 = messageCoreData7;
                        if (objJ != obj) {
                            atjyVar = (atjy) objJ;
                            if (atjyVar == null) {
                                atfpVar.f = athhVar5;
                                atfpVar.a = messageCoreData2;
                                atfpVar.b = i2;
                                atfpVar.e = 3;
                                Uri uri = atjyVar.b;
                                if (uri != null && (aubxVar = atjyVar.c) != null) {
                                    ekrg ekrgVar = a;
                                    ekrw ekrwVarH2 = ekrgVar.h();
                                    ekrz ekrzVar = eksq.a;
                                    ekrwVarH2.X(ekrzVar, "BugleFileTransfer");
                                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                                    athhVar2 = athhVar5;
                                    ekrz ekrzVar2 = cqnc.b;
                                    messageCoreData3 = messageCoreData2;
                                    ekrdVar2.X(ekrzVar2, messageCoreData3.C());
                                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "getUploadInput", 681, "FileTransferProcessor.kt")).D("Generating upload resume data for processing table uri: %s, contentType: %s.", uri, aubxVar);
                                    if (((eoth) ((aqxv) this.I).a.b()).a("bugle.fix_file_existence_check_for_upload_resume")) {
                                        File fileE = this.z.e(uri);
                                        zI = false;
                                        if (fileE != null && fileE.exists()) {
                                            zI = true;
                                        }
                                    } else {
                                        bxfu bxfuVar = this.z;
                                        zI = bxfuVar.i(bxfuVar.e(uri));
                                    }
                                    if (zI) {
                                        if (messageCoreData3.cB()) {
                                            cbqz cbqzVarQ = messageCoreData3.Q();
                                            cbqzVarQ.getClass();
                                            ContentType contentTypeA = atep.a(cbqzVarQ);
                                            if (auby.d(aubxVar).equals(contentTypeA)) {
                                                cbqz cbqzVarQ2 = messageCoreData3.Q();
                                                cbqzVarQ2.getClass();
                                                atis atisVar = atjyVar.a;
                                                String strB = atep.b(cbqzVarQ2);
                                                cbqz cbqzVarQ3 = messageCoreData3.Q();
                                                cbqzVarQ3.getClass();
                                                atiiVar = new atii(uri, contentTypeA, strB, null, null, null, null, null, null, null, cbqzVarQ3, atisVar, 1016);
                                                objJ = atiiVar;
                                            } else {
                                                ekrw ekrwVarJ = ekrgVar.j();
                                                ekrwVarJ.X(ekrzVar, "BugleFileTransfer");
                                                ekrd ekrdVar3 = (ekrd) ekrwVarJ;
                                                ekrdVar3.X(ekrzVar2, messageCoreData3.C());
                                                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "getUploadInput", 715, "FileTransferProcessor.kt")).D("Mismatch in existing content type and message encryption status. Cannot resume, restarting from scratch. Existing content type: %s, expected content type: %s", auby.e(aubxVar), contentTypeA);
                                            }
                                        } else {
                                            arac aracVar = this.L;
                                            if (aracVar.a() || !auby.d(aubxVar).equals(bvug.a)) {
                                                if (aracVar.a()) {
                                                    ContentType contentTypeD = auby.d(aubxVar);
                                                    if (!fdbq.f(contentTypeD, auby.d(cche.b))) {
                                                        break;
                                                    }
                                                }
                                                atiiVar = new atii(null, null, null, auby.e(aubxVar), null, null, null, null, null, uri, null, atjyVar.a, 1527);
                                                objJ = atiiVar;
                                            }
                                            ekrw ekrwVarJ2 = ekrgVar.j();
                                            ekrwVarJ2.X(ekrzVar, "BugleFileTransfer");
                                            ekrd ekrdVar4 = (ekrd) ekrwVarJ2;
                                            ekrdVar4.X(ekrzVar2, messageCoreData3.C());
                                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "getUploadInput", 731, "FileTransferProcessor.kt")).t("Mismatch in existing content type and message encryption status, message is not encrypted but has encrypted content type. Cannot resume, restarting from scratch. Content type: %s", auby.e(aubxVar));
                                        }
                                        if (objJ != obj) {
                                            messageCoreData4 = messageCoreData3;
                                            i3 = i2;
                                            athhVar3 = athhVar2;
                                            atiiVar2 = (atii) objJ;
                                            if (atiiVar2 != null) {
                                                athh athhVar6 = athhVar3;
                                                i2 = i3;
                                                athhVar5 = athhVar6;
                                                messageCoreData5 = messageCoreData4;
                                                atfpVar.f = athhVar5;
                                                atfpVar.a = messageCoreData5;
                                                atfpVar.b = i2;
                                                atfpVar.e = 5;
                                                if (a(athhVar5, atfpVar) != obj) {
                                                    int i6 = i2;
                                                    athhVar4 = athhVar5;
                                                    i4 = i6;
                                                    messageCoreData6 = messageCoreData5;
                                                    atfpVar.f = null;
                                                    atfpVar.a = null;
                                                    atfpVar.e = 6;
                                                    break;
                                                }
                                            } else {
                                                ekrw ekrwVarH3 = a.h();
                                                ekrwVarH3.X(eksq.a, "BugleFileTransfer");
                                                ekrd ekrdVar5 = (ekrd) ekrwVarH3;
                                                ekrdVar5.X(coie.j, athhVar3);
                                                ekrdVar5.X(cqnc.b, messageCoreData4.C());
                                                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "resumeProcessingInternal", 654, "FileTransferProcessor.kt")).q("Resuming pipeline from upload step.");
                                                atfpVar.f = null;
                                                atfpVar.a = null;
                                                atfpVar.e = 4;
                                                atha athaVarA = this.w.a(athhVar3, messageCoreData4, i3);
                                                atjp atjpVar = athaVarA.e;
                                                atjpVar.b = i3;
                                                atjpVar.a(5);
                                                if (this.G.a()) {
                                                    atjpVar.c = messageCoreData4.t();
                                                }
                                                ArrayDeque arrayDeque = new ArrayDeque();
                                                ArrayDeque arrayDeque2 = new ArrayDeque();
                                                boolean zA = ((aqzq) this.i.b()).a();
                                                athx.b(this.r.a(), arrayDeque, arrayDeque2);
                                                athx.b(this.t.a(), arrayDeque, arrayDeque2);
                                                q(athx.a(athaVarA, arrayDeque, arrayDeque2, zA), athaVarA, atiiVar2);
                                                break;
                                            }
                                        }
                                    } else {
                                        ekrw ekrwVarJ3 = ekrgVar.j();
                                        ekrwVarJ3.X(ekrzVar, "BugleFileTransfer");
                                        ekrd ekrdVar6 = (ekrd) ekrwVarJ3;
                                        ekrdVar6.X(ekrzVar2, messageCoreData3.C());
                                        ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "getUploadInput", 696, "FileTransferProcessor.kt")).t("File does not exist. Cannot resume, restarting from scratch. Uri: %s.", uri);
                                    }
                                } else {
                                    athhVar2 = athhVar5;
                                    messageCoreData3 = messageCoreData2;
                                    ekrw ekrwVarJ4 = a.j();
                                    ekrwVarJ4.X(eksq.a, "BugleFileTransfer");
                                    ekrd ekrdVar7 = (ekrd) ekrwVarJ4;
                                    ekrdVar7.X(cqnc.b, messageCoreData3.C());
                                    ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "getUploadInput", 672, "FileTransferProcessor.kt")).q("File uri or content type is null. Cannot resume, restarting from scratch.");
                                }
                                objJ = null;
                                if (objJ != obj) {
                                }
                            } else {
                                messageCoreData5 = messageCoreData2;
                                atfpVar.f = athhVar5;
                                atfpVar.a = messageCoreData5;
                                atfpVar.b = i2;
                                atfpVar.e = 5;
                                if (a(athhVar5, atfpVar) != obj) {
                                }
                            }
                        }
                    } else {
                        i2 = i;
                        messageCoreData5 = messageCoreData7;
                        atfpVar.f = athhVar5;
                        atfpVar.a = messageCoreData5;
                        atfpVar.b = i2;
                        atfpVar.e = 5;
                        if (a(athhVar5, atfpVar) != obj) {
                        }
                    }
                    return obj;
                }
                return fctx.a;
            case 1:
            case 4:
            case 6:
                fctl.b(objJ);
                return fctx.a;
            case 2:
                int i7 = atfpVar.b;
                Object obj2 = atfpVar.a;
                athh athhVar7 = atfpVar.f;
                fctl.b(objJ);
                i2 = i7;
                athhVar5 = athhVar7;
                messageCoreData2 = obj2;
                atjyVar = (atjy) objJ;
                if (atjyVar == null) {
                }
                break;
            case 3:
                i3 = atfpVar.b;
                Object obj3 = atfpVar.a;
                athhVar3 = atfpVar.f;
                fctl.b(objJ);
                messageCoreData4 = obj3;
                atiiVar2 = (atii) objJ;
                if (atiiVar2 != null) {
                }
                break;
            case 5:
                i4 = atfpVar.b;
                Object obj4 = atfpVar.a;
                athhVar4 = atfpVar.f;
                fctl.b(objJ);
                messageCoreData6 = obj4;
                atfpVar.f = null;
                atfpVar.a = null;
                atfpVar.e = 6;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(ContentType contentType, fcxy fcxyVar) throws Throwable {
        atfq atfqVar;
        if (fcxyVar instanceof atfq) {
            atfqVar = (atfq) fcxyVar;
            int i = atfqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfqVar.c = i - Integer.MIN_VALUE;
            } else {
                atfqVar = new atfq(this, fcxyVar);
            }
        }
        Object objA = atfqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atfqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            atfqVar.d = (AutoValue_ContentType) contentType;
            atfqVar.c = 1;
            objA = fdin.a(this.n, new atfe(this, null), atfqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            contentType = atfqVar.d;
            fctl.b(objA);
        }
        return Boolean.valueOf(((Boolean) objA).booleanValue() && !"image/png".equals(contentType.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(MessagePartCoreData messagePartCoreData, athh athhVar, bvdq bvdqVar, fcxy fcxyVar) throws Throwable {
        atfv atfvVar;
        MessagePartCoreData messagePartCoreData2;
        if (fcxyVar instanceof atfv) {
            atfvVar = (atfv) fcxyVar;
            int i = atfvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfvVar.d = i - Integer.MIN_VALUE;
            } else {
                atfvVar = new atfv(this, fcxyVar);
            }
        }
        Object objA = atfvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = atfvVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            String[] strArr = PartsTable.a;
            bsjh bsjhVar = new bsjh();
            bsjhVar.ap("FileTransferProcessor#updateMessagePart");
            int iIntValue = PartsTable.e().intValue();
            int iIntValue2 = PartsTable.e().intValue();
            if (iIntValue2 < 60080) {
                dqru.x("processing_id", iIntValue2);
            }
            if (iIntValue >= 60080) {
                if (athhVar == null) {
                    bsjhVar.a.putNull("processing_id");
                } else {
                    bsjhVar.a.put("processing_id", athg.b(athhVar));
                }
            }
            bsjl bsjlVar = new bsjl();
            bsjlVar.j(messagePartCoreData.W());
            bsjhVar.C(bsjlVar);
            if (bvdqVar != null) {
                bsjhVar.q(bvdqVar);
            }
            fcyh fcyhVarA = eicg.a(this.o);
            atfu atfuVar = new atfu(null, this, bsjhVar);
            atfvVar.a = messagePartCoreData;
            atfvVar.e = athhVar;
            atfvVar.d = 1;
            objA = fdin.a(fcyhVarA, atfuVar, atfvVar);
            messagePartCoreData2 = messagePartCoreData;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = atfvVar.e;
            Object obj = atfvVar.a;
            fctl.b(objA);
            messagePartCoreData2 = obj;
        }
        Integer num = (Integer) objA;
        if (num != null && num.intValue() == 0) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.b, messagePartCoreData2.B());
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "updateMessagePart", 509, "FileTransferProcessor.kt")).q("Failed to update processing id for message part.");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r13v8, types: [eygg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [eygg, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(atha athaVar, boolean z, boolean z2, long j, boolean z3, boolean z4, String str, Boolean bool, fcxy fcxyVar) throws Throwable {
        atfd atfdVar;
        Boolean bool2;
        boolean z5;
        String str2;
        boolean z6;
        boolean z7;
        long j2;
        boolean z8;
        atha athaVar2 = athaVar;
        boolean z9 = z3;
        if (fcxyVar instanceof atfd) {
            atfdVar = (atfd) fcxyVar;
            int i = atfdVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                atfdVar.h = i - Integer.MIN_VALUE;
            } else {
                atfdVar = new atfd(this, fcxyVar);
            }
        }
        Object obj = atfdVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = atfdVar.h;
        if (i2 == 0) {
            fctl.b(obj);
            if (this.A.a() || this.E.a()) {
                atjz atjzVar = this.c;
                athh athhVar = athaVar2.b;
                atfdVar.i = athaVar2;
                atfdVar.j = str;
                bool2 = bool;
                atfdVar.k = bool2;
                atfdVar.a = z;
                atfdVar.b = z2;
                atfdVar.e = j;
                atfdVar.c = z9;
                z5 = z4;
                atfdVar.d = z5;
                atfdVar.h = 1;
                if (atjzVar.h(athhVar, z9, atfdVar) == fcylVar) {
                    return fcylVar;
                }
                str2 = str;
                z6 = z;
                z7 = z2;
                j2 = j;
            } else {
                z6 = z;
                z7 = z2;
                j2 = j;
                z5 = z4;
                str2 = str;
                bool2 = bool;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z10 = atfdVar.d;
            z9 = atfdVar.c;
            j2 = atfdVar.e;
            z7 = atfdVar.b;
            z6 = atfdVar.a;
            bool2 = atfdVar.k;
            str2 = atfdVar.j;
            atha athaVar3 = atfdVar.i;
            fctl.b(obj);
            z5 = z10;
            athaVar2 = athaVar3;
        }
        fcsu fcsuVar = this.i;
        athaVar2.getClass();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        boolean zA = ((aqzq) fcsuVar.b()).a();
        atip atipVar = this.u;
        boolean z11 = z9;
        fdjx fdjxVar = (fdjx) atipVar.a.b();
        fdjxVar.getClass();
        cojg cojgVar = (cojg) atipVar.b.b();
        cojgVar.getClass();
        long j3 = j2;
        coyd coydVar = (coyd) atipVar.c.b();
        coydVar.getClass();
        aqzg aqzgVar = (aqzg) atipVar.d.b();
        aqzgVar.getClass();
        athx.b(new atio(fdjxVar, cojgVar, coydVar, aqzgVar), arrayDeque, arrayDeque2);
        if (z7) {
            atho athoVar = this.p;
            bxoq bxoqVar = (bxoq) athoVar.a.b();
            bxoqVar.getClass();
            str2.getClass();
            atjz atjzVar2 = (atjz) athoVar.b.b();
            atjzVar2.getClass();
            febb febbVar = (febb) athoVar.c.b();
            febbVar.getClass();
            aqvb aqvbVar = (aqvb) athoVar.e.b();
            aqvbVar.getClass();
            athx.b(new athn(bxoqVar, j3, 2, str2, atjzVar2, febbVar, athoVar.d, aqvbVar), arrayDeque, arrayDeque2);
        }
        if (z11) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athaVar2.b);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor", "getThumbnailSequentialExecutionPipeline", 361, "FileTransferProcessor.kt")).q("Adding thumbnail steps.");
            athaVar2.getClass();
            ArrayDeque arrayDeque3 = new ArrayDeque();
            ArrayDeque arrayDeque4 = new ArrayDeque();
            boolean zA2 = ((aqzq) fcsuVar.b()).a();
            atho athoVar2 = this.p;
            z8 = z6;
            long jIntValue = ((Number) dfaq.E().k().a()).intValue();
            bxoq bxoqVar2 = (bxoq) athoVar2.a.b();
            bxoqVar2.getClass();
            atjz atjzVar3 = (atjz) athoVar2.b.b();
            atjzVar3.getClass();
            febb febbVar2 = (febb) athoVar2.c.b();
            febbVar2.getClass();
            aqvb aqvbVar2 = (aqvb) athoVar2.e.b();
            aqvbVar2.getClass();
            athx.b(new athn(bxoqVar2, jIntValue, 1, "video/avc", atjzVar3, febbVar2, athoVar2.d, aqvbVar2), arrayDeque3, arrayDeque4);
            atew atewVar = this.q;
            Context context = (Context) atewVar.a.b();
            context.getClass();
            ?? B = atewVar.b.b();
            B.getClass();
            cqmz cqmzVar = (cqmz) atewVar.c.b();
            cqmzVar.getClass();
            atjz atjzVar4 = (atjz) atewVar.d.b();
            atjzVar4.getClass();
            cbtl cbtlVar = (cbtl) atewVar.e.b();
            cbtlVar.getClass();
            aqvb aqvbVar3 = (aqvb) atewVar.f.b();
            aqvbVar3.getClass();
            athx.b(new atev(context, B, cqmzVar, atjzVar4, cbtlVar, aqvbVar3, 1), arrayDeque3, arrayDeque4);
            atib atibVarA = athx.a(athaVar2, arrayDeque3, arrayDeque4, zA2);
            atfa atfaVar = this.v;
            new atgz();
            ((atex) atfaVar.a.b()).getClass();
            athx.b(new atez(atibVarA), arrayDeque, arrayDeque2);
        } else {
            z8 = z6;
        }
        atew atewVar2 = this.q;
        Context context2 = (Context) atewVar2.a.b();
        context2.getClass();
        ?? B2 = atewVar2.b.b();
        B2.getClass();
        cqmz cqmzVar2 = (cqmz) atewVar2.c.b();
        cqmzVar2.getClass();
        atjz atjzVar5 = (atjz) atewVar2.d.b();
        atjzVar5.getClass();
        cbtl cbtlVar2 = (cbtl) atewVar2.e.b();
        cbtlVar2.getClass();
        aqvb aqvbVar4 = (aqvb) atewVar2.f.b();
        aqvbVar4.getClass();
        athx.b(new atev(context2, B2, cqmzVar2, atjzVar5, cbtlVar2, aqvbVar4, 2), arrayDeque, arrayDeque2);
        if (!z8) {
            if (z5) {
                athx.b(this.r.a(), arrayDeque, arrayDeque2);
            }
            atjm atjmVar = this.M;
            athh athhVar2 = athaVar2.b;
            fdjx fdjxVar2 = (fdjx) atjmVar.a.b();
            fdjxVar2.getClass();
            athe atheVar = (athe) atjmVar.b.b();
            atheVar.getClass();
            athx.b(new atjl(fdjxVar2, atheVar, atjmVar.c, athhVar2), arrayDeque, arrayDeque2);
        }
        if (!z5) {
            athx.b(this.r.a(), arrayDeque, arrayDeque2);
        }
        if (this.D.a()) {
            atih atihVar = this.s;
            atnc atncVar = (atnc) atihVar.a.b();
            atncVar.getClass();
            ccvu ccvuVar = (ccvu) atihVar.b.b();
            ccvuVar.getClass();
            atjz atjzVar6 = (atjz) atihVar.c.b();
            atjzVar6.getClass();
            alrj alrjVar = (alrj) atihVar.d.b();
            alrjVar.getClass();
            athx.b(new atig(bool2, atncVar, ccvuVar, atjzVar6, alrjVar, atihVar.e, atihVar.f), arrayDeque, arrayDeque2);
        }
        athx.b(this.t.a(), arrayDeque, arrayDeque2);
        return athx.a(athaVar2, arrayDeque, arrayDeque2, zA);
    }
}
