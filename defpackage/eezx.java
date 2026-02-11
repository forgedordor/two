package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eezx implements ServiceConnection {
    final /* synthetic */ eezy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eezx(eezy eezyVar) {
        this.a = eezyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object[] objArr = {componentName};
        eezy eezyVar = this.a;
        eezyVar.b.d("ServiceConnectionImpl.onServiceConnected(%s)", objArr);
        eezyVar.d(new eezv(this, iBinder));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object[] objArr = {componentName};
        eezy eezyVar = this.a;
        eezyVar.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", objArr);
        eezyVar.d(new eezw(this));
    }
}
