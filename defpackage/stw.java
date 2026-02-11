package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class stw extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ stx d;
    final /* synthetic */ MessageCoreData e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public stw(stx stxVar, MessageCoreData messageCoreData, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = stxVar;
        this.e = messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((stw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0096, code lost:
    
        if (r11 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r11 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0096 -> B:17:0x0099). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fdep fdepVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            stx stxVar = this.d;
            eksp ekspVar = stx.a;
            this.c = 1;
            obj = stxVar.b.b(this);
        } else {
            if (i != 1) {
                Object obj3 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                fdep fdepVar2 = obj3;
                fdepVar = fdepVar2;
                if (fdepVar.hasNext()) {
                    MessagePartCoreData messagePartCoreData = (MessagePartCoreData) fdepVar.next();
                    ((eksl) stx.a.h()).q("Triggering automatic transcription of incoming message part.");
                    aoof aoofVar = ((stx) obj2).c;
                    ConversationIdType conversationIdTypeA = messagePartCoreData.A();
                    conversationIdTypeA.getClass();
                    MessageIdType messageIdTypeB = messagePartCoreData.B();
                    messageIdTypeB.getClass();
                    String strW = messagePartCoreData.W();
                    strW.getClass();
                    Uri uriT = messagePartCoreData.t();
                    uriT.getClass();
                    aoog aoogVar = new aoog(conversationIdTypeA, messageIdTypeB, strW, uriT, false);
                    this.a = obj2;
                    this.b = fdepVar;
                    this.c = 2;
                    obj = aoofVar.b(aoogVar, this);
                    fdepVar2 = fdepVar;
                }
                return fctx.a;
            }
            fctl.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            fdeq fdeqVar = new fdeq(fcva.ax(this.e.M()), true, new fdap() { // from class: stv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj4) {
                    MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) obj4;
                    boolean z = false;
                    if (messagePartCoreData2.aY() && messagePartCoreData2.t() != null) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            });
            obj2 = this.d;
            fdepVar = new fdep(fdeqVar);
            if (fdepVar.hasNext()) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new stw(this.d, this.e, fcxyVar);
    }
}
