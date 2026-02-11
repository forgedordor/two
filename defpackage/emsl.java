package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emsl implements evst {
    UNKNOWN_OPENING_STATE(0),
    LOADED(1),
    FAILED_TO_LOAD(2),
    PREVIOUSLY_LOADED(3),
    INTERRUPTED(4);

    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emsl(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
