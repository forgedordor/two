package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmxh implements bayg {
    private final cmxn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmxh(cmxn cmxnVar) {
        this.a = cmxnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayg
    public final eieu a() {
        return eiiy.k("MessageLatencyAnalytics::onProcessDeliverSuccess");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayg
    public final void b(MessageCoreData messageCoreData) {
        fhaz fhazVarAJ = messageCoreData.aJ();
        if (fhazVarAJ == null) {
            return;
        }
        dzfh dzfhVarA = dzfh.a(new dzfh("ToDelivered"), cmxn.a(messageCoreData.d()));
        cmxn cmxnVar = this.a;
        String str = fhazVarAJ.b;
        messageCoreData.cl();
        cmxnVar.j(str, dzfhVarA, cmxn.i);
    }
}
