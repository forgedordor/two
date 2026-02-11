package defpackage;

import android.net.ConnectivityManager;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rsl {
    boolean a;
    final rrm b;
    public final rvc c;
    public final ConnectivityManager.NetworkCallback d = new rsk(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rsl(rvc rvcVar, rrm rrmVar) {
        this.c = rvcVar;
        this.b = rrmVar;
    }
}
