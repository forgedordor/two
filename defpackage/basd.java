package defpackage;

import android.os.BaseBundle;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class basd extends basf {
    public static final basd a = new basd(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private basd(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static basd a(String str) {
        return str == null ? a : new basd(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static basd b(BaseBundle baseBundle, String str) {
        return baseBundle == null ? a : a(baseBundle.getString(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RcsMessageIdType:".concat(String.valueOf(this.b));
    }
}
