package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class voz implements vpq {
    public final Context a;
    public final fdjx b;
    public final csze c;
    public final fcsu d;
    public final fcsu e;
    private final ahax f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public voz(Context context, fdjx fdjxVar, csze cszeVar, fcsu fcsuVar, fcsu fcsuVar2, ahax ahaxVar) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        ahaxVar.getClass();
        this.a = context;
        this.b = fdjxVar;
        this.c = cszeVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = ahaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0102, code lost:
    
        if (r10 != r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vpq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ekgb ekgbVar, ConversationId conversationId, fcxy fcxyVar) throws Throwable {
        vov vovVar;
        ConversationId conversationId2;
        ekgb ekgbVar2;
        Object obj;
        final ConversationId conversationId3;
        ConversationId conversationId4;
        ekgb ekgbVar3;
        if (fcxyVar instanceof vov) {
            vovVar = (vov) fcxyVar;
            int i = vovVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                vovVar.e = i - Integer.MIN_VALUE;
            } else {
                vovVar = new vov(this, fcxyVar);
            }
        }
        Object objG = vovVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = vovVar.e;
        if (i2 == 0) {
            fctl.b(objG);
            int size = ekgbVar.size();
            ekgbVar2 = ekgbVar;
            conversationId2 = conversationId;
            if (size == 1) {
                csyj csyjVar = (csyj) this.d.b();
                Object objX = fcva.X(ekgbVar);
                objX.getClass();
                vovVar.a = ekgbVar;
                vovVar.b = conversationId;
                vovVar.e = 1;
                objG = csyjVar.g((ResolvedRecipient) objX, vovVar);
                ekgbVar3 = ekgbVar;
                conversationId4 = conversationId;
            } else {
                csyj csyjVar2 = (csyj) this.d.b();
                vovVar.a = ekgbVar2;
                vovVar.b = conversationId2;
                vovVar.e = 2;
                objG = csyjVar2.d(vovVar);
                if (objG != fcylVar) {
                    ConversationId conversationId5 = conversationId2;
                    obj = ekgbVar2;
                    conversationId3 = conversationId5;
                    if (!((Boolean) objG).booleanValue()) {
                    }
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj2 = vovVar.b;
            Object obj3 = vovVar.a;
            fctl.b(objG);
            ekgbVar3 = obj3;
            conversationId4 = obj2;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                ((Boolean) objG).booleanValue();
                return fctx.a;
            }
            Object obj4 = vovVar.b;
            obj = vovVar.a;
            fctl.b(objG);
            conversationId3 = obj4;
            if (!((Boolean) objG).booleanValue()) {
                this.c.b(4);
                final ekgb ekgbVar4 = (ekgb) obj;
                this.f.a(new aadg(new fdae() { // from class: vor
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        this.a.c.b(5);
                        return fctx.a;
                    }
                }, new fdae() { // from class: vos
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        voz vozVar = this.a;
                        auvw.k(vozVar.b, null, null, new voy(vozVar, ekgbVar4, conversationId3, null), 3);
                        return fctx.a;
                    }
                }));
                return fctx.a;
            }
            csyj csyjVar3 = (csyj) this.d.b();
            vovVar.a = null;
            vovVar.b = null;
            vovVar.e = 3;
            objG = csyjVar3.a((ekgb) obj, conversationId3, vovVar);
        }
        ekgbVar2 = ekgbVar3;
        conversationId2 = conversationId4;
        if (((Boolean) objG).booleanValue()) {
            Object objX2 = fcva.X(ekgbVar3);
            objX2.getClass();
            final ResolvedRecipient resolvedRecipient = (ResolvedRecipient) objX2;
            this.c.b(7);
            ahax ahaxVar = this.f;
            String strA = aqbw.a() ? cssf.a(resolvedRecipient.x(true)) : resolvedRecipient.x(true);
            strA.getClass();
            ahaxVar.a(new aadc(strA, new fdae() { // from class: vot
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    this.a.c.b(8);
                    return fctx.a;
                }
            }, new fdae() { // from class: vou
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    voz vozVar = this.a;
                    auvw.k(vozVar.b, null, null, new vox(vozVar, resolvedRecipient, null), 3);
                    return fctx.a;
                }
            }));
            return fctx.a;
        }
        csyj csyjVar22 = (csyj) this.d.b();
        vovVar.a = ekgbVar2;
        vovVar.b = conversationId2;
        vovVar.e = 2;
        objG = csyjVar22.d(vovVar);
        if (objG != fcylVar) {
        }
        return fcylVar;
    }
}
