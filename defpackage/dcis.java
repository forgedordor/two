package defpackage;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.SignInCoordinator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcis implements Runnable {
    final /* synthetic */ SignInCoordinator a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcis(SignInCoordinator signInCoordinator) {
        this.a = signInCoordinator;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.h.b(new ConnectionResult(4));
    }
}
