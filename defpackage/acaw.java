package defpackage;

import com.google.android.apps.messaging.gaia.expresssignin.BugleExpressSignInActivity;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acaw extends abs {
    final /* synthetic */ BugleExpressSignInActivity a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public acaw(BugleExpressSignInActivity bugleExpressSignInActivity) {
        super(true);
        this.a = bugleExpressSignInActivity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void b() {
        this.a.moveTaskToBack(true);
    }
}
