package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akde extends fcyz implements fdat {
    int a;
    final /* synthetic */ BugleConversation b;
    final /* synthetic */ akdg c;
    final /* synthetic */ akcy d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akde(fcxy fcxyVar, BugleConversation bugleConversation, akdg akdgVar, akcy akcyVar) {
        super(2, fcxyVar);
        this.b = bugleConversation;
        this.c = akdgVar;
        this.d = akcyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akde) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r5.c(r1, r2, r4) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        BugleConversation bugleConversation = this.b;
        akdo akdoVar = akdo.a;
        this.a = 1;
        obj = akdoVar.a(bugleConversation, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (!((Boolean) obj).booleanValue()) {
            ((ekrd) akdg.a.h().h("com/google/android/apps/messaging/shared/api/messaging/conversation/customtheme/controller/RichThemeControllerImpl$sendRichTheme$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 103, "RichThemeControllerImpl.kt")).q("Capability check failed. Not sending custom theme selection.");
            return fctx.a;
        }
        akdg akdgVar = this.c;
        BugleConversation bugleConversation2 = this.b;
        akcy akcyVar = this.d;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        akde akdeVar = new akde(fcxyVar, this.b, this.c, this.d);
        akdeVar.e = obj;
        return akdeVar;
    }
}
