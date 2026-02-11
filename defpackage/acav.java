package defpackage;

import com.google.android.apps.messaging.gaia.expresssignin.BugleExpressSignInActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acav extends abs {
    final /* synthetic */ acax a;
    final /* synthetic */ BugleExpressSignInActivity d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public acav(acax acaxVar, BugleExpressSignInActivity bugleExpressSignInActivity) {
        super(true);
        this.a = acaxVar;
        this.d = bugleExpressSignInActivity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void b() {
        ((AtomicBoolean) this.a.l.b()).set(true);
        this.d.finish();
    }
}
