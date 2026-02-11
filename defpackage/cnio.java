package defpackage;

import android.accounts.Account;
import android.content.Context;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnio implements cnik {
    private static final cczi a = cdag.g(cdag.b, "penpal_oauth2_transport_scope", "https://www.googleapis.com/auth/tachyon");
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/tachygram/chat/penpal/PenpalGaiaOauth2TokenProviderImpl");
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final ains f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnio(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, ains ainsVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        ainsVar.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Exception e(cnis cnisVar) {
        return f(cnisVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Exception f(cnis cnisVar, boolean z) {
        return new eqcx(cnisVar.a, new eqcs(eqcp.r, z ? eqcr.b : eqcr.a), cnisVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnik
    public final Object a(fcxy fcxyVar) {
        return c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(efwo efwoVar, fcxy fcxyVar) throws Exception {
        cnil cnilVar;
        if (fcxyVar instanceof cnil) {
            cnilVar = (cnil) fcxyVar;
            int i = cnilVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnilVar.c = i - Integer.MIN_VALUE;
            } else {
                cnilVar = new cnil(this, fcxyVar);
            }
        }
        Object objC = cnilVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnilVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = ((egej) this.d.b()).a(efwoVar);
            cnilVar.c = 1;
            objC = fdxs.c(listenableFutureA, cnilVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Account account = (Account) objC;
        if (account != null) {
            return account;
        }
        this.f.c("Bugle.Penpal.Transport.OAuth2.Failure.AccountIdNotFound");
        throw e(new cnis("Penpal failed to retrieve Android Account for AccountId"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (r9 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Exception {
        cnim cnimVar;
        String strD;
        if (fcxyVar instanceof cnim) {
            cnimVar = (cnim) fcxyVar;
            int i = cnimVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnimVar.c = i - Integer.MIN_VALUE;
            } else {
                cnimVar = new cnim(this, fcxyVar);
            }
        }
        Object objD = cnimVar.a;
        Object obj = fcyl.a;
        int i2 = cnimVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            ((ekrd) b.e().h("com/google/android/apps/messaging/shared/tachygram/chat/penpal/PenpalGaiaOauth2TokenProviderImpl", "getGaiaOAuth2TokenInternal", 38, "PenpalGaiaOauth2TokenProviderImpl.kt")).q("Retrieving Penpal GAIA OAuth2 token");
            this.f.c("Bugle.Penpal.Transport.OAuth2.Attempt");
            cnimVar.c = 1;
            objD = d(cnimVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            cpgk cpgkVar = (cpgk) this.c.b();
            String str = ((Account) objD).name;
            String str2 = (String) a.e();
            try {
                dqzi dqziVar = cpgkVar.a;
                String strV = a.v(str2, "oauth2:");
                try {
                    try {
                        try {
                            Context context = ((dqzl) dqziVar).a;
                            int i3 = dbmj.a;
                            strD = dbmq.d(context, new Account(str, "com.google"), strV);
                        } catch (dbmt e) {
                            throw new dqzj(e.getMessage(), e.a(), e);
                        }
                    } catch (UserRecoverableAuthException e2) {
                        throw new dqzk(e2.getMessage(), e2.a());
                    }
                } catch (dbmi e3) {
                    throw new dqzh(e3);
                }
            } catch (Exception e4) {
                cqca.f("Bugle", "Exception getting oauth token: ".concat(e4.toString()));
                strD = null;
            }
            if (strD == null) {
                this.f.c("Bugle.Penpal.Transport.OAuth2.Failure.OAuth2Failure.Null");
                throw f(new cnis("Failed to retrieve Penpal OAuth2 token"), true);
            }
            ((ekrd) b.e().h("com/google/android/apps/messaging/shared/tachygram/chat/penpal/PenpalGaiaOauth2TokenProviderImpl", "getGaiaOAuth2TokenInternal", 43, "PenpalGaiaOauth2TokenProviderImpl.kt")).q("Retrieved Penpal GAIA OAuth2 token");
            this.f.c("Bugle.Penpal.Transport.OAuth2.Success");
            return strD;
        }
        fctl.b(objD);
        cnimVar.c = 2;
        objD = b((efwo) objD, cnimVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Exception {
        cnin cninVar;
        if (fcxyVar instanceof cnin) {
            cninVar = (cnin) fcxyVar;
            int i = cninVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cninVar.c = i - Integer.MIN_VALUE;
            } else {
                cninVar = new cnin(this, fcxyVar);
            }
        }
        Object objC = cninVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cninVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cgte cgteVar = (cgte) this.e.b();
            cninVar.c = 1;
            objC = cgteVar.c(cninVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        efwo efwoVar = (efwo) objC;
        if (efwoVar != null) {
            return efwoVar;
        }
        this.f.c("Bugle.Penpal.Transport.OAuth2.Failure.NoPenpalAccount");
        throw e(new cnis("No Penpal active account set or account invalid"));
    }
}
