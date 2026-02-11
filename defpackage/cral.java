package defpackage;

import android.content.Context;
import android.os.Process;
import android.os.UserManager;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cral implements craj {
    final UserManager a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cral(Context context) {
        ejwl.b(context != null, "Context cannot be null.");
        this.a = (UserManager) context.getSystemService("user");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.craj
    public final boolean a() {
        UserManager userManager = this.a;
        userManager.getClass();
        return userManager.getSerialNumberForUser(Process.myUserHandle()) == 0;
    }
}
