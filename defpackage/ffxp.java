package defpackage;

import org.chromium.base.ApplicationStatus;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffxp implements Runnable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        if (ApplicationStatus.b != null) {
            return;
        }
        ApplicationStatus.b = new ffxo();
        ApplicationStatus.a(ApplicationStatus.b);
    }
}
