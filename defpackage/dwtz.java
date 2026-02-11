package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwtz extends dwua {
    private final dwwm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwtz(dwwm dwwmVar) {
        this.a = dwwmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwh
    public final dwwe a() {
        return dwwe.UI_ELEMENT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwua, defpackage.dwwh
    public final dwwm c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dwwh) {
            dwwh dwwhVar = (dwwh) obj;
            if (dwwe.UI_ELEMENT == dwwhVar.a() && this.a.equals(dwwhVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "UiComponent{uiElement=" + this.a.toString() + "}";
    }
}
