package defpackage;

import android.content.SharedPreferences;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajnl implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final cqtq a;
    private final ekhx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajnl(ekhx ekhxVar, cqtq cqtqVar) {
        this.b = ekhxVar;
        this.a = cqtqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a() {
        this.a.c(new Supplier() { // from class: ajnk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return null;
            }
        }, "Notify configuration callbacks");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (this.b.contains(str)) {
            a();
        }
    }
}
