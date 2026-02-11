package defpackage;

import android.webkit.WebView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abiw extends abjy {
    private final WebView a;
    private final abto b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abiw(WebView webView, abto abtoVar) {
        this.a = webView;
        if (abtoVar == null) {
            throw new NullPointerException("Null weakWrappedDittoWebView");
        }
        this.b = abtoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abjy
    public final WebView a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abjy
    public final abto b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof abjy) {
            abjy abjyVar = (abjy) obj;
            if (this.a.equals(abjyVar.a()) && this.b.equals(abjyVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        abto abtoVar = this.b;
        return "FullWrappedDittoWebView{webView=" + this.a.toString() + ", weakWrappedDittoWebView=" + abtoVar.toString() + "}";
    }
}
