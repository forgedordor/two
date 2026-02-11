package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dssj extends dssk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsss
    public final int b() {
        return 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dsss)) {
            return false;
        }
        dsss dsssVar = (dsss) obj;
        if (dsssVar.b() != 3) {
            return false;
        }
        dsssVar.c();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AppStateValue{invalid=-1}";
    }

    @Override // defpackage.dssk, defpackage.dsss
    public final void c() {
    }
}
