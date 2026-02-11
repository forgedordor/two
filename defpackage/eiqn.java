package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiqn {
    public final eiyh a;
    private eiyi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiqn(eiyh eiyhVar) {
        this.a = eiyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof eiqn) {
            eiqn eiqnVar = (eiqn) obj;
            eiyi eiyiVar = eiqnVar.b;
            if (Objects.equals(null, null) && Objects.equals(this.a, eiqnVar.a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(null, this.a);
    }
}
