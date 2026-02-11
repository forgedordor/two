package defpackage;

import android.content.SharedPreferences;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecju {
    private final SharedPreferences a;
    private final Set b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecju(SharedPreferences sharedPreferences, Set set) {
        this.a = sharedPreferences;
        this.b = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(String str) {
        Set set = this.b;
        if (set != null) {
            ejwl.f(set.contains(str), "Can't access key outside migration: %s", str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(String str, long j) {
        d(str);
        return this.a.getLong(str, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgp b() {
        ejwl.b(this.b == null, "SharedPreferencesView#getAll() not available on key migration");
        return ekgp.j(this.a.getAll());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(String str, boolean z) {
        d(str);
        return this.a.getBoolean(str, z);
    }
}
