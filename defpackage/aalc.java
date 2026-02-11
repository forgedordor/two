package defpackage;

import com.google.android.apps.messaging.conversation2.viewmodel.ConversationViewModel;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aalc extends fcyz implements fdat {
    int a;
    final /* synthetic */ ConversationViewModel b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aalc(ConversationViewModel conversationViewModel, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = conversationViewModel;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aalc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        if (r1.a(r2, r4) == r0) goto L15;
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
        ConversationViewModel conversationViewModel = this.b;
        this.a = 1;
        obj = fdtc.a(conversationViewModel.m, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            ConversationViewModel conversationViewModel2 = this.b;
            fdpl fdplVarB = fdsc.b(new aalb(conversationViewModel2.l.a()), 1);
            aaky aakyVar = new aaky(conversationViewModel2);
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aalc(this.b, fcxyVar);
    }
}
