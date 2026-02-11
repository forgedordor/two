package defpackage;

import org.chromium.net.UrlResponseInfo;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atdg implements atdd {
    private final atdk a;
    private boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atdg(atdk atdkVar) {
        this.a = atdkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atdd
    public final eiju a() {
        if (this.b) {
            throw new atdf();
        }
        this.b = true;
        return eijx.e(new atcq(ekgd.f("User-Agent", this.a.a())));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atdd
    public final boolean b(UrlResponseInfo urlResponseInfo) {
        return false;
    }
}
