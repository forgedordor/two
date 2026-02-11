package defpackage;

import android.telephony.SmsMessage;
import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aokb implements aokl {
    private final eygg a;
    private final eygg b;
    private final ajlj c;
    private final boolean d;
    private final boolean e;
    private final aokm f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aokb(eygg eyggVar, eygg eyggVar2, ajlj ajljVar, boolean z, aokm aokmVar) {
        this.a = eyggVar;
        this.b = eyggVar2;
        this.c = ajljVar;
        this.d = z;
        this.e = ajljVar == ajlj.GROUP ? aokmVar.h() : aokmVar.i();
        this.f = aokmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final aokk e(String str, aojz aojzVar) {
        ecem.b();
        boolean zC = ((cmtv) this.a.b()).c(str);
        aojzVar.h(aokj.SMS);
        boolean z = false;
        aojzVar.e(false);
        int[] iArrCalculateLength = {0, 0, 0, 0};
        try {
            iArrCalculateLength = SmsMessage.calculateLength(str, this.f.j() && zC);
        } catch (ArrayIndexOutOfBoundsException | NullPointerException unused) {
        }
        int i = iArrCalculateLength[0];
        int i2 = iArrCalculateLength[1];
        int i3 = iArrCalculateLength[2];
        aojzVar.d(i);
        aojzVar.c(i2);
        aojzVar.b(i3);
        aokm aokmVar = this.f;
        boolean z2 = this.d;
        int iE = aokmVar.e();
        int iF = aokmVar.f();
        if (!z2 ? i > iE : !(!f(i) && i <= iE)) {
            z = true;
        }
        aojzVar.f(iE);
        if (iF > 0) {
            if (i3 + i2 < 140) {
                iF >>= 1;
            }
            if (i2 > iF) {
            }
        } else if (z) {
            aojzVar.e(true);
            aojzVar.h(aokj.MMS);
        }
        return aojzVar.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean f(int i) {
        ejwl.l(this.d);
        aokm aokmVar = this.f;
        if (TextUtils.isEmpty(aokmVar.g())) {
            return true;
        }
        int iA = aokmVar.a();
        return iA >= 0 && i > iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aokl
    public final aokk a(String str) {
        aokm aokmVar = this.f;
        aojz aojzVarD = d(str);
        aojzVarD.g(aokmVar.c());
        aojzVarD.j(aokj.SMS);
        return aojzVarD.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aokl
    public final aokk b(amwf amwfVar, boolean z) {
        boolean z2 = (amwfVar instanceof amwi) || (this.c != ajlj.GROUP ? z && this.e : this.e);
        aojx aojxVar = new aojx();
        aokj aokjVar = aokj.SMS;
        aojxVar.h(aokjVar);
        aojxVar.j(aokjVar);
        aojxVar.g(this.f.c());
        if (this.e) {
            aojxVar.j(aokj.MMS);
        }
        if (!z2) {
            return e(amwfVar == null ? "" : amwfVar.c(), aojxVar);
        }
        aojxVar.d(0);
        aojxVar.c(0);
        aojxVar.b(0);
        aojxVar.f(0);
        aojxVar.e(true);
        aojxVar.h(aokj.MMS);
        return aojxVar.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aokl
    public final aokm c() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final aojz d(String str) {
        ecem.b();
        boolean zC = ((cmtv) this.a.b()).c(str);
        int[] iArrCalculateLength = {0, 0, 0, 0};
        try {
            iArrCalculateLength = SmsMessage.calculateLength(str, this.f.j() && zC);
        } catch (ArrayIndexOutOfBoundsException | NullPointerException unused) {
        }
        aojx aojxVar = new aojx();
        aojxVar.h(aokj.SMS);
        int i = iArrCalculateLength[0];
        int i2 = iArrCalculateLength[1];
        int i3 = iArrCalculateLength[2];
        aojxVar.d(i);
        aojxVar.c(i2);
        aojxVar.b(i3);
        aokm aokmVar = this.f;
        boolean z = this.d;
        int iE = aokmVar.e();
        int iF = aokmVar.f();
        if (z) {
            aojxVar.e(f(i) || i > iE);
        } else {
            aojxVar.e(i > iE);
        }
        aojxVar.f(iE);
        if (iF > 0) {
            if (i3 + i2 < 140) {
                iF >>= 1;
            }
            if (i2 > iF) {
                aojxVar.e(true);
            }
        }
        return aojxVar;
    }
}
