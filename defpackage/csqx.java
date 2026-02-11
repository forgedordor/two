package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csqx extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ csrb c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csqx(fcxy fcxyVar, String str, csrb csrbVar) {
        super(2, fcxyVar);
        this.b = str;
        this.c = csrbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csqx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        csql csqlVar;
        Closeable closeable;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (this.b.length() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            csrb csrbVar = this.c;
            this.a = 1;
            obj = csrbVar.c(false, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                closeable = (Closeable) this.d;
                try {
                    fctl.b(obj);
                    fczl.a(closeable, null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(closeable, th);
                        throw th2;
                    }
                }
            }
            csqlVar = (csql) this.d;
            fctl.b(obj);
            String str = (String) obj;
            eztf eztfVar = (eztf) eztg.a.createBuilder();
            eztfVar.getClass();
            eztfVar.copyOnWrite();
            eztg eztgVar = (eztg) eztfVar.instance;
            eztgVar.c = csqlVar.b;
            eztgVar.b = 1 | eztgVar.b;
            csrb csrbVar2 = this.c;
            ezol ezolVarA = csrbVar2.a(this.b);
            eztfVar.copyOnWrite();
            eztg eztgVar2 = (eztg) eztfVar.instance;
            eztgVar2.d = ezolVarA;
            eztgVar2.b = 2 | eztgVar2.b;
            str.getClass();
            eztfVar.copyOnWrite();
            ((eztg) eztfVar.instance).e = str;
            eztfVar.copyOnWrite();
            eztg eztgVar3 = (eztg) eztfVar.instance;
            eztgVar3.f = csqlVar.d;
            eztgVar3.b |= 4;
            evsn evsnVarBuild = eztfVar.build();
            evsnVarBuild.getClass();
            eztg eztgVar4 = (eztg) evsnVarBuild;
            if (eicg.b(u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("TachyonSpamGrpc#reclassifyIsStrangerSpam#getSpamState");
            try {
                csrc csrcVar = (csrc) csrbVar2.c.b();
                eyjy eyjyVar = csqlVar.a;
                this.d = eieuVarH;
                this.a = 3;
                obj = csrcVar.d(eyjyVar, eztgVar4, this);
                if (obj != fcylVar) {
                    closeable = eieuVarH;
                    fczl.a(closeable, null);
                    return obj;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                closeable = eieuVarH;
                throw th;
            }
        }
        fctl.b(obj);
        csqlVar = (csql) obj;
        if (csqlVar == null) {
            return null;
        }
        csrb csrbVar3 = this.c;
        String str2 = csqlVar.b.c;
        str2.getClass();
        this.d = csqlVar;
        this.a = 2;
        obj = csrbVar3.d(str2, this);
        if (obj != fcylVar) {
            String str3 = (String) obj;
            eztf eztfVar2 = (eztf) eztg.a.createBuilder();
            eztfVar2.getClass();
            eztfVar2.copyOnWrite();
            eztg eztgVar5 = (eztg) eztfVar2.instance;
            eztgVar5.c = csqlVar.b;
            eztgVar5.b = 1 | eztgVar5.b;
            csrb csrbVar22 = this.c;
            ezol ezolVarA2 = csrbVar22.a(this.b);
            eztfVar2.copyOnWrite();
            eztg eztgVar22 = (eztg) eztfVar2.instance;
            eztgVar22.d = ezolVarA2;
            eztgVar22.b = 2 | eztgVar22.b;
            str3.getClass();
            eztfVar2.copyOnWrite();
            ((eztg) eztfVar2.instance).e = str3;
            eztfVar2.copyOnWrite();
            eztg eztgVar32 = (eztg) eztfVar2.instance;
            eztgVar32.f = csqlVar.d;
            eztgVar32.b |= 4;
            evsn evsnVarBuild2 = eztfVar2.build();
            evsnVarBuild2.getClass();
            eztg eztgVar42 = (eztg) evsnVarBuild2;
            if (eicg.b(u())) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csqx csqxVar = new csqx(fcxyVar, this.b, this.c);
        csqxVar.d = obj;
        return csqxVar;
    }
}
