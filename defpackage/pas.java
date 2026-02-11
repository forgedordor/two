package defpackage;

import androidx.profileinstaller.ProfileInstallReceiver;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pas implements pax {
    final /* synthetic */ ProfileInstallReceiver a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pas(ProfileInstallReceiver profileInstallReceiver) {
        this.a = profileInstallReceiver;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pax
    public final void a(int i, Object obj) {
        pay.b.a(i, obj);
        this.a.setResultCode(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pax
    public final void b() {
        pay.b.b();
    }
}
