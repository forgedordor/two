package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewmf implements evst {
    DNS_CLIENT_EXCEPTION_TYPE_UNKNOWN(0),
    DNS_CLIENT_EXCEPTION_TYPE_CLASS_CAST(1),
    DNS_CLIENT_EXCEPTION_TYPE_TEXT_PARSE(2),
    DNS_CLIENT_EXCEPTION_TYPE_EXCEPTION_IN_INITIALIZATION_ERROR(3),
    DNS_CLIENT_EXCEPTION_TYPE_NO_CLASS_DEF_FOUND_ERROR(4),
    DNS_CLIENT_EXCEPTION_TYPE_RUNTIME(5);

    public final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewmf(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.g);
    }
}
