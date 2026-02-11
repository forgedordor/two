package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvqm implements fdae {
    final /* synthetic */ cvqp a;
    final /* synthetic */ cvqu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvqm(cvqp cvqpVar, cvqu cvquVar) {
        this.a = cvqpVar;
        this.b = cvquVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final /* bridge */ /* synthetic */ Object invoke() {
        ResolvedRecipient resolvedRecipient = this.b.b;
        cvqp cvqpVar = this.a;
        auvw.k(cvqpVar.d, null, null, new cvqn(resolvedRecipient, cvqpVar, null), 3);
        return fctx.a;
    }
}
