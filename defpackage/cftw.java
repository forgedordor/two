package defpackage;

import java.io.IOException;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cftw extends eywr {
    private final cfua a;
    private final eigp b;
    private final cftq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cftw(fcyh fcyhVar, cfua cfuaVar, eigp eigpVar, cftq cftqVar) {
        super(fcyhVar);
        fcyhVar.getClass();
        eigpVar.getClass();
        cftqVar.getClass();
        this.a = cfuaVar;
        this.b = eigpVar;
        this.d = cftqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eywx e() {
        fbod fbodVar = cfsg.a;
        fbog fbogVarK = fbog.k();
        fbogVarK.getClass();
        cfsf cfsfVarA = cfsg.a(fbogVarK);
        return this.a.a(cfsfVarA.a, cfsfVarA.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0029 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    @Override // defpackage.eywr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezho ezhoVar, fcxy fcxyVar) throws Throwable {
        cftr cftrVar;
        Throwable th;
        ?? r6;
        if (fcxyVar instanceof cftr) {
            cftrVar = (cftr) fcxyVar;
            int i = cftrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftrVar.d = i - Integer.MIN_VALUE;
            } else {
                cftrVar = new cftr(this, fcxyVar);
            }
        }
        Object obj = cftrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cftrVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            eieh eiehVarA = this.b.a("PersistentMessagingProxyService#ackMessages");
            try {
                eywx eywxVarE = e();
                cftrVar.a = eiehVarA;
                cftrVar.d = 1;
                Object objB = eywxVarE.b(ezhoVar, new fbrg(), cftrVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
                obj = objB;
                r6 = eiehVarA;
            } catch (Throwable th2) {
                th = th2;
                r6 = eiehVarA;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r6 = cftrVar.a;
            try {
                fctl.b(obj);
                r6 = r6;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(r6, th);
                    throw th4;
                }
            }
        }
        ezhq ezhqVar = (ezhq) obj;
        fczl.a(r6, null);
        return ezhqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0029 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    @Override // defpackage.eywr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ezkf ezkfVar, fcxy fcxyVar) throws Throwable {
        cfts cftsVar;
        Throwable th;
        ?? r6;
        if (fcxyVar instanceof cfts) {
            cftsVar = (cfts) fcxyVar;
            int i = cftsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftsVar.d = i - Integer.MIN_VALUE;
            } else {
                cftsVar = new cfts(this, fcxyVar);
            }
        }
        Object obj = cftsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cftsVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            eieh eiehVarA = this.b.a("PersistentMessagingProxyService#pullMessages");
            try {
                eywx eywxVarE = e();
                cftsVar.a = eiehVarA;
                cftsVar.d = 1;
                Object objD = eywxVarE.d(ezkfVar, new fbrg(), cftsVar);
                if (objD == fcylVar) {
                    return fcylVar;
                }
                obj = objD;
                r6 = eiehVarA;
            } catch (Throwable th2) {
                th = th2;
                r6 = eiehVarA;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r6 = cftsVar.a;
            try {
                fctl.b(obj);
                r6 = r6;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(r6, th);
                    throw th4;
                }
            }
        }
        ezkh ezkhVar = (ezkh) obj;
        fczl.a(r6, null);
        return ezkhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.eywr
    public final fdpl d(ezkl ezklVar) throws IOException {
        eieh eiehVarA = this.b.a("PersistentMessagingProxyService#receiveMessages");
        try {
            fbod fbodVar = cfsg.a;
            fbog fbogVarK = fbog.k();
            fbogVarK.getClass();
            cfsf cfsfVarA = cfsg.a(fbogVarK);
            cftq cftqVar = this.d;
            ezol ezolVar = cfsfVarA.b;
            Map map = cftqVar.a;
            Object cfvsVar = map.get(ezolVar);
            if (cfvsVar == null) {
                cfvp cfvpVar = cftqVar.b;
                fdjx fdjxVar = (fdjx) cfvpVar.a.b();
                fdjxVar.getClass();
                cfvm cfvmVar = (cfvm) cfvpVar.b.b();
                cfvmVar.getClass();
                cfuu cfuuVar = (cfuu) cfvpVar.c.b();
                cfuuVar.getClass();
                cfvsVar = new cfvs(fdjxVar, cfvmVar, cfuuVar, ezolVar);
                map.put(ezolVar, cfvsVar);
            }
            cftv cftvVar = new cftv(((cfvo) cfvsVar).b(new cfvn(ezklVar, cfsfVarA.a, cfsfVarA.c)));
            fczl.a(eiehVarA, null);
            return cftvVar;
        } finally {
        }
    }
}
