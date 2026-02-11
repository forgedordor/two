package defpackage;

import android.content.IntentFilter;
import android.content.pm.PackageManager;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jv extends ju {
    public final kn a;
    final /* synthetic */ jz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv(jz jzVar, kn knVar) {
        super(jzVar);
        this.b = jzVar;
        this.a = knVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ju
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        return intentFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ju
    public final void b() throws PackageManager.NameNotFoundException {
        this.b.p();
    }
}
