package defpackage;

import android.net.Uri;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efva {
    public static final Uri a;
    public static final Uri b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Uri uri = Uri.parse("content://com.google.android.setupwizard.deviceorigin");
        a = uri;
        uri.buildUpon().appendPath("list").build();
        b = uri.buildUpon().appendPath(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE).build();
    }
}
