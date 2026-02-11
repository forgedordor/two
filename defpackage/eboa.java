package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eboa extends ebnk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new eboa();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eboa() {
        super("From");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str) {
        super.k("tag", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebnk, defpackage.ebog, defpackage.ebob
    public final boolean equals(Object obj) {
        if (obj == null || this.a == null) {
            return false;
        }
        if (obj.getClass().equals(getClass())) {
            return super.equals(obj);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebnk, defpackage.ebog, defpackage.ebob
    public final int hashCode() {
        return 5678;
    }
}
