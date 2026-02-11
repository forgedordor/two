package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxmj implements dxlw {
    public static final eksp a = eksp.c("GnpSdk");
    private static final long h = TimeUnit.MINUTES.toMillis(5);
    private static final long i = TimeUnit.HOURS.toMillis(1);
    public final Context b;
    public final fdjx c;
    public final Map d;
    public final feav e;
    public final Map f;
    public final feav g;
    private final diep j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxmj(Context context, diep diepVar, fdjx fdjxVar) {
        context.getClass();
        diepVar.getClass();
        fdjxVar.getClass();
        this.b = context;
        this.j = diepVar;
        this.c = fdjxVar;
        this.d = new LinkedHashMap();
        this.e = new feaz();
        this.f = new LinkedHashMap();
        this.g = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dxfo k(Throwable th, int i2) {
        return th instanceof UserRecoverableAuthException ? new dxls((UserRecoverableAuthException) th, i2) : th instanceof IOException ? new dxlt((IOException) th, i2) : new dxlr(th, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dxlz l(Account account, String str) throws Exception {
        Bundle bundle = Bundle.EMPTY;
        bundle.getClass();
        str.getClass();
        int i2 = dbmj.a;
        TokenData tokenDataB = dbmq.b(this.b, account, str, bundle);
        tokenDataB.getClass();
        String str2 = tokenDataB.b;
        str2.getClass();
        return new dxlz(str2, this.j.f().toEpochMilli(), tokenDataB.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean m(dxlz dxlzVar) {
        Long l = dxlzVar.c;
        return l != null ? TimeUnit.SECONDS.toMillis(l.longValue()) - this.j.f().toEpochMilli() > h : this.j.f().toEpochMilli() - dxlzVar.b < i - h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxlw
    public final /* synthetic */ dxft a(String str) {
        if (fbce.b()) {
            return (dxft) fdim.a(fcyi.a, new dxlu(this, str, null));
        }
        try {
            return new dxfx(dxmk.a(this.b, str));
        } catch (Exception e) {
            return k(e, 41);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxlw
    public final Object b(String str, String str2, fcxy fcxyVar) {
        return fdin.a(this.c.hE(), new dxmi(this, str, str2, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxlw
    public final Object c(String str, fcxy fcxyVar) {
        return fdin.a(this.c.hE(), new dxma(this, str, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxlw
    public final /* synthetic */ dxft d() {
        if (fbce.b()) {
            return (dxft) fdim.a(fcyi.a, new dxlv(this, null));
        }
        try {
            return new dxfx(dxmk.b(this.b));
        } catch (Exception e) {
            return k(e, 40);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dxft e(String str, String str2) {
        Account account = new Account(str, "com.google");
        try {
            dxlz dxlzVarL = l(account, str2);
            if (!m(dxlzVarL)) {
                a.o().I("Token for [%s, %s] is invalid with expiration %s, refreshing...", account.name, str2, dxlzVarL.c);
                j(dxlzVarL);
                dxlzVarL = l(account, str2);
            }
            a.o().I("Returning valid token for [%s, %s] with expiration %s", account.name, str2, dxlzVarL.c);
            return new dxfx(dxlzVarL.a);
        } catch (Exception e) {
            return k(e, 43);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dxlz f(dxly dxlyVar) throws Exception {
        dxlz dxlzVarL = l(dxlyVar.a, dxlyVar.b);
        this.d.put(dxlyVar, dxlzVarL);
        return dxlzVarL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dxlz g(dxly dxlyVar) throws Exception {
        dxlz dxlzVar = (dxlz) this.d.get(dxlyVar);
        if (dxlzVar != null) {
            if (m(dxlzVar)) {
                return dxlzVar;
            }
            j(dxlzVar);
        }
        return f(dxlyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, String str2, fcxy fcxyVar) {
        dxmb dxmbVar;
        if (fcxyVar instanceof dxmb) {
            dxmbVar = (dxmb) fcxyVar;
            int i2 = dxmbVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dxmbVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dxmbVar = new dxmb(this, fcxyVar);
            }
        }
        Object objC = dxmbVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dxmbVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            dxly dxlyVar = new dxly(new Account(str, "com.google"), str2);
            fdci fdciVar = new fdci();
            Map map = this.f;
            synchronized (map) {
                fdkf fdkfVarC = (fdkf) map.get(dxlyVar);
                if (fdkfVarC == null) {
                    fdkfVarC = fdil.c(this.c, null, new dxmc(this, dxlyVar, null), 3);
                    map.put(dxlyVar, fdkfVarC);
                }
                fdciVar.a = fdkfVarC;
            }
            fdkf fdkfVar = (fdkf) fdciVar.a;
            dxmbVar.c = 1;
            objC = fdkfVar.c(dxmbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Object obj = ((fctk) objC).a;
        Throwable thC = fctk.c(obj);
        return thC == null ? new dxfx(((dxlz) obj).a) : k(thC, 42);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:
    
        if (r11 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, String str2, fcxy fcxyVar) {
        dxmd dxmdVar;
        dxly dxlyVar;
        fdci fdciVar;
        feav feavVar;
        if (fcxyVar instanceof dxmd) {
            dxmdVar = (dxmd) fcxyVar;
            int i2 = dxmdVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dxmdVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dxmdVar = new dxmd(this, fcxyVar);
            }
        }
        Object objC = dxmdVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dxmdVar.c;
        try {
            if (i3 == 0) {
                fctl.b(objC);
                dxlyVar = new dxly(new Account(str, "com.google"), str2);
                fdciVar = new fdci();
                feavVar = this.g;
                dxmdVar.d = dxlyVar;
                dxmdVar.e = fdciVar;
                dxmdVar.f = (feaz) feavVar;
                dxmdVar.c = 1;
                if (feavVar.b(dxmdVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                Object obj = ((fctk) objC).a;
                Throwable thC = fctk.c(obj);
                return thC == null ? new dxfx(((dxlz) obj).a) : k(thC, 42);
            }
            feavVar = dxmdVar.f;
            fdciVar = dxmdVar.e;
            dxlyVar = dxmdVar.d;
            fctl.b(objC);
            Map map = this.f;
            fdkf fdkfVar = (fdkf) map.get(dxlyVar);
            if (fdkfVar == null) {
                fdkf fdkfVarC = fdil.c(this.c, null, new dxmf(this, dxlyVar, null), 3);
                map.put(dxlyVar, fdkfVarC);
                fdciVar.a = fdkfVarC;
            } else {
                fdciVar.a = fdkfVar;
            }
            feavVar.d();
            fdkf fdkfVar2 = (fdkf) fdciVar.a;
            dxmdVar.d = null;
            dxmdVar.e = null;
            dxmdVar.f = null;
            dxmdVar.c = 2;
            objC = fdkfVar2.c(dxmdVar);
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(dxlz dxlzVar) throws Exception {
        int i2 = dbmj.a;
        dbmq.f(this.b, dxlzVar.a);
    }
}
