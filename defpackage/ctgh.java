package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctgh implements baya, baxz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener");
    public final fcsu b;
    public final fcsu c;
    private final fdjx d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctgh(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.d = fdjxVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b(MessageCoreData messageCoreData) {
        MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
        if (messagePartCoreDataH == null || !messagePartCoreDataH.bj()) {
            return;
        }
        Uri uriT = messagePartCoreDataH.t();
        if (uriT == null) {
            ((ekrd) a.h().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener", "callSafetyCoreAndPersistVerdict", 78, "SpatulaOnImageDownloadedListener.kt")).q("contentUri is null.");
        } else {
            auvw.m(this.d, null, new ctgf(this, uriT, messagePartCoreDataH, messageCoreData, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, MessageIdType messageIdType, fcxy fcxyVar) throws Throwable {
        ctgg ctggVar;
        if (fcxyVar instanceof ctgg) {
            ctggVar = (ctgg) fcxyVar;
            int i = ctggVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctggVar.c = i - Integer.MIN_VALUE;
            } else {
                ctggVar = new ctgg(this, fcxyVar);
            }
        }
        Object objC = ctggVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctggVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ((ekrd) a.e().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener", "insertToolstone", 115, "SpatulaOnImageDownloadedListener.kt")).q("SpatulaToolstoneInserter#insertToolstone executing...");
            cpdn cpdnVar = (cpdn) this.e.b();
            ctggVar.c = 1;
            objC = cpdnVar.c(conversationIdType, messageIdType, ctggVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ((ekrd) a.e().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener", "insertToolstone", 125, "SpatulaOnImageDownloadedListener.kt")).q("SatelliteToolstoneUpdater#insertToolstone toolstone updated.");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baya
    public final void c(MessageCoreData messageCoreData) {
        ((ekrd) a.e().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener", "afterIncomingFileTransferCompleted", 57, "SpatulaOnImageDownloadedListener.kt")).q("spatula afterIncomingFileTransferCompleted");
        if (((csme) this.f.b()).b()) {
            b(messageCoreData);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baxz
    public final void g(MessageCoreData messageCoreData) {
        ((ekrd) a.e().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener", "onBeforeInsertedInTransaction", 66, "SpatulaOnImageDownloadedListener.kt")).t("spatula onBeforeInsertedInTransaction with message: %s", messageCoreData.C());
        if (((csme) this.f.b()).b()) {
            b(messageCoreData);
        }
    }

    @Override // defpackage.baxz
    public final /* synthetic */ void e(String str) {
    }

    @Override // defpackage.baxz
    public final /* synthetic */ void gb(MessageCoreData messageCoreData) {
    }
}
