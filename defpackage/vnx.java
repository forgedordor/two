package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.emergency.EmergencyConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vnx extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    /* synthetic */ boolean c;
    final /* synthetic */ vod d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnx(vod vodVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.d = vodVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        vnx vnxVar = new vnx(this.d, (fcxy) obj3);
        vnxVar.b = (ekgb) obj;
        vnxVar.c = zBooleanValue;
        return vnxVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        final boolean z;
        final ResolvedRecipient resolvedRecipient;
        boolean z2;
        ResolvedRecipient resolvedRecipient2;
        String string;
        fcyl fcylVar = fcyl.a;
        dihq dihqVar = null;
        if (this.a == 0) {
            fctl.b(obj);
            ekgb ekgbVar = (ekgb) this.b;
            z = this.c;
            if (((Boolean) ((cczi) crvx.a.get()).e()).booleanValue()) {
                vod vodVar = this.d;
                if (!(vodVar.d instanceof EmergencyConversationId)) {
                    resolvedRecipient = (ResolvedRecipient) fcva.Y(ekgbVar);
                    if (resolvedRecipient == null || !resolvedRecipient.B()) {
                        return null;
                    }
                    if (!resolvedRecipient.D()) {
                        this.b = resolvedRecipient;
                        this.c = z;
                        this.a = 1;
                        Object objC = vodVar.c(this);
                        if (objC == fcylVar) {
                            return fcylVar;
                        }
                        z2 = z;
                        resolvedRecipient2 = resolvedRecipient;
                        obj = objC;
                    }
                    final vod vodVar2 = this.d;
                    if (z) {
                        string = vodVar2.a.getString(R.string.subscribe_action_title);
                        string.getClass();
                    } else {
                        string = vodVar2.a.getString(R.string.unsubscribe_action_title);
                        string.getClass();
                    }
                    dihqVar = new dihq(string, null, false, true, false, false, null, false, null, new fdae() { // from class: vnu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            final vod vodVar3 = vodVar2;
                            boolean z3 = z;
                            final ResolvedRecipient resolvedRecipient3 = resolvedRecipient;
                            if (z3) {
                                ((crwg) vodVar3.h.b()).c("Bugle.Spam.ChatbotUnsubscribe.OverflowMenu.Unsubscribe.Count");
                                vodVar3.g.b(new fdap() { // from class: vnv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        vod vodVar4 = vodVar3;
                                        return ((ctez) vodVar4.f.b()).a((ahat) obj2, resolvedRecipient3, vodVar4.c.d(), crvz.d);
                                    }
                                });
                            } else {
                                ((crwg) vodVar3.h.b()).c("Bugle.Spam.ChatbotUnsubscribe.OverflowMenu.Subscribe.Count");
                                auvw.m(vodVar3.b, null, new vnw(vodVar3, resolvedRecipient3, null), 3);
                            }
                            return fctx.a;
                        }
                    }, 1014);
                }
            }
            return dihqVar;
        }
        z2 = this.c;
        resolvedRecipient2 = (ResolvedRecipient) this.b;
        fctl.b(obj);
        if (((Boolean) obj).booleanValue()) {
            return null;
        }
        resolvedRecipient = resolvedRecipient2;
        z = z2;
        final vod vodVar22 = this.d;
        if (z) {
        }
        dihqVar = new dihq(string, null, false, true, false, false, null, false, null, new fdae() { // from class: vnu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                final vod vodVar3 = vodVar22;
                boolean z3 = z;
                final ResolvedRecipient resolvedRecipient3 = resolvedRecipient;
                if (z3) {
                    ((crwg) vodVar3.h.b()).c("Bugle.Spam.ChatbotUnsubscribe.OverflowMenu.Unsubscribe.Count");
                    vodVar3.g.b(new fdap() { // from class: vnv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            vod vodVar4 = vodVar3;
                            return ((ctez) vodVar4.f.b()).a((ahat) obj2, resolvedRecipient3, vodVar4.c.d(), crvz.d);
                        }
                    });
                } else {
                    ((crwg) vodVar3.h.b()).c("Bugle.Spam.ChatbotUnsubscribe.OverflowMenu.Subscribe.Count");
                    auvw.m(vodVar3.b, null, new vnw(vodVar3, resolvedRecipient3, null), 3);
                }
                return fctx.a;
            }
        }, 1014);
        return dihqVar;
    }
}
