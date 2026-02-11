package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class como extends cona {
    private String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cona
    public final conb a() {
        String str = this.a;
        if (str != null) {
            return new comp(str);
        }
        throw new IllegalStateException("Missing required properties: downloadId");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cona
    public final void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null downloadId");
        }
        this.a = str;
    }
}
