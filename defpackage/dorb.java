package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public enum dorb implements evst {
    MEDIA_TYPE_UNKNOWN(0),
    MEDIA_TYPE_VIDEO(1),
    MEDIA_TYPE_IMAGE(2);

    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    dorb(int i) {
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
