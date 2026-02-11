package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlei implements dlen {
    private final int a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlei() {
        this(false, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlen
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlen
    public final boolean b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dlei(boolean z, int i) {
        this.a = 1 != (i & 1) ? 0 : 20;
        this.b = z & ((i & 2) == 0);
    }
}
