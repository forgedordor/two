package defpackage;

import android.accounts.NetworkErrorException;
import android.content.Intent;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdiv implements cdiq {
    private static final cqce b = cqce.g("BugleGaia", "BugleGaiaAuthWrapperImpl");
    public final fcsu a;
    private final fdjx c;
    private final ehtk d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdiv(fdjx fdjxVar, ehtk ehtkVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        ehtkVar.getClass();
        fcsuVar.getClass();
        this.c = fdjxVar;
        this.d = ehtkVar;
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdiq
    public final eiju a(efwo efwoVar) {
        efwoVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new cdir(this, efwoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0021 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v13, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(efwo efwoVar, fcxy fcxyVar) {
        cdis cdisVar;
        if (fcxyVar instanceof cdis) {
            cdisVar = (cdis) fcxyVar;
            int i = cdisVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdisVar.d = i - Integer.MIN_VALUE;
            } else {
                cdisVar = new cdis(this, fcxyVar);
            }
        }
        Object obj = cdisVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cdisVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                ListenableFuture listenableFutureB = this.d.b(efwoVar);
                listenableFutureB.getClass();
                cdisVar.a = efwoVar;
                cdisVar.d = 1;
                efwoVar = efwoVar;
                if (fdxs.c(listenableFutureB, cdisVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = cdisVar.a;
                fctl.b(obj);
                efwoVar = obj2;
            }
            return new cdiz();
        } catch (NetworkErrorException e) {
            cqbd cqbdVarE = b.e();
            cqbdVarE.I("Network error during gaia auth check");
            cqbdVarE.s(e);
            return new cdiy();
        } catch (UserRecoverableAuthException e2) {
            cqce cqceVar = b;
            cqbd cqbdVarE2 = cqceVar.e();
            cqbdVarE2.I("User recoverable error detected for account");
            cqbdVarE2.s(e2);
            Intent intentA = e2.a();
            if (intentA != null) {
                return new cdja(efwoVar, intentA);
            }
            cqbd cqbdVarE3 = cqceVar.e();
            cqbdVarE3.I("User recoverable error has null intent");
            cqbdVarE3.r();
            auvw.k(this.c, null, null, new cdit(this, e2, null), 3);
            return new cdiy();
        } catch (dbmi e3) {
            cqbd cqbdVarE4 = b.e();
            cqbdVarE4.I("Unrecoverable error detected for account");
            cqbdVarE4.s(e3);
            auvw.k(this.c, null, null, new cdiu(this, e3, null), 3);
            return new cdiy();
        }
    }
}
