package defpackage;

import com.google.android.ims.events.EventHubProxy;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfdy implements eora {
    final /* synthetic */ EventHubProxy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfdy(EventHubProxy eventHubProxy) {
        this.a = eventHubProxy;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        dhja.i(th, "Failed to send events from proxy %s", this.a.b);
    }

    @Override // defpackage.eora
    public final void b(Object obj) {
    }
}
