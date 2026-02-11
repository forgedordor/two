package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.usagereporting.UsageReportingOptInOptions;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dejz implements dcfx {
    public final UsageReportingOptInOptions a;
    private final Status b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dejz(Status status, UsageReportingOptInOptions usageReportingOptInOptions) {
        this.b = status;
        this.a = usageReportingOptInOptions;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfx
    public final Status a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        UsageReportingOptInOptions usageReportingOptInOptions = this.a;
        dclh.m(usageReportingOptInOptions);
        return String.format("OptInOptionsResultImpl[%s]", Boolean.valueOf(usageReportingOptInOptions.a == 1));
    }
}
