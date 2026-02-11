package defpackage;

import android.telephony.TelephonyManager;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhkb extends dhkt {
    public final TelephonyManager.BootstrapAuthenticationCallback a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhkb(TelephonyManager.BootstrapAuthenticationCallback bootstrapAuthenticationCallback) {
        this.a = bootstrapAuthenticationCallback;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhkt
    public final TelephonyManager.BootstrapAuthenticationCallback a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dhkt) {
            return this.a.equals(((dhkt) obj).a());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BootstrapAuthenticationCallbackWrapper{callback=" + this.a.toString() + "}";
    }
}
