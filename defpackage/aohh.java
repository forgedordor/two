package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.util.Optional;
import java.util.BitSet;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aohh implements aofd {
    public final SelfIdentityId a;
    public final fcsu b;
    private final Optional c;
    private final Optional d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final evvp i;
    private final ProfilesTable.BindData j;
    private final btzd k;
    private final fcsu l;
    private final cogw m;
    private final fdjx n;
    private final int o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aohh(Optional optional, Optional optional2, boolean z, boolean z2, boolean z3, int i, SelfIdentityId selfIdentityId, boolean z4, evvp evvpVar, ProfilesTable.BindData bindData, fcsu fcsuVar, fcsu fcsuVar2, cogw cogwVar, fdjx fdjxVar) {
        evvpVar.getClass();
        this.c = optional;
        this.d = optional2;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.o = i;
        this.a = selfIdentityId;
        this.h = z4;
        this.i = evvpVar;
        this.j = bindData;
        this.k = null;
        this.l = fcsuVar;
        this.b = fcsuVar2;
        this.m = cogwVar;
        this.n = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final evvp a() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final Optional b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final Optional c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final boolean d() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final boolean e() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aohh)) {
            return false;
        }
        aohh aohhVar = (aohh) obj;
        if (!fdbq.f(this.c, aohhVar.c) || !fdbq.f(this.d, aohhVar.d) || this.e != aohhVar.e || this.f != aohhVar.f || this.g != aohhVar.g || this.o != aohhVar.o || !fdbq.f(this.a, aohhVar.a) || this.h != aohhVar.h || !fdbq.f(this.i, aohhVar.i) || !fdbq.f(this.j, aohhVar.j)) {
            return false;
        }
        btzd btzdVar = aohhVar.k;
        return fdbq.f(null, null) && fdbq.f(this.l, aohhVar.l) && fdbq.f(this.b, aohhVar.b) && fdbq.f(this.m, aohhVar.m) && fdbq.f(this.n, aohhVar.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final boolean f() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofd
    public final boolean g() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        aohf aohfVar;
        ProfilesTable.BindData bindData;
        if (fcxyVar instanceof aohf) {
            aohfVar = (aohf) fcxyVar;
            int i = aohfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aohfVar.c = i - Integer.MIN_VALUE;
            } else {
                aohfVar = new aohf(this, fcxyVar);
            }
        }
        Object objC = aohfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aohfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            bindData = this.j;
            if (bindData == null) {
                aohfVar.c = 1;
                fdjx fdjxVar = this.n;
                fcyi fcyiVar = fcyi.a;
                objC = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new aohd(null, this)).c(aohfVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            Optional optional = this.c;
            bsrs bsrsVarS = bindData.s();
            bsrsVarS.d((String) fdct.b(optional));
            bsrsVarS.l((Uri) fdct.b(this.d));
            bsrsVarS.b(this.f);
            bsrsVarS.f(this.m.d().toMillis());
            bsrsVarS.g(this.h);
            return bsrsVarS.a();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        bindData = (ProfilesTable.BindData) objC;
        Optional optional2 = this.c;
        bsrs bsrsVarS2 = bindData.s();
        bsrsVarS2.d((String) fdct.b(optional2));
        bsrsVarS2.l((Uri) fdct.b(this.d));
        bsrsVarS2.b(this.f);
        bsrsVarS2.f(this.m.d().toMillis());
        bsrsVarS2.g(this.h);
        return bsrsVarS2.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() * 31) + this.d.hashCode();
        SelfIdentityId selfIdentityId = this.a;
        int iA = (((((((((((((iHashCode * 31) + aohb.a(this.e)) * 31) + aohb.a(this.f)) * 31) + aohb.a(this.g)) * 31) + this.o) * 31) + selfIdentityId.hashCode()) * 31) + aohb.a(this.h)) * 31) + this.i.hashCode();
        ProfilesTable.BindData bindData = this.j;
        return (((((((((iA * 31) + (bindData == null ? 0 : bindData.hashCode())) * 961) + this.l.hashCode()) * 31) + this.b.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        aohg aohgVar;
        if (fcxyVar instanceof aohg) {
            aohgVar = (aohg) fcxyVar;
            int i = aohgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aohgVar.c = i - Integer.MIN_VALUE;
            } else {
                aohgVar = new aohg(this, fcxyVar);
            }
        }
        Object objA = aohgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aohgVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            aoho aohoVar = (aoho) this.l.b();
            axcm axcmVarA = this.a.a();
            aohgVar.c = 1;
            objA = aohoVar.a(axcmVarA, aohgVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        btzd btzdVar = (btzd) objA;
        btzg btzgVar = new btzg();
        BitSet bitSet = btzdVar.cL;
        btzgVar.az = bitSet == null ? null : (BitSet) bitSet.clone();
        BitSet bitSet2 = btzgVar.az;
        if (bitSet2 == null || bitSet2.get(0)) {
            btzgVar.a = btzdVar.k();
        }
        BitSet bitSet3 = btzgVar.az;
        if (bitSet3 == null || bitSet3.get(1)) {
            btzgVar.b = btzdVar.o();
        }
        BitSet bitSet4 = btzgVar.az;
        if (bitSet4 == null || bitSet4.get(2)) {
            btzgVar.c = btzdVar.p();
        }
        BitSet bitSet5 = btzgVar.az;
        if (bitSet5 == null || bitSet5.get(3)) {
            btzgVar.d = btzdVar.n();
        }
        BitSet bitSet6 = btzgVar.az;
        if (bitSet6 == null || bitSet6.get(4)) {
            btzgVar.e = btzdVar.r();
        }
        BitSet bitSet7 = btzgVar.az;
        if (bitSet7 == null || bitSet7.get(5)) {
            btzgVar.f = btzdVar.q();
        }
        BitSet bitSet8 = btzgVar.az;
        if (bitSet8 == null || bitSet8.get(6)) {
            btzgVar.g = btzdVar.m();
        }
        btzgVar.d((String) fdct.b(this.c));
        btzgVar.f((Uri) fdct.b(this.d));
        btzgVar.b(this.f);
        btzgVar.c(this.h);
        btzgVar.g(this.m.d().toMillis());
        return btzgVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("SelfPeopleProfileImpl(displayName=");
        sb.append(this.c);
        sb.append(", photo=");
        sb.append(this.d);
        sb.append(", isPhotoAMonogram=");
        sb.append(this.e);
        sb.append(", belongsToSelfGaia=");
        sb.append(this.f);
        sb.append(", hasDiscoverableProfile=");
        sb.append(this.g);
        sb.append(", provenance=");
        sb.append((Object) (this.o != 4 ? "PROFILE_CACHE" : "LOCAL_CACHE"));
        sb.append(", selfIdentityId=");
        sb.append(this.a);
        sb.append(", isProfileShareable=");
        sb.append(this.h);
        sb.append(", lastUpdatedTimestamp=");
        sb.append(this.i);
        sb.append(", profileBindData=");
        sb.append(this.j);
        sb.append(", selfProfileBindData=null, selfProfileRowFactory=");
        sb.append(this.l);
        sb.append(", profileRowFactory=");
        sb.append(this.b);
        sb.append(", clock=");
        sb.append(this.m);
        sb.append(", blockingScope=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
