package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyag {
    public dxxr a;
    private ejwi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyag() {
        this.b = ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dyaf a() {
        dxxr dxxrVar = this.a;
        if (dxxrVar != null) {
            return new dyaf(this.b, dxxrVar);
        }
        throw new IllegalStateException("Missing required properties: accountCapabilitiesRetriever");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(dyak dyakVar) {
        this.b = ejwi.j(dyakVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dyag(dyaf dyafVar) {
        this.b = ejud.a;
        this.b = dyafVar.a;
        this.a = dyafVar.b;
    }
}
