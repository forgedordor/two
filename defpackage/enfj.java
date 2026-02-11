package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum enfj implements evst {
    COMPOSE_TYPE_UNSPECIFIED(0),
    TEXT(1),
    AUDIO(2),
    VIDEO(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    enfj(int i) {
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
