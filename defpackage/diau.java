package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class diau {
    public boolean a = false;
    public boolean b = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Context context) {
        if (this.b) {
            dibb.a(context);
            dibb.b();
        } else if (this.a) {
            dibb.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return this.a || this.b;
    }
}
