package defpackage;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abtp {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abtp(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final abto a(WebView webView, abtd abtdVar, WebChromeClient webChromeClient) {
        ains ainsVar = (ains) this.a.b();
        ainsVar.getClass();
        webView.getClass();
        return new abto(ainsVar, webView, abtdVar, webChromeClient);
    }
}
