package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecsx {
    public final String a;
    public final boolean[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecsx(String str, boolean[] zArr) {
        this.a = str;
        this.b = zArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        for (boolean z : this.b) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
