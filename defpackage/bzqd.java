package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzqd implements bzqa {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsMediaBugleDbHelperImpl");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final aqmq f;
    private final bxlc g;
    private final byeq h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzqd(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, bxlc bxlcVar, aqmq aqmqVar, fdjx fdjxVar, byeq byeqVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        bxlcVar.getClass();
        aqmqVar.getClass();
        fdjxVar.getClass();
        byeqVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.g = bxlcVar;
        this.f = aqmqVar;
        this.h = byeqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.bzqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(final PartsTable.BindData bindData, ConversationIdType conversationIdType, final MessageIdType messageIdType, final String str, final Uri uri, fcxy fcxyVar) throws Throwable {
        bzqc bzqcVar;
        if (fcxyVar instanceof bzqc) {
            bzqcVar = (bzqc) fcxyVar;
            int i = bzqcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzqcVar.c = i - Integer.MIN_VALUE;
            } else {
                bzqcVar = new bzqc(this, fcxyVar);
            }
        }
        Object obj = bzqcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzqcVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.h.b("CmsMediaBugleDbHelper#updateBugleDbForMediaUri", new Runnable() { // from class: bzqb
                /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    bzqd bzqdVar = this.a;
                    bbae bbaeVar = (bbae) bzqdVar.e.b();
                    PartsTable.BindData bindData2 = bindData;
                    ConversationIdType conversationIdTypeU = bindData2.u();
                    MessageIdType messageIdType2 = messageIdType;
                    String str2 = str;
                    bbaeVar.i(conversationIdTypeU, messageIdType2, str2, uri);
                    String[] strArr = PartsTable.a;
                    bsjh bsjhVar = new bsjh();
                    bsjhVar.ap("updateBugleDbForMediaUri");
                    bsjhVar.f(bvdl.CMS_MEDIA_DOWNLOADED);
                    bsjhVar.c(str2);
                    try {
                        if (bzqdVar.f.a()) {
                            bfrj bfrjVarB = ((baua) bzqdVar.b.b()).b(bindData2.u());
                            try {
                                bfrjVarB.moveToFirst();
                                if (!fdbq.f(bfrjVarB.g(), bindData2.v())) {
                                    ekrw ekrwVarH = bzqd.a.h();
                                    ekrwVarH.X(eksq.a, "BugleCms");
                                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsMediaBugleDbHelperImpl", "updateConversationPreviewContentUriOptimized", 116, "CmsMediaBugleDbHelperImpl.kt")).I("updateConversationPreviewContentUri skipped because the media part isn't associated with the last message in the conversation. partId=%s partMessageId=%s lastMessageId=%s", bindData2.K(), bindData2.v(), bfrjVarB.g());
                                    fczl.a(bfrjVarB, null);
                                    return;
                                }
                                MessageCoreData messageCoreDataW = ((baxe) bzqdVar.d.b()).w(bfrjVarB.g());
                                String[] strArr2 = botm.a;
                                bote boteVar = new bote();
                                boteVar.ap("updateConversationPreviewContentUri");
                                baxe.W(messageCoreDataW, boteVar, null);
                                ((bakt) bzqdVar.c.b()).W(bindData2.u(), boteVar);
                                fczl.a(bfrjVarB, null);
                                return;
                            } finally {
                            }
                        } else {
                            bgvb bgvbVarA = ((baua) bzqdVar.b.b()).a(bindData2.u());
                            try {
                                bgvbVarA.moveToFirst();
                                if (!fdbq.f(bgvbVarA.j(), bindData2.v())) {
                                    ekrw ekrwVarH2 = bzqd.a.h();
                                    ekrwVarH2.X(eksq.a, "BugleCms");
                                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsMediaBugleDbHelperImpl", "updateConversationPreviewContentUriLegacy", 148, "CmsMediaBugleDbHelperImpl.kt")).I("updateConversationPreviewContentUri skipped because the media part isn't associated with the last message in the conversation. partId=%s partMessageId=%s lastMessageId=%s", bindData2.K(), bindData2.v(), bgvbVarA.j());
                                    fczl.a(bgvbVarA, null);
                                    return;
                                }
                                MessageCoreData messageCoreDataW2 = ((baxe) bzqdVar.d.b()).w(bgvbVarA.j());
                                String[] strArr3 = botm.a;
                                bote boteVar2 = new bote();
                                boteVar2.ap("updateConversationPreviewContentUri");
                                baxe.W(messageCoreDataW2, boteVar2, null);
                                ((bakt) bzqdVar.c.b()).W(bindData2.u(), boteVar2);
                                fczl.a(bgvbVarA, null);
                                return;
                            } finally {
                            }
                        }
                    } catch (Exception e) {
                        ekrw ekrwVarJ = bzqd.a.j();
                        ekrwVarJ.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsMediaBugleDbHelperImpl", "updateBugleDbForMediaUriAndNotify$lambda$0", 80, "CmsMediaBugleDbHelperImpl.kt")).D("updateConversationPreviewContentUri failed. msgId=$%s partId=%s", messageIdType2, str2);
                    }
                    ekrw ekrwVarJ2 = bzqd.a.j();
                    ekrwVarJ2.X(eksq.a, "BugleCms");
                    ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsMediaBugleDbHelperImpl", "updateBugleDbForMediaUriAndNotify$lambda$0", 80, "CmsMediaBugleDbHelperImpl.kt")).D("updateConversationPreviewContentUri failed. msgId=$%s partId=%s", messageIdType2, str2);
                }
            });
            eijuVarB.getClass();
            bzqcVar.d = conversationIdType;
            bzqcVar.e = messageIdType;
            bzqcVar.c = 1;
            if (fdxs.c(eijuVarB, bzqcVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            messageIdType = bzqcVar.e;
            conversationIdType = bzqcVar.d;
            fctl.b(obj);
        }
        bxlc bxlcVar = this.g;
        String[] strArr = PartsTable.a;
        bxlcVar.l(conversationIdType, messageIdType, "parts");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzqa
    public final void b(bvdl bvdlVar, ConversationIdType conversationIdType, MessageIdType messageIdType, String str) {
        bvdlVar.getClass();
        conversationIdType.getClass();
        messageIdType.getClass();
        str.getClass();
        String[] strArr = PartsTable.a;
        bsjh bsjhVar = new bsjh();
        bsjhVar.ap("updateAndNotifyCmsAttachmentProcessingStatus");
        bsjhVar.f(bvdlVar);
        bsjhVar.c(str);
        this.g.l(conversationIdType, messageIdType, "parts");
    }
}
