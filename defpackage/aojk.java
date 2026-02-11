package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aojk implements aoer {
    public final fcsu a;
    public final amnc b;
    public final ammy c;
    private final fdjx d;
    private final cpbn e;
    private final alrj f;
    private final SelfIdentityId g;
    private final String h = "Satellite";
    private final String i = "Satellite";
    private final String j = "Satellite";
    private final String k = "Satellite";
    private final Uri l = Uri.EMPTY;
    private final anpj m = new aoji();
    private final anpj n = new aojg();
    private final aoip o;
    private final eiju p;
    private final aoft q;
    private final anpk r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aojk(fdjx fdjxVar, cpbn cpbnVar, alrj alrjVar, fcsu fcsuVar, ammy ammyVar, amnc amncVar, SelfIdentityId selfIdentityId) {
        this.d = fdjxVar;
        this.e = cpbnVar;
        this.f = alrjVar;
        this.a = fcsuVar;
        this.c = ammyVar;
        this.b = amncVar;
        this.g = selfIdentityId;
        aojj aojjVar = new aojj();
        this.o = aojjVar;
        eiju eijuVarE = eijx.e(aojjVar);
        eijuVarE.getClass();
        this.p = eijuVarE;
        this.q = new aoje();
        this.r = new anpk(aoff.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final eiju A(int i, Optional optional) {
        if (i == 0) {
            throw null;
        }
        optional.getClass();
        eiju eijuVarE = eijx.e(Optional.empty());
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final int a() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final int b() {
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final Uri c() {
        Uri uriE = this.e.e(null, this.i, this.f.f(), null);
        uriE.getClass();
        return uriE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final Uri d() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final /* synthetic */ anpj e() {
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aojk) {
            return fdbq.f(this.g, ((aojk) obj).g);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final anpj f() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final anpj g() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final SelfIdentityId h() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.g.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final aoft i() {
        return this.q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final aoip j() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final /* bridge */ /* synthetic */ awxn k() {
        throw new UnsupportedOperationException("SatelliteSelfIdentity does not support MyIdentity.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final eiju l() {
        return this.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final eiju m(boolean z, boolean z2) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new aojf(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final eiju n(ajna ajnaVar) {
        ajnaVar.getClass();
        if (ajnaVar == ajna.SATELLITE) {
            return auvw.c(this.d, fcyi.a, fdjz.a, new aojh(this, null));
        }
        eiju eijuVarE = eijx.e(false);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final Optional o() {
        return Optional.of(this.f.f());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final String p() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final String q() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final String r() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final String s() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final /* bridge */ /* synthetic */ String t() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final boolean u() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final boolean v() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final boolean w() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final boolean x() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final boolean y() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoer
    public final boolean z(aoer aoerVar) {
        return fdbq.f(((SelfIdentityIdImpl) this.g).a, aoerVar.h().b());
    }
}
