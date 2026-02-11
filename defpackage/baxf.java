package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class baxf {
    private final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public baxf(fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(MessageCoreData messageCoreData, int i) {
        if (messageCoreData.dg()) {
            return 0;
        }
        if (messageCoreData.cl()) {
            return (((chwq) this.b.b()).d() == 1 && messageCoreData.ch()) ? 0 : 1;
        }
        return ((bagw) this.a.b()).a(cssr.a(messageCoreData.as(), ""), i, messageCoreData.M(), "automatic fallback message");
    }
}
