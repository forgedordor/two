package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wau {
    public final yby a;
    public final dpdy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wau(yby ybyVar, dpdy dpdyVar) {
        this.a = ybyVar;
        this.b = dpdyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wau)) {
            return false;
        }
        wau wauVar = (wau) obj;
        return fdbq.f(this.a, wauVar.a) && fdbq.f(this.b, wauVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DirectSendComposeRowHolderUiData(fullScreenComposeRowUiData=" + this.a + ", hugoUiData=" + this.b + ")";
    }
}
