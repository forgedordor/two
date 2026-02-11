package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cggo extends cgjh {
    private final Optional a;
    private final Optional b;
    private final Optional c;
    private final cgkt d;
    private final cgkm e;
    private final Optional f;
    private final Optional g;
    private final boolean h;
    private final boolean i;
    private final Optional j;
    private final Optional k;
    private final boolean l;
    private final Optional m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cggo(Optional optional, Optional optional2, Optional optional3, cgkt cgktVar, cgkm cgkmVar, Optional optional4, Optional optional5, boolean z, boolean z2, Optional optional6, Optional optional7, boolean z3, Optional optional8) {
        this.a = optional;
        this.b = optional2;
        this.c = optional3;
        this.d = cgktVar;
        this.e = cgkmVar;
        this.f = optional4;
        this.g = optional5;
        this.h = z;
        this.i = z2;
        this.j = optional6;
        this.k = optional7;
        this.l = z3;
        this.m = optional8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final cgkm a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final cgkt b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional d() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional e() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cgjh) {
            cgjh cgjhVar = (cgjh) obj;
            if (this.a.equals(cgjhVar.g()) && this.b.equals(cgjhVar.f()) && this.c.equals(cgjhVar.c()) && this.d.equals(cgjhVar.b()) && this.e.equals(cgjhVar.a()) && this.f.equals(cgjhVar.i()) && this.g.equals(cgjhVar.h()) && this.h == cgjhVar.m() && this.i == cgjhVar.k() && this.j.equals(cgjhVar.e()) && this.k.equals(cgjhVar.j()) && this.l == cgjhVar.l() && this.m.equals(cgjhVar.d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional f() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional g() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional h() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ (true != this.h ? 1237 : 1231)) * 1000003) ^ (true != this.i ? 1237 : 1231)) * 1000003) ^ this.j.hashCode()) * 1000003) ^ this.k.hashCode()) * 1000003) ^ (true == this.l ? 1231 : 1237)) * 1000003) ^ this.m.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional i() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final Optional j() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final boolean k() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final boolean l() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgjh
    public final boolean m() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.m;
        Optional optional2 = this.k;
        Optional optional3 = this.j;
        Optional optional4 = this.g;
        Optional optional5 = this.f;
        cgkm cgkmVar = this.e;
        cgkt cgktVar = this.d;
        Optional optional6 = this.c;
        Optional optional7 = this.b;
        return "NotificationBuilderInfo{notificationTag=" + String.valueOf(this.a) + ", notificationExtras=" + String.valueOf(optional7) + ", conversationSpecificInfo=" + String.valueOf(optional6) + ", notificationStyleInfo=" + cgktVar.toString() + ", clickInteractionInfo=" + cgkmVar.toString() + ", swipeInteractionInfo=" + String.valueOf(optional5) + ", numberPerNotification=" + String.valueOf(optional4) + ", shouldBridgeNotificationToOtherDevices=" + this.h + ", allowSystemGeneratedActions=" + this.i + ", notificationActions=" + String.valueOf(optional3) + ", wearableSpecificNotificationInfo=" + String.valueOf(optional2) + ", shouldAlert=" + this.l + ", eventTime=" + String.valueOf(optional) + "}";
    }
}
