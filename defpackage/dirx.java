package defpackage;

import com.android.vcard.VCardConstants;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dirx {
    public final List a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dirx(List list, int i) {
        this.a = list;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dirx)) {
            return false;
        }
        dirx dirxVar = (dirx) obj;
        return fdbq.f(this.a, dirxVar.a) && this.b == dirxVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeRowUiData(groups=");
        sb.append(this.a);
        sb.append(", badgePadding=");
        int i = this.b;
        sb.append((Object) (i != 1 ? i != 2 ? "START" : VCardConstants.PROPERTY_END : "NONE"));
        sb.append(")");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dirx() {
        this(fcvo.a, 1);
    }
}
