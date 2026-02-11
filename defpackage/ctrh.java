package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctrh {
    public final djqn a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctrh() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctrh)) {
            return false;
        }
        ctrh ctrhVar = (ctrh) obj;
        return fdbq.f(this.a, ctrhVar.a) && this.b == ctrhVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FavoriteContactsUiData(rowUiData=" + this.a + ", loaded=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ctrh(djqn djqnVar, boolean z) {
        this.a = djqnVar;
        this.b = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ctrh(byte[] bArr) {
        int i = ekgb.d;
        ekgb ekgbVar = ekoe.a;
        ekgbVar.getClass();
        this(new djqn("", ekgbVar), false);
    }
}
