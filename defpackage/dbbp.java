package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import j$.time.Duration;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbbp extends WebView {
    public static final Duration a = eoob.g(3);
    public static final List b = fcva.g("https://www.youtube.com/*", "https://www.google.com/*", "https://googleads.g.doubleclick.net/*", "https://ad.doubleclick.net/*", "https://static.doubleclick.net/*", "https://jnn-pa.googleapis.com/*", "https://play.google.com/*", "https://*.gstatic.com/*", "https://*.googlevideo.com/*", "https://*.googlesyndication.com/*", "https://*.ggpht.com/*", "https://*.ytimg.com/*");
    public static final ekrg c = ekrg.c("com/google/android/apps/messaging/youtube/YouTubePlayerWebView");
    public final fdkf d;
    public final fduf e;
    public final fduf f;
    public final fduf g;
    public ppj h;
    public final fdvc i;
    public final fdvc j;
    private final fdjx k;

    /* compiled from: PG */
    public interface a {
        fdjx gA();

        void iZ();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbbp(Context context) {
        super(context);
        fduf fdufVarA = fdvf.a(dbbm.a);
        this.e = fdufVarA;
        this.f = fdvf.a(dbbe.a);
        fduf fdufVarA2 = fdvf.a(false);
        this.g = fdufVarA2;
        this.i = new fduh(fdufVarA);
        this.j = new fduh(fdufVarA2);
        a aVar = (a) ehli.a(getContext(), a.class);
        this.k = aVar.gA();
        aVar.iZ();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Context context2 = getContext();
        context2.getClass();
        setWebViewClient(new dbbq(context2));
        setWebChromeClient(new WebChromeClient());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUseWideViewPort(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setMixedContentMode(1);
        this.d = auvw.e(kol.a(new koi() { // from class: dbba
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.koi
            public final Object a(final kog kogVar) {
                Set setB = fcwm.b("https://www.google.com");
                final dbbp dbbpVar = this.a;
                pps.b(dbbpVar, "messagingChannel", setB, new ppr() { // from class: dbaz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
                    @Override // defpackage.ppr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(ppk ppkVar, boolean z, ppj ppjVar) throws JSONException {
                        Object dbbcVar;
                        dbbp dbbpVar2 = dbbpVar;
                        dbbpVar2.h = ppjVar;
                        String strA = ppkVar.a();
                        if (strA == null) {
                            strA = "";
                        }
                        JSONObject jSONObject = new JSONObject(strA);
                        String string = jSONObject.getString("event");
                        switch (string.hashCode()) {
                            case -1349867671:
                                if (string.equals("onError")) {
                                    fduf fdufVar = dbbpVar2.f;
                                    int i = jSONObject.getInt("errorCode");
                                    String strOptString = jSONObject.optString("videoId", "");
                                    strOptString.getClass();
                                    if (i == 2) {
                                        dbbcVar = new dbbc(strOptString);
                                    } else if (i == 5) {
                                        dbbcVar = new dbbb(strOptString);
                                    } else if (i == 150) {
                                        dbbcVar = new dbbf(strOptString);
                                    } else if (i == 100) {
                                        dbbcVar = new dbbg(strOptString);
                                    } else if (i != 101) {
                                        dbbcVar = dbbe.a;
                                    }
                                    fdufVar.f(dbbcVar);
                                    break;
                                }
                                break;
                            case -1338265852:
                                if (string.equals("onReady")) {
                                    kogVar.b(fctx.a);
                                    break;
                                }
                                break;
                            case -83285297:
                                if (string.equals("onInitialize")) {
                                    ppj ppjVar2 = dbbpVar2.h;
                                    if (ppjVar2 == null) {
                                        fdbq.c("activeReplyProxy");
                                        ppjVar2 = null;
                                    }
                                    ppjVar2.a(new JSONObject().put("event", "createPlayer").toString());
                                    break;
                                }
                                break;
                            case 163643190:
                                if (string.equals("onFullscreenToggled")) {
                                    fduf fdufVar2 = dbbpVar2.g;
                                    do {
                                    } while (!fdufVar2.g(fdufVar2.c(), Boolean.valueOf(!((Boolean) r9).booleanValue())));
                                }
                                break;
                            case 1201265730:
                                if (string.equals("onStateChange")) {
                                    fduf fdufVar3 = dbbpVar2.e;
                                    int i2 = jSONObject.getInt("stateCode");
                                    String strOptString2 = jSONObject.optString("videoId", "");
                                    strOptString2.getClass();
                                    int iOptInt = jSONObject.optInt("currentTime", 0);
                                    fdufVar3.f(i2 != -1 ? i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 5 ? dbbm.a : new dbbi(strOptString2, iOptInt) : new dbbh(strOptString2, iOptInt) : new dbbk(strOptString2, iOptInt) : new dbbl(strOptString2, iOptInt) : new dbbj(strOptString2, iOptInt) : new dbbn(strOptString2, iOptInt));
                                    break;
                                }
                                break;
                        }
                    }
                });
                return fctx.a;
            }
        }));
        loadUrl("https://www.google.com/youtube_player.html");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(JSONObject jSONObject) {
        auvw.k(this.k, null, null, new dbbs(this, jSONObject, null), 3);
    }
}
