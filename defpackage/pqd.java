package defpackage;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pqd extends WebMessagePort.WebMessageCallback {
    final /* synthetic */ ppl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pqd(ppl pplVar) {
        this.a = pplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.webkit.WebMessagePort.WebMessageCallback
    public final void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        this.a.a(new ppk(webMessage.getData(), pqr.f(webMessage.getPorts())));
    }
}
