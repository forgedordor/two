package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwlx extends dwlz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrv
    public final dwrx b() {
        return dwrx.UNDERLINE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dwrv)) {
            return false;
        }
        dwrv dwrvVar = (dwrv) obj;
        if (dwrx.UNDERLINE != dwrvVar.b()) {
            return false;
        }
        dwrvVar.m();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 1231;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TextStyle{underline=true}";
    }

    @Override // defpackage.dwlz, defpackage.dwrv
    public final void m() {
    }
}
