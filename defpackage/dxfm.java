package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxfm {
    public Long a;
    private long b;
    private byte c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dxfy a() {
        if (this.c == 1) {
            return new dxfn(this.a, this.b);
        }
        throw new IllegalStateException("Missing required properties: startTime");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(long j) {
        this.b = j;
        this.c = (byte) 1;
    }
}
