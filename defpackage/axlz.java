package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axlz extends aydg {
    private final Optional a;
    private final String b = "";
    private final String c = "";
    private final String d = "";
    private final String e = "";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axlz(Optional optional) {
        this.a = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aydg
    public final Optional a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aydg
    public final String b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aydg
    public final String c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aydg
    public final String d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aydg
    public final String e() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aydg) {
            aydg aydgVar = (aydg) obj;
            aydgVar.i();
            if (this.a.equals(aydgVar.a()) && this.b.equals(aydgVar.e())) {
                aydgVar.f();
                aydgVar.g();
                if (this.c.equals(aydgVar.b()) && this.d.equals(aydgVar.c())) {
                    aydgVar.h();
                    if (this.e.equals(aydgVar.d())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((~((~((((this.a.hashCode() ^ 385623362) * 1000003) ^ this.b.hashCode()) * 1000003)) * 1000003)) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ ((int) (-4294967296L))) * 1000003) ^ this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VerifiedSmsEligibilityResult{eligible=false, senderMessagingIdentity=" + this.a.toString() + ", messageBody=" + this.b + ", mcc=-1, mnc=-1, existingBrandId=" + this.c + ", existingBrandVersionToken=" + this.d + ", startTimeMs=-1, imsi=" + this.e + "}";
    }

    @Override // defpackage.aydg
    public final void f() {
    }

    @Override // defpackage.aydg
    public final void g() {
    }

    @Override // defpackage.aydg
    public final void h() {
    }

    @Override // defpackage.aydg
    public final void i() {
    }
}
