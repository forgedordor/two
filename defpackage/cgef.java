package defpackage;

import android.app.Notification;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgef implements cgeg {
    final /* synthetic */ cgeg a;
    private Supplier b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgef(cgeg cgegVar) {
        this.a = cgegVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgeg
    public final Notification a(String str) {
        if (this.b == null) {
            this.b = new cgee(this.a.a(str));
        }
        return ((cgee) this.b).a;
    }
}
