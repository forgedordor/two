package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zjd implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ zjj b;
    final /* synthetic */ MessageId c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zjd(fdpl fdplVar, zjj zjjVar, MessageId messageId) {
        this.a = fdplVar;
        this.b = zjjVar;
        this.c = messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpl
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        Object objA = this.a.a(new zjc(fdpmVar, this.b, this.c), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
