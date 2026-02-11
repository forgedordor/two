package defpackage;

import com.google.android.apps.messaging.shared.datamodel.database.upgrade.CustomUpgradeSteps;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bblc extends cqdf {
    final /* synthetic */ boolean a;
    final /* synthetic */ CustomUpgradeSteps b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bblc(CustomUpgradeSteps customUpgradeSteps, boolean z) {
        super("Bugle.Async.setThreadArchiveStatusInTelephonyForUpgrade.Duration");
        this.a = z;
        this.b = customUpgradeSteps;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.setThreadArchiveStatusInTelephonySync(this.a);
    }
}
