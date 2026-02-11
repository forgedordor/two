package defpackage;

import android.util.LruCache;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecox implements ecpl {
    public final ecpl a;
    private final LruCache b = new ecow(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecox(ecpl ecplVar) {
        this.a = ecplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecpl
    public final long a(Set set) {
        Long l = (Long) this.b.get(set);
        l.getClass();
        return l.longValue();
    }
}
