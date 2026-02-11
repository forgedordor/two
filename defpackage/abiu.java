package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abiu {
    public static final abiu a = new abiu();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private abiu() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(efwo efwoVar, egej egejVar, fcsu fcsuVar, fcsu fcsuVar2, fcxy fcxyVar) throws Throwable {
        abiq abiqVar;
        fcsu fcsuVar3;
        fcsu fcsuVar4;
        efwo efwoVar2;
        String str;
        fcsu fcsuVar5;
        fcsu fcsuVar6;
        Optional optional;
        fcsu fcsuVar7;
        if (fcxyVar instanceof abiq) {
            abiqVar = (abiq) fcxyVar;
            int i = abiqVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                abiqVar.f = i - Integer.MIN_VALUE;
            } else {
                abiqVar = new abiq(this, fcxyVar);
            }
        }
        Object objC = abiqVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = abiqVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureB = egejVar.b(efwoVar);
            abiqVar.a = efwoVar;
            abiqVar.b = fcsuVar;
            abiqVar.c = fcsuVar2;
            abiqVar.f = 1;
            objC = fdxs.c(listenableFutureB, abiqVar);
            fcsuVar4 = fcsuVar;
            fcsuVar3 = fcsuVar2;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fcsuVar7 = (fcsu) abiqVar.a;
                fctl.b(objC);
                if (((Boolean) objC).booleanValue()) {
                    auvh.h(((abfv) fcsuVar7.b()).i(abft.PAIRING));
                }
                return fctx.a;
            }
            str = abiqVar.g;
            Object obj = abiqVar.c;
            Object obj2 = abiqVar.b;
            efwoVar2 = (efwo) abiqVar.a;
            fctl.b(objC);
            fcsuVar5 = obj;
            fcsuVar6 = obj2;
            optional = (Optional) objC;
            if (optional.isPresent() && fdbq.f(str, optional.get())) {
                eiju eijuVarA = ((abic) fcsuVar5.b()).a(efwoVar2);
                abiqVar.a = fcsuVar6;
                abiqVar.b = null;
                abiqVar.c = null;
                abiqVar.g = null;
                abiqVar.f = 3;
                objC = fdxs.c(eijuVarA, abiqVar);
                if (objC != fcylVar) {
                    fcsuVar7 = fcsuVar6;
                    if (((Boolean) objC).booleanValue()) {
                    }
                }
                return fcylVar;
            }
            return fctx.a;
        }
        Object obj3 = abiqVar.c;
        Object obj4 = abiqVar.b;
        efwoVar = (efwo) abiqVar.a;
        fctl.b(objC);
        fcsuVar4 = obj4;
        fcsuVar3 = obj3;
        String str2 = (String) objC;
        eiju eijuVarD = ((abfv) fcsuVar4.b()).d();
        eijuVarD.getClass();
        abiqVar.a = efwoVar;
        abiqVar.b = fcsuVar4;
        abiqVar.c = fcsuVar3;
        abiqVar.g = str2;
        abiqVar.f = 2;
        objC = fdxs.c(eijuVarD, abiqVar);
        if (objC != fcylVar) {
            fcsu fcsuVar8 = fcsuVar3;
            efwoVar2 = efwoVar;
            str = str2;
            fcsuVar5 = fcsuVar8;
            fcsuVar6 = fcsuVar4;
            optional = (Optional) objC;
            if (optional.isPresent()) {
                eiju eijuVarA2 = ((abic) fcsuVar5.b()).a(efwoVar2);
                abiqVar.a = fcsuVar6;
                abiqVar.b = null;
                abiqVar.c = null;
                abiqVar.g = null;
                abiqVar.f = 3;
                objC = fdxs.c(eijuVarA2, abiqVar);
                if (objC != fcylVar) {
                }
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcsu fcsuVar, fcsu fcsuVar2, fcxy fcxyVar) throws Throwable {
        abit abitVar;
        if (fcxyVar instanceof abit) {
            abitVar = (abit) fcxyVar;
            int i = abitVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                abitVar.c = i - Integer.MIN_VALUE;
            } else {
                abitVar = new abit(this, fcxyVar);
            }
        }
        Object objC = abitVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = abitVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarE = ((abfv) fcsuVar2.b()).e();
            abitVar.d = (ahmz) fcsuVar;
            abitVar.c = 1;
            objC = fdxs.c(eijuVarE, abitVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fcsuVar = abitVar.d;
            fctl.b(objC);
        }
        if (((abft) objC) == abft.NOT_PAIRED) {
            abod abodVarA = ((aboe) fcsuVar.b()).a();
            abodVarA.d = true;
            abou abouVar = abou.FOREGROUND;
            eppg eppgVar = (eppg) eppi.a.createBuilder();
            evrl evrlVar = evrl.a;
            eppgVar.copyOnWrite();
            eppi eppiVar = (eppi) eppgVar.instance;
            evrlVar.getClass();
            eppiVar.c = evrlVar;
            eppiVar.b = 208;
            abodVarA.d(abouVar, (eppi) eppgVar.build());
        }
        return fctx.a;
    }
}
