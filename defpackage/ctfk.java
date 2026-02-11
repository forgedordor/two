package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctfk extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctfl b;
    final /* synthetic */ ConversationId c;
    final /* synthetic */ ResolvedRecipient d;
    final /* synthetic */ crwz e;
    final /* synthetic */ String f;
    final /* synthetic */ boolean g;
    final /* synthetic */ crvz h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctfk(ctfl ctflVar, ConversationId conversationId, ResolvedRecipient resolvedRecipient, crwz crwzVar, String str, boolean z, crvz crvzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctflVar;
        this.c = conversationId;
        this.d = resolvedRecipient;
        this.e = crwzVar;
        this.f = str;
        this.g = z;
        this.h = crvzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctfk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
    
        if (r1.a(r3, r10) == r0) goto L15;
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
        eiju eijuVarD = ((ajln) this.b.d.b()).D(this.c, this.d, this.e, this.f, this.g, this.h);
        eijuVarD.getClass();
        this.a = 1;
        if (fdxs.c(eijuVarD, this) != fcylVar) {
        }
        return fcylVar;
        if (this.g) {
            ctfl ctflVar = this.b;
            aaft aaftVar = (aaft) ctflVar.e.b();
            String string = ctflVar.a.getString(R.string.unsubscribe_report_snackbar_message_2024_11_26, this.d.g().F().a);
            string.getClass();
            aafw aafwVar = new aafw(string, null, false, 0, null, 125);
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctfk(this.b, this.c, this.d, this.e, this.f, this.g, this.h, fcxyVar);
    }
}
