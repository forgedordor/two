package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class dcff extends Exception {

    @Deprecated
    public final Status a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public dcff(Status status) {
        int i = status.g;
        String str = status.h;
        super(i + ": " + (str == null ? "" : str));
        this.a = status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.a.g;
    }
}
