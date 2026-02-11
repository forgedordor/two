package defpackage;

import android.net.Uri;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctgf extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctgh b;
    final /* synthetic */ Uri c;
    final /* synthetic */ MessagePartCoreData d;
    final /* synthetic */ MessageCoreData e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctgf(ctgh ctghVar, Uri uri, MessagePartCoreData messagePartCoreData, MessageCoreData messageCoreData, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctghVar;
        this.c = uri;
        this.d = messagePartCoreData;
        this.e = messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctgf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (r13.a(r4, r1, r12) == r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Exception e) {
            ((ekrd) ((ekrd) ctgh.a.j()).g(e).h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener$callSafetyCoreAndPersistVerdict$1$1", "invokeSuspend", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "SpatulaOnImageDownloadedListener.kt")).q("fail to handle safetyCore verdict");
        }
        if (i == 0) {
            fctl.b(obj);
            cslj csljVar = (cslj) this.b.b.b();
            Uri uri = this.c;
            this.a = 1;
            obj = csljVar.a(uri, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            MessagePartCoreData messagePartCoreDataA = ((bbae) this.b.c.b()).a(this.d.W());
            ((ekrd) ctgh.a.e().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener$callSafetyCoreAndPersistVerdict$1$1", "invokeSuspend", 105, "SpatulaOnImageDownloadedListener.kt")).t("persisted part: %s", messagePartCoreDataA == null ? messagePartCoreDataA.F() : null);
            return fctx.a;
        }
        fctl.b(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        bvdq bvdqVar = zBooleanValue ? bvdq.POSITIVE_VERDICT_REQUIRE_SPEEDBUMP : bvdq.NEGATIVE_VERDICT_DISPLAY_IMAGE;
        bbae bbaeVar = (bbae) this.b.c.b();
        MessagePartCoreData messagePartCoreData = this.d;
        ConversationIdType conversationIdTypeA = messagePartCoreData.A();
        MessageIdType messageIdTypeB = messagePartCoreData.B();
        String strW = messagePartCoreData.W();
        if (crtr.e()) {
            eieu eieuVarK = eiiy.k("MessagePartDatabaseOperations#updateMessagePartImageDisplayState");
            try {
                String[] strArr = PartsTable.a;
                bsjh bsjhVar = new bsjh();
                bsjhVar.ap("updateMessagePartImageDisplayState");
                bsjhVar.q(bvdqVar);
                bbaeVar.f(conversationIdTypeA, messageIdTypeB, strW, bsjhVar);
                eieuVarK.close();
            } finally {
            }
        }
        if (zBooleanValue) {
            ctgh ctghVar = this.b;
            MessageCoreData messageCoreData = this.e;
            ConversationIdType conversationIdTypeA2 = messageCoreData.A();
            conversationIdTypeA2.getClass();
            MessageIdType messageIdTypeC = messageCoreData.C();
            messageIdTypeC.getClass();
            this.a = 2;
        }
        MessagePartCoreData messagePartCoreDataA2 = ((bbae) this.b.c.b()).a(this.d.W());
        ((ekrd) ctgh.a.e().h("com/google/android/apps/messaging/spam/spatula/SpatulaOnImageDownloadedListener$callSafetyCoreAndPersistVerdict$1$1", "invokeSuspend", 105, "SpatulaOnImageDownloadedListener.kt")).t("persisted part: %s", messagePartCoreDataA2 == null ? messagePartCoreDataA2.F() : null);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctgf(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
