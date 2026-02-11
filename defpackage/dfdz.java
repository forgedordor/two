package defpackage;

import android.os.IBinder;
import com.google.android.ims.events.EventHubProxy;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfdz implements IBinder.DeathRecipient {
    final /* synthetic */ EventHubProxy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfdz(EventHubProxy eventHubProxy) {
        this.a = eventHubProxy;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        EventHubProxy eventHubProxy = this.a;
        dhja.c("Process has died: %s", eventHubProxy.b);
        eventHubProxy.j = null;
        eventHubProxy.c = false;
    }
}
