package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vbw {
    private final String a;
    private final hox b;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vbw() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbw)) {
            return false;
        }
        vbw vbwVar = (vbw) obj;
        String str = vbwVar.a;
        if (!fdbq.f(null, null) || !fdbq.f(this.b, vbwVar.b)) {
            return false;
        }
        String str2 = vbwVar.c;
        return fdbq.f(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode() * 31;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MagicRewriteUiState(savedUserDraft=null, savedSelectedRewriteSuggestion=" + this.b + ", savedRewrittenDraft=null)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ vbw(byte[] bArr) {
        hpl hplVar = new hpl(null, hsi.a);
        this.a = null;
        this.b = hplVar;
        this.c = null;
    }
}
