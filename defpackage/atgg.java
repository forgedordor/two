package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atgg {
    public final fcsu a;
    private final fcyh b;
    private final atfx c;
    private final ConcurrentMap d;
    private final araf e;
    private final arab f;
    private final awyu g;
    private final awzf h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atgg(fcyh fcyhVar, atfx atfxVar, ConcurrentMap concurrentMap, fcsu fcsuVar, araf arafVar, arab arabVar, awyu awyuVar, awzf awzfVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcyhVar.getClass();
        concurrentMap.getClass();
        fcsuVar.getClass();
        awyuVar.getClass();
        awzfVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcyhVar;
        this.c = atfxVar;
        this.d = concurrentMap;
        this.a = fcsuVar;
        this.e = arafVar;
        this.f = arabVar;
        this.g = awyuVar;
        this.h = awzfVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d1, code lost:
    
        if (defpackage.fdxs.c(r1, r2) == r3) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atga atgaVar;
        MessageCoreData messageCoreData2;
        awyu awyuVar;
        if (fcxyVar instanceof atga) {
            atgaVar = (atga) fcxyVar;
            int i = atgaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atgaVar.e = i - Integer.MIN_VALUE;
            } else {
                atgaVar = new atga(this, fcxyVar);
            }
        }
        Object objG = atgaVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = atgaVar.e;
        if (i2 == 0) {
            fctl.b(objG);
            awyu awyuVar2 = this.g;
            awzf awzfVar = this.h;
            axcm axcmVarX = messageCoreData.x();
            atgaVar.a = messageCoreData;
            atgaVar.b = awyuVar2;
            atgaVar.e = 1;
            objG = awzfVar.g(axcmVarX, atgaVar);
            if (objG != fcylVar) {
                messageCoreData2 = messageCoreData;
                awyuVar = awyuVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return fctx.a;
        }
        Object obj = atgaVar.b;
        Object obj2 = atgaVar.a;
        fctl.b(objG);
        awyuVar = obj;
        messageCoreData2 = obj2;
        final awyv awyvVarA = awyuVar.a((awxn) objG);
        Object objOrElseGet = awyvVarA.d().orElseGet(new Supplier() { // from class: atfz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                ekhx ekhxVarA = awyvVarA.a();
                ekhxVarA.getClass();
                return (Integer) fcva.R(ekhxVarA);
            }
        });
        objOrElseGet.getClass();
        int iIntValue = ((Number) objOrElseGet).intValue();
        aypy aypyVar = (aypy) this.j.b();
        MessageIdType messageIdTypeC = messageCoreData2.C();
        basd basdVarF = messageCoreData2.F();
        Uri uriU = messageCoreData2.u();
        enxt enxtVar = (enxt) enxu.a.createBuilder();
        enxtVar.getClass();
        enxv enxvVar = (enxv) enxw.a.createBuilder();
        enxvVar.getClass();
        enye.d(2, enxvVar);
        enye.c(enxk.CHAT_API_FAILED_PERMANENTLY, enxvVar);
        enye.b(enxi.CHAT_API_FILE_PROCESSING_FAILED, enxvVar);
        enxb.b(enye.a(enxvVar), enxtVar);
        eiju eijuVarE = aypyVar.h(messageIdTypeC, basdVarF, uriU, null, iIntValue, 3, 0, -2, enxb.a(enxtVar), elpf.UNSPECIFIED).e();
        atgaVar.a = null;
        atgaVar.b = null;
        atgaVar.e = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(athh athhVar, int i, fcxy fcxyVar) throws Throwable {
        atgb atgbVar;
        if (fcxyVar instanceof atgb) {
            atgbVar = (atgb) fcxyVar;
            int i2 = atgbVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atgbVar.c = i2 - Integer.MIN_VALUE;
            } else {
                atgbVar = new atgb(this, fcxyVar);
            }
        }
        Object obj = atgbVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = atgbVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            athf athfVar = (athf) this.d.get(athhVar);
            if (athfVar != null) {
                return athfVar;
            }
            ekrw ekrwVarH = atgh.a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "getProcessingPipelineNew", 214, "FileTransferProcessorHandler.kt")).q("No in progress pipeline found. Resuming processing.");
            atfx atfxVar = this.c;
            atgbVar.d = athhVar;
            atgbVar.c = 1;
            if (atfxVar.h(athhVar, i, atgbVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = atgbVar.d;
            fctl.b(obj);
        }
        return this.d.get(athhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(athh athhVar, int i, fcxy fcxyVar) throws Throwable {
        atgc atgcVar;
        if (fcxyVar instanceof atgc) {
            atgcVar = (atgc) fcxyVar;
            int i2 = atgcVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atgcVar.c = i2 - Integer.MIN_VALUE;
            } else {
                atgcVar = new atgc(this, fcxyVar);
            }
        }
        Object obj = atgcVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = atgcVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            athf athfVar = (athf) this.d.get(athhVar);
            if (athfVar != null) {
                return athfVar;
            }
            ekrw ekrwVarH = atgh.a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "getProcessingPipelineOld", 197, "FileTransferProcessorHandler.kt")).q("No in progress pipeline found. Resuming processing.");
            atfx atfxVar = this.c;
            atgcVar.d = athhVar;
            atgcVar.c = 1;
            if (atfxVar.h(athhVar, i, atgcVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = atgcVar.d;
            fctl.b(obj);
        }
        Object obj2 = this.d.get(athhVar);
        if (obj2 != null) {
            return obj2;
        }
        throw new IllegalArgumentException("No in progress pipeline found after resume attempt.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v37, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v38, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v39, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00be, code lost:
    
        if (r3 != r5) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d8, code lost:
    
        if (r3 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e3, code lost:
    
        if (a(r1, r4) == r5) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0220, code lost:
    
        if (e(r1, r6, r4) != r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(atgj atgjVar, cayy cayyVar, fcxy fcxyVar) throws Throwable {
        atgd atgdVar;
        athh athhVarA;
        cayy cayyVar2;
        athf athfVar;
        cayy cayyVar3;
        athh athhVar;
        athf athfVar2;
        cayy cayyVar4;
        MessageCoreData messageCoreData;
        cayy cayyVar5;
        cayy cayyVar6 = cayyVar;
        if (fcxyVar instanceof atgd) {
            atgdVar = (atgd) fcxyVar;
            int i = atgdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atgdVar.e = i - Integer.MIN_VALUE;
            } else {
                atgdVar = new atgd(this, fcxyVar);
            }
        }
        Object objC = atgdVar.c;
        Object obj = fcyl.a;
        int i2 = atgdVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            String str = atgjVar.c;
            str.getClass();
            if (str.length() <= 0) {
                throw new IllegalArgumentException("ProcessingId is empty in work handler.");
            }
            athhVarA = athg.a(atgjVar.c);
            if (athhVarA == null) {
                throw new IllegalArgumentException("ProcessingId is null in work handler.");
            }
            ekrw ekrwVarH = atgh.a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVarA);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "handleWork", 118, "FileTransferProcessorHandler.kt")).q("Starting FileTransferProcessor handler.");
            if (this.f.a()) {
                int i3 = ((caxm) cayyVar6.a()).c;
                atgdVar.a = cayyVar6;
                atgdVar.f = athhVarA;
                atgdVar.e = 1;
                objC = b(athhVarA, i3, atgdVar);
                cayyVar2 = cayyVar6;
            } else {
                int i4 = ((caxm) cayyVar6.a()).c;
                atgdVar.a = cayyVar6;
                atgdVar.f = athhVarA;
                atgdVar.e = 2;
                objC = c(athhVarA, i4, atgdVar);
                cayyVar5 = cayyVar6;
            }
            return obj;
        }
        if (i2 == 1) {
            athhVarA = atgdVar.f;
            Object obj2 = atgdVar.a;
            fctl.b(objC);
            cayyVar2 = obj2;
            athfVar = (athf) objC;
            cayyVar3 = cayyVar2;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        fctl.b(objC);
                        return cbcw.k();
                    }
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    return cbcw.i();
                }
                Object obj3 = atgdVar.b;
                athfVar2 = atgdVar.g;
                athhVar = atgdVar.f;
                Object obj4 = atgdVar.a;
                fctl.b(objC);
                messageCoreData = obj3;
                cayyVar4 = obj4;
                if (!(((atim) objC) instanceof atii)) {
                    return cbcw.i();
                }
                if (((eoth) ((aqyj) this.e).a.b()).a("bugle.stop_pwq_if_file_transfer_is_paused") && athfVar2.a.l()) {
                    ekrw ekrwVarH2 = atgh.a.h();
                    ekrwVarH2.X(eksq.a, "BugleFileTransfer");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(coie.j, athhVar);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "handleWork", 156, "FileTransferProcessorHandler.kt")).q("Pipeline is paused. Finalizing work queue request.");
                    return cbcw.i();
                }
                if (cayyVar4.c()) {
                    ekrw ekrwVarH3 = atgh.a.h();
                    ekrwVarH3.X(eksq.a, "BugleFileTransfer");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                    ekrdVar3.X(coie.j, athhVar);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "handleWork", 161, "FileTransferProcessorHandler.kt")).q("Pipeline failed. Retrying.");
                    return cbcw.m();
                }
                if (((aqzs) this.i.b()).a()) {
                    ekrw ekrwVarH4 = atgh.a.h();
                    ekrwVarH4.X(eksq.a, "BugleFileTransfer");
                    ekrd ekrdVar4 = (ekrd) ekrwVarH4;
                    ekrdVar4.X(coie.j, athhVar);
                    ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "handleWork", 169, "FileTransferProcessorHandler.kt")).q("Pipeline failed. Last attempt, marking message as failed.");
                    if (messageCoreData == null) {
                        throw new IllegalArgumentException("Pipeline does not support retries in draft");
                    }
                    atgdVar.a = null;
                    atgdVar.f = null;
                    atgdVar.g = null;
                    atgdVar.b = null;
                    atgdVar.e = 4;
                } else {
                    ekrw ekrwVarH5 = atgh.a.h();
                    ekrwVarH5.X(eksq.a, "BugleFileTransfer");
                    ekrd ekrdVar5 = (ekrd) ekrwVarH5;
                    ekrdVar5.X(coie.j, athhVar);
                    ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "handleWork", 181, "FileTransferProcessorHandler.kt")).q("Pipeline execution failed for last attempt. Marking message as AWAITING_RETRY.");
                    atgdVar.a = null;
                    atgdVar.f = null;
                    atgdVar.g = null;
                    atgdVar.b = null;
                    atgdVar.e = 5;
                }
                return obj;
            }
            athhVarA = atgdVar.f;
            Object obj5 = atgdVar.a;
            fctl.b(objC);
            cayyVar5 = obj5;
            athfVar = (athf) objC;
            cayyVar3 = cayyVar5;
        }
        athhVar = athhVarA;
        cayy cayyVar7 = cayyVar3;
        athfVar2 = athfVar;
        if (this.f.a() && athfVar2 == null) {
            ekrw ekrwVarH6 = atgh.a.h();
            ekrwVarH6.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar6 = (ekrd) ekrwVarH6;
            ekrdVar6.X(coie.j, athhVar);
            ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "handleWork", 132, "FileTransferProcessorHandler.kt")).q("\n            No in progress pipeline found after resuming processing.\n            This usually means the message was already processed by the draft pipeline before\n            the work handler was able to start.\n            Marking message as completed.");
            return cbcw.i();
        }
        athfVar2.getClass();
        MessageCoreData messageCoreDataA = athfVar2.b.a();
        atgdVar.a = cayyVar7;
        atgdVar.f = athhVar;
        atgdVar.g = athfVar2;
        atgdVar.b = messageCoreDataA;
        atgdVar.e = 3;
        Object objC2 = athfVar2.c.c(atgdVar);
        if (objC2 != obj) {
            cayyVar4 = cayyVar7;
            messageCoreData = messageCoreDataA;
            objC = objC2;
            if (!(((atim) objC) instanceof atii)) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(MessageCoreData messageCoreData, athh athhVar, fcxy fcxyVar) throws Throwable {
        atgf atgfVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof atgf) {
            atgfVar = (atgf) fcxyVar;
            int i = atgfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atgfVar.d = i - Integer.MIN_VALUE;
            } else {
                atgfVar = new atgf(this, fcxyVar);
            }
        }
        Object objA = atgfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = atgfVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (messageCoreData == null) {
                ekrw ekrwVarJ = atgh.a.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(coie.j, athhVar);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "markMessageAwaitingRetry", 227, "FileTransferProcessorHandler.kt")).q("No message core data found in processing work handler");
                return fctx.a;
            }
            fcyh fcyhVarA = eicg.a(this.b);
            atge atgeVar = new atge(null, this, messageCoreData);
            atgfVar.a = messageCoreData;
            atgfVar.e = athhVar;
            atgfVar.d = 1;
            objA = fdin.a(fcyhVarA, atgeVar, atgfVar);
            messageCoreData2 = messageCoreData;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = atgfVar.e;
            Object obj = atgfVar.a;
            fctl.b(objA);
            messageCoreData2 = obj;
        }
        if (!((Boolean) objA).booleanValue()) {
            ekrw ekrwVarJ2 = atgh.a.j();
            ekrwVarJ2.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
            ekrdVar2.X(cqnc.b, messageCoreData2.C());
            ekrdVar2.X(cqnc.f, messageCoreData2.F());
            ekrdVar2.X(coie.j, athhVar);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorHandler$FileTransferProcessorInternalHandler", "markMessageAwaitingRetry", 248, "FileTransferProcessorHandler.kt")).q("Failed to update message status to AWAITING_RETRY in work handler.");
        }
        return fctx.a;
    }
}
