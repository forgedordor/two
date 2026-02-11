package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.telephony.SmsManager;
import android.text.TextUtils;
import j$.util.Optional;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class croq implements crof {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/util/phone/SubscriptionUtilsImpl");
    public final int a;
    public final crnf b;
    private final crny d;
    private final alfq e;
    private final crmu f;
    private final crou g;
    private final crnt h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public croq(crny crnyVar, alfq alfqVar, crnf crnfVar, crnt crntVar, crmu crmuVar, crou crouVar, int i) {
        this.a = i;
        this.d = crnyVar;
        this.e = alfqVar;
        this.b = crnfVar;
        this.f = crmuVar;
        this.g = crouVar;
        this.h = crntVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final boolean A() {
        return this.g.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final boolean B() {
        return this.g.x();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final boolean C() {
        return this.g.y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int[] D() {
        return this.g.z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int[] E() {
        return this.g.A();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int b() {
        return this.g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int c() {
        return this.g.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int d() {
        return this.g.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final int e() {
        return this.g.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final Bitmap f(Context context) {
        return this.g.e(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final SmsManager g() {
        return this.g.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final alqm h(String str) {
        ejxr ejxrVar = new ejxr() { // from class: croo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                croq croqVar = this.a;
                return croqVar.b.a(croqVar.a);
            }
        };
        alfq alfqVar = this.e;
        return alfqVar.j(alfqVar.c(str, ejxrVar), this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final Optional i(boolean z) {
        Optional optionalK = k(z);
        if (optionalK.isEmpty()) {
            return Optional.empty();
        }
        String strS = s();
        String strV = this.d.g().v(ejwk.b(((alqm) optionalK.get()).j()), strS);
        ekrw ekrwVarH = c.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.w, Integer.valueOf(this.a));
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/phone/SubscriptionUtilsImpl", "getCanonicalForSelf", 273, "SubscriptionUtilsImpl.java")).D("SubscriptionUtils.getCanonicalForSelf: self=%s, country=%s", cqcv.b(strV), strS);
        return Optional.of(this.e.h((alqm) optionalK.get(), strV));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final Optional j() {
        return this.g.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final Optional k(boolean z) {
        if (z) {
            String strC = this.f.c(this.a);
            if (!TextUtils.isEmpty(strC)) {
                return Optional.of(this.e.c(strC, new ejxr() { // from class: crop
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return Optional.of(this.a.s());
                    }
                }));
            }
        }
        if (this.f.d()) {
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.w, Integer.valueOf(this.a));
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/phone/SubscriptionUtilsImpl", "getMessagingIdentity", 182, "SubscriptionUtilsImpl.java")).q("getMessagingIdentity: Emulating unknown SIM number");
            return Optional.empty();
        }
        Optional optionalH = this.g.h();
        if (!optionalH.isEmpty()) {
            return Optional.ofNullable(this.h.a((String) optionalH.get(), this.a));
        }
        ekrw ekrwVarE = c.e();
        ekrwVarE.X(eksq.a, "Bugle");
        ekrd ekrdVar2 = (ekrd) ekrwVarE;
        ekrdVar2.X(cqnc.w, Integer.valueOf(this.a));
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/phone/SubscriptionUtilsImpl", "getMessagingIdentity", 190, "SubscriptionUtilsImpl.java")).q("String phone number for self is empty!");
        return Optional.empty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final CharSequence l() {
        return this.g.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final CharSequence m() {
        return this.g.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String n() {
        return this.g.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String o() {
        return this.g.l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String p() {
        return this.g.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String q() {
        return this.g.n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String r() {
        return this.g.o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String s() {
        String strP = this.g.p();
        return TextUtils.isEmpty(strP) ? "" : strP.toUpperCase(Locale.US);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String t(Locale locale) {
        return s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return m().toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String u() {
        return this.g.q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String v() {
        return this.g.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String w() {
        return this.g.s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String x() {
        return this.g.t();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final String y(Context context) {
        return this.g.u(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crof
    public final boolean z() {
        return this.g.v();
    }
}
