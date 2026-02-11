package defpackage;

import android.app.Application;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kup implements Runnable {
    final /* synthetic */ Application a;
    final /* synthetic */ kur b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kup(Application application, kur kurVar) {
        this.a = application;
        this.b = kurVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.unregisterActivityLifecycleCallbacks(this.b);
    }
}
