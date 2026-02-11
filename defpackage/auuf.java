package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessDownloadedMmsAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auuf extends auum {
    public aypy a;
    public eigp b;
    public axut c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        return this.b.c("CloudSyncInternalReceiver Receive broadcast", "com/google/android/apps/messaging/shared/cloudsync/CloudSyncInternalReceiver", "beginRootTrace", 41);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    @Override // defpackage.cldb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c(Context context, Intent intent) {
        boolean z;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -883916357) {
                z = (iHashCode == -525415832 && action.equals("com.google.android.apps.messaging.cloudsync.internal.action.SEND_MESSAGE_RESULT")) ? false : -1;
                if (z) {
                    this.a.a(bary.b(intent.getStringExtra("com.google.android.apps.messaging.cloudsync.internal.extra.REQUEST_ID")), intent.getStringExtra("com.google.android.apps.messaging.cloudsync.extra.ID"), intent.getIntExtra("com.google.android.apps.messaging.cloudsync.internal.extra.SUB_ID", -1), getResultCode()).q(this);
                } else if (z) {
                    axut axutVar = this.c;
                    int i = getResultCode() != -1 ? 2 : 0;
                    String stringExtra = intent.getStringExtra("com.google.android.apps.messaging.cloudsync.extra.ID");
                    String[] stringArrayExtra = intent.getStringArrayExtra("com.google.android.apps.messaging.cloudsync.extra.ATTACHMENTS_TYPES");
                    String[] stringArrayExtra2 = intent.getStringArrayExtra("com.google.android.apps.messaging.cloudsync.extra.ATTACHMENTS_VALUES");
                    Bundle extras = intent.getExtras();
                    stringArrayExtra.getClass();
                    stringArrayExtra2.getClass();
                    extras.getClass();
                    new ProcessDownloadedMmsAction(axutVar.c, axutVar.b, i, stringExtra, stringArrayExtra, stringArrayExtra2, extras).z();
                }
            } else {
                if (action.equals("com.google.android.apps.messaging.cloudsync.internal.action.ACTION_ATTACHMENTS_DOWNLOADED")) {
                    z = true;
                }
                if (z) {
                }
            }
        }
        return eijx.e(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return "Bugle.Broadcast.CloudSync.Latency";
    }
}
