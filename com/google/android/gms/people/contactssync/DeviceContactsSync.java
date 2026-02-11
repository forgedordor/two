package com.google.android.gms.people.contactssync;

import android.app.Activity;
import android.content.Context;
import defpackage.ddvt;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class DeviceContactsSync {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private DeviceContactsSync() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static DeviceContactsSyncClient getClient(Activity activity) {
        return new ddvt(activity);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static DeviceContactsSyncClient getClient(Context context) {
        return new ddvt(context);
    }
}
