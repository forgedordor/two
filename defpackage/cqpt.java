package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class cqpt {
    public abstract Integer a();

    public abstract String b();

    public abstract String c();

    public abstract List d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Integer e() {
        List listD = d();
        if (listD != null) {
            return (Integer) listD.get(1);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Integer f() {
        List listD = d();
        if (listD != null) {
            return (Integer) listD.get(0);
        }
        return null;
    }
}
