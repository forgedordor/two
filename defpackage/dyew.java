package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyew extends dygq {
    public ejwi a;
    public ejwi b;
    private boolean c;
    private byte d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyew() {
        ejud ejudVar = ejud.a;
        this.a = ejudVar;
        this.b = ejudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dygq
    public final dygr a() {
        if (this.d == 1) {
            return new dyex(this.a, this.b, this.c);
        }
        throw new IllegalStateException("Missing required properties: hasCaptionStyle");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dygq
    public final void b(boolean z) {
        this.c = z;
        this.d = (byte) 1;
    }
}
