package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emsr implements evst {
    UNKNOWN_COMPOSE_SCREEN_MODE(0),
    COLLAPSED(1),
    EXPANDED(2),
    FULL_SCREEN(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emsr(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
