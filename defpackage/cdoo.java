package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdoo extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cdoq c;
    final /* synthetic */ ConversationIdType d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdoo(cdoq cdoqVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cdoqVar;
        this.d = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdoo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if (r6 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if (r6 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (r6 == r0) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0062 -> B:19:0x0064). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.c.a.e(new BugleConversationId(this.d)).b();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
        } else if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                this.c.b();
                return obj;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            Iterator it2 = obj2;
            it = it2;
            if (obj != anvg.b) {
                if (!it.hasNext()) {
                    eiju eijuVarS = ((ResolvedRecipient) it.next()).s();
                    this.a = it;
                    this.b = 2;
                    obj = fdxs.c(eijuVarS, this);
                    it2 = it;
                }
                return fcylVar;
            }
            z = false;
            eiju eijuVarA = this.c.b.A(new BugleConversationId(this.d), !z ? akbl.b : akbl.c);
            eijuVarA.getClass();
            this.a = null;
            this.b = 3;
            obj = fdxs.c(eijuVarA, this);
        }
        ekgb ekgbVar = (ekgb) obj;
        ekgbVar.getClass();
        if (!ekgbVar.isEmpty()) {
            it = ekgbVar.iterator();
            if (!it.hasNext()) {
            }
            return fcylVar;
        }
        eiju eijuVarA2 = this.c.b.A(new BugleConversationId(this.d), !z ? akbl.b : akbl.c);
        eijuVarA2.getClass();
        this.a = null;
        this.b = 3;
        obj = fdxs.c(eijuVarA2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdoo(this.c, this.d, fcxyVar);
    }
}
