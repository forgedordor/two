package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public enum quu {
    JSON(".json"),
    ZIP(".zip");

    public final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    quu(String str) {
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return this.c;
    }
}
