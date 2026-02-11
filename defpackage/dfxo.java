package defpackage;

import android.content.Context;
import com.google.android.rcs.client.messaging.TriggerGroupNotificationRequest;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfxo {
    private final fcsu a;
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfxo(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dfxn a(TriggerGroupNotificationRequest triggerGroupNotificationRequest) {
        triggerGroupNotificationRequest.getClass();
        return new dfxn(triggerGroupNotificationRequest, (Context) this.a.b(), (efpp) this.b.b(), (efqv) this.c.b(), this.d, (eosc) this.e.b());
    }
}
