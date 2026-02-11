package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atgs implements atgt {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorWithRetries");
    public final atgk b;
    public final atfx c;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atgs(fcyh fcyhVar, atgk atgkVar, atfx atfxVar) {
        fcyhVar.getClass();
        this.d = fcyhVar;
        this.b = atgkVar;
        this.c = atfxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object c(athh athhVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new atgm(null, this, athhVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (c(r9, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atgt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(athh athhVar, fcxy fcxyVar) throws Throwable {
        atgl atglVar;
        if (fcxyVar instanceof atgl) {
            atglVar = (atgl) fcxyVar;
            int i = atglVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atglVar.c = i - Integer.MIN_VALUE;
            } else {
                atglVar = new atgl(this, fcxyVar);
            }
        }
        Object obj = atglVar.a;
        Object obj2 = fcyl.a;
        int i2 = atglVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorWithRetries", "cancelProcessing", 82, "FileTransferProcessorWithRetries.kt")).q("Cancelling processing and scheduled work item.");
            atfx atfxVar = this.c;
            atglVar.d = athhVar;
            atglVar.c = 1;
            if (atfxVar.a(athhVar, atglVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        athhVar = atglVar.d;
        fctl.b(obj);
        atglVar.d = null;
        atglVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(athh athhVar, fcxy fcxyVar) throws Throwable {
        atgq atgqVar;
        if (fcxyVar instanceof atgq) {
            atgqVar = (atgq) fcxyVar;
            int i = atgqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atgqVar.c = i - Integer.MIN_VALUE;
            } else {
                atgqVar = new atgq(this, fcxyVar);
            }
        }
        Object objA = atgqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atgqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            String strB = athg.b(athhVar);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorWithRetries", "queueWorkItem", 89, "FileTransferProcessorWithRetries.kt")).q("Queueing work item.");
            fcyh fcyhVarA = eicg.a(this.d);
            atgp atgpVar = new atgp(null, this, strB);
            atgqVar.d = athhVar;
            atgqVar.c = 1;
            objA = fdin.a(fcyhVarA, atgpVar, atgqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = atgqVar.d;
            fctl.b(objA);
        }
        objA.getClass();
        Boolean bool = (Boolean) objA;
        bool.booleanValue();
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
        ekrdVar2.X(coie.j, athhVar);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorWithRetries", "queueWorkItem", 103, "FileTransferProcessorWithRetries.kt")).t("Queued work item - %s.", bool);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (c(r9, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atgt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(athh athhVar, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atgn atgnVar;
        if (fcxyVar instanceof atgn) {
            atgnVar = (atgn) fcxyVar;
            int i = atgnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atgnVar.c = i - Integer.MIN_VALUE;
            } else {
                atgnVar = new atgn(this, fcxyVar);
            }
        }
        Object obj = atgnVar.a;
        Object obj2 = fcyl.a;
        int i2 = atgnVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessorWithRetries", "pauseProcessing", 59, "FileTransferProcessorWithRetries.kt")).q("Pausing processing and scheduled work item.");
            atfx atfxVar = this.c;
            atgnVar.d = athhVar;
            atgnVar.c = 1;
            if (atfxVar.d(athhVar, messageCoreData, atgnVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        athhVar = atgnVar.d;
        fctl.b(obj);
        atgnVar.d = null;
        atgnVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (b(r6, r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atgt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atgo atgoVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof atgo) {
            atgoVar = (atgo) fcxyVar;
            int i = atgoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atgoVar.d = i - Integer.MIN_VALUE;
            } else {
                atgoVar = new atgo(this, fcxyVar);
            }
        }
        Object obj = atgoVar.b;
        Object obj2 = fcyl.a;
        int i2 = atgoVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            atfx atfxVar = this.c;
            atgoVar.a = messageCoreData;
            atgoVar.d = 1;
            Object objF = atfxVar.f(messageCoreData, atgoVar);
            messageCoreData2 = messageCoreData;
            if (objF != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        Object obj3 = atgoVar.a;
        fctl.b(obj);
        messageCoreData2 = obj3;
        MessagePartCoreData messagePartCoreDataH = messageCoreData2.H();
        if (messagePartCoreDataH == null) {
            throw new IllegalArgumentException("Can't process message without attachment.");
        }
        athh athhVarZ = messagePartCoreDataH.z();
        if (athhVarZ == null) {
            throw new IllegalArgumentException("Processing id is null.");
        }
        atgoVar.a = null;
        atgoVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (b(r6, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atgt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(athh athhVar, int i, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atgr atgrVar;
        if (fcxyVar instanceof atgr) {
            atgrVar = (atgr) fcxyVar;
            int i2 = atgrVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                atgrVar.c = i2 - Integer.MIN_VALUE;
            } else {
                atgrVar = new atgr(this, fcxyVar);
            }
        }
        Object obj = atgrVar.a;
        Object obj2 = fcyl.a;
        int i3 = atgrVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            atfx atfxVar = this.c;
            atgrVar.d = athhVar;
            atgrVar.c = 1;
            Object objJ = atfxVar.j(athhVar, i, messageCoreData, atgrVar);
            if (objJ != obj2) {
                objJ = fctx.a;
            }
            if (objJ != obj2) {
            }
            return obj2;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        athhVar = atgrVar.d;
        fctl.b(obj);
        atgrVar.d = null;
        atgrVar.c = 2;
    }
}
