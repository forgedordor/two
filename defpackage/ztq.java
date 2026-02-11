package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.RbmSuggestionData;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ztq extends fcyz implements fdat {
    int a;
    final /* synthetic */ RbmSuggestionData b;
    final /* synthetic */ ztv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztq(RbmSuggestionData rbmSuggestionData, ztv ztvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = rbmSuggestionData;
        this.c = ztvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ztq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r12 != r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ac, code lost:
    
        if (r12 != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d2, code lost:
    
        if (r12 != r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        if (r12 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010e, code lost:
    
        if (r12 != r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef A[Catch: ajlf -> 0x0022, PHI: r12
      0x00ef: PHI (r12v33 java.lang.Object) = (r12v28 java.lang.Object), (r12v0 java.lang.Object) binds: [B:36:0x00ec, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ajlf -> 0x0022, blocks: (B:8:0x0018, B:41:0x0111, B:9:0x001d, B:38:0x00ef, B:35:0x00dc), top: B:46:0x000e }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean zBooleanValue;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (ajlf e) {
            ((ekrd) ztv.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl$onRbmSuggestionClick$1$1", "invokeSuspend", 772, "SuggestionUiAdapterImpl.kt")).t("Failed to accept suggestion: %s", e);
        }
        if (i == 0) {
            fctl.b(obj);
            RbmSuggestionData rbmSuggestionData = this.b;
            ConversationSuggestion conversationSuggestion = rbmSuggestionData.b;
            switch (conversationSuggestion.getSuggestionType()) {
                case 0:
                    eiju eijuVarH = this.c.i.h(this.b);
                    this.a = 4;
                    obj = fdxs.c(eijuVarH, this);
                    if (obj == fcylVar) {
                        ztv ztvVar = this.c;
                        ((ynm) ztvVar.G.b()).c();
                        eiju eijuVarB = ztvVar.j.b((ajlx) obj);
                        eijuVarB.getClass();
                        this.a = 5;
                        obj = fdxs.c(eijuVarB, this);
                        break;
                    }
                    return fcylVar;
                case 1:
                case 2:
                case 3:
                case 4:
                    ztv ztvVar2 = this.c;
                    this.a = 1;
                    obj = ztvVar2.f(rbmSuggestionData, this);
                    break;
                case 5:
                    ((vwg) this.c.o.b()).c(new vwe(xhc.a));
                    eiju eijuVarH2 = this.c.i.h(this.b);
                    this.a = 4;
                    obj = fdxs.c(eijuVarH2, this);
                    if (obj == fcylVar) {
                    }
                    return fcylVar;
                case 6:
                case 7:
                default:
                    ((ekrd) ztv.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl$onRbmSuggestionClick$1$1", "invokeSuspend", 757, "SuggestionUiAdapterImpl.kt")).r("Unexpected RBM suggestion type (%s) clicked", this.b.b.getSuggestionType());
                    return fctx.a;
                case 8:
                case 9:
                case 10:
                    final ztv ztvVar3 = this.c;
                    this.a = 3;
                    final aaab aaabVar = (aaab) ztv.b.get(new Integer(conversationSuggestion.getSuggestionType()));
                    final String propertyValue = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER);
                    if (propertyValue != null && aaabVar != null) {
                        final String propertyValue2 = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_COMPOSE_ACTION_DRAFT_TEXT);
                        ztvVar3.C.b(new fdap() { // from class: zrw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                ((ahat) obj2).getClass();
                                final ztv ztvVar4 = ztvVar3;
                                final String str = propertyValue;
                                final String str2 = propertyValue2;
                                final aaab aaabVar2 = aaabVar;
                                return new zzy(new fdae() { // from class: zrn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ztv ztvVar5 = ztvVar4;
                                        auvw.k(ztvVar5.e, null, null, new zsh(ztvVar5, str, str2, aaabVar2, null), 3);
                                        return fctx.a;
                                    }
                                }, str, aaabVar2);
                            }
                        });
                        ztvVar3.l(aaabVar);
                        obj = true;
                        break;
                    } else {
                        obj = false;
                        break;
                    }
                case 11:
                    ztv ztvVar4 = this.c;
                    this.a = 2;
                    obj = ztvVar4.g(rbmSuggestionData, this);
                    break;
            }
        } else if (i == 1) {
            fctl.b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else if (i == 2) {
            fctl.b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else if (i == 3) {
            fctl.b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else {
            if (i != 4) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            ztv ztvVar5 = this.c;
            ((ynm) ztvVar5.G.b()).c();
            eiju eijuVarB2 = ztvVar5.j.b((ajlx) obj);
            eijuVarB2.getClass();
            this.a = 5;
            obj = fdxs.c(eijuVarB2, this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ztq(this.b, this.c, fcxyVar);
    }
}
