package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewmm implements evst {
    DNS_QUERY_TYPE_UNKNOWN(0),
    DNS_QUERY_TYPE_NAPTR(1),
    DNS_QUERY_TYPE_SRV(2),
    DNS_QUERY_TYPE_A(3),
    DNS_QUERY_TYPE_AAAA(4);

    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewmm(int i) {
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
