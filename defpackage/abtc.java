package defpackage;

import android.webkit.WebResourceError;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abtc extends RuntimeException {
    public final WebResourceError a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abtc(WebResourceError webResourceError) {
        super((String) webResourceError.getDescription());
        this.a = webResourceError;
    }
}
