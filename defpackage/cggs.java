package defpackage;

import android.os.Bundle;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cggs extends cgkd {
    public final cglf a;
    public final Optional b;
    private final Bundle c;
    private final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cggs(cglf cglfVar, Optional optional, Bundle bundle, boolean z) {
        if (cglfVar == null) {
            throw new NullPointerException("Null notificationType");
        }
        this.a = cglfVar;
        this.b = optional;
        if (bundle == null) {
            throw new NullPointerException("Null notificationBundle");
        }
        this.c = bundle;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgkd
    public final Bundle a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgkd
    public final cglf b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgkd
    public final Optional c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgkd
    public final boolean d() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cgkd) {
            cgkd cgkdVar = (cgkd) obj;
            if (this.a.equals(cgkdVar.b()) && this.b.equals(cgkdVar.c()) && this.c.equals(cgkdVar.a()) && this.d == cgkdVar.d()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ (true != this.d ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Bundle bundle = this.c;
        Optional optional = this.b;
        return "NotificationData{notificationType=" + this.a.toString() + ", notificationTag=" + optional.toString() + ", notificationBundle=" + bundle.toString() + ", isSummaryNotification=" + this.d + "}";
    }
}
