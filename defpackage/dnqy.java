package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.SparseIntArray;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnqy extends dnqr {
    public static final /* synthetic */ fdeh[] n;
    public final Activity o;
    public final SparseIntArray p;
    public int q;
    public final fdcz r;
    private final fdjx s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dnqy.class, "recentItems", "getRecentItems()Ljava/util/List;", 0);
        int i = fdcj.a;
        n = new fdeh[]{fdbvVar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnqy(Activity activity, fdjx fdjxVar, dnky dnkyVar, dngc dngcVar, fdjx fdjxVar2, dnth dnthVar) {
        super(dnkyVar, dngcVar, fdjxVar2, dnthVar);
        activity.getClass();
        fdjxVar.getClass();
        dnkyVar.getClass();
        dngcVar.getClass();
        fdjxVar2.getClass();
        dnthVar.getClass();
        this.o = activity;
        this.s = fdjxVar;
        this.p = new SparseIntArray();
        this.r = new dnqx(fcvo.a, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean S(int i) {
        return i < P();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnqr
    public final dnqu I(int i) {
        return S(i) ? (dnqu) R().get(i) : super.I(i - P());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnqr
    public final void M(Context context, int i) throws Resources.NotFoundException {
        super.M(context, i);
        int i2 = this.h;
        this.q = i2 + i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int O(int i) {
        if (i == 0) {
            return 0;
        }
        return this.p.get(i) + P();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int P() {
        return fddu.g(R().size(), this.q);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Q(List list, fcxy fcxyVar) throws Throwable {
        dnqv dnqvVar;
        dnqy dnqyVar;
        if (fcxyVar instanceof dnqv) {
            dnqvVar = (dnqv) fcxyVar;
            int i = dnqvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnqvVar.c = i - Integer.MIN_VALUE;
            } else {
                dnqvVar = new dnqv(this, fcxyVar);
            }
        }
        Object objA = dnqvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnqvVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarHE = this.s.hE();
            dnqw dnqwVar = new dnqw(this, list, null);
            dnqvVar.d = this;
            dnqvVar.c = 1;
            objA = fdin.a(fcyhVarHE, dnqwVar, dnqvVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            dnqyVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dnqyVar = dnqvVar.d;
            fctl.b(objA);
        }
        dnqyVar.L((List) objA);
        p();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List R() {
        return (List) this.r.c(n[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnqr, defpackage.vo
    public final int a() {
        return P() + super.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnqr
    public final dnno l(int i) {
        return S(i) ? dnnm.a : dnnk.a;
    }
}
