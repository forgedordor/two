package defpackage;

import android.os.IBinder;
import android.os.RemoteException;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbwl extends fbwm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbwl(IBinder iBinder) {
        super(iBinder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbwm
    public final void a(int i, fbwq fbwqVar) throws RemoteException {
        if (!c(i, fbwqVar.b())) {
            throw new RemoteException(a.e(i, "BinderProxy#transact(", ", FLAG_ONEWAY) returned false"));
        }
    }
}
