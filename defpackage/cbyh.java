package defpackage;

import android.content.Context;
import com.sun.jna.Memory;
import j$.io.FileRetargetClass;
import j$.nio.file.Path;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbyh implements cbum {
    public static final /* synthetic */ int e = 0;
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/client/ZinniaMlsClient");
    private static final feav g = new feaz();
    public final ccpl a;
    public final epvr b;
    public final cbvk c;
    public final ahmf d;
    private final Context h;
    private final fcyh i;
    private final fcsu j;
    private final boolean k;
    private final fcsu l;
    private final ccos m;
    private final fcsu n;
    private final fcsu o;
    private final cbwm p;
    private fdhz q;
    private final cbwt r;
    private final ahmy s;
    private final ahko t;
    private final ahjz u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbyh(Context context, fcyh fcyhVar, ahmf ahmfVar, fcsu fcsuVar, ccpl ccplVar, epvr epvrVar, boolean z, fcsu fcsuVar2, ahmy ahmyVar, ahkh ahkhVar, ccos ccosVar, fcsu fcsuVar3, ahko ahkoVar, fcsu fcsuVar4, cbwm cbwmVar, ahjz ahjzVar) {
        context.getClass();
        fcyhVar.getClass();
        ahmfVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        ahmyVar.getClass();
        ahkhVar.getClass();
        fcsuVar3.getClass();
        ahkoVar.getClass();
        fcsuVar4.getClass();
        ahjzVar.getClass();
        this.h = context;
        this.i = fcyhVar;
        this.d = ahmfVar;
        this.j = fcsuVar;
        this.a = ccplVar;
        this.b = epvrVar;
        this.k = z;
        this.l = fcsuVar2;
        this.s = ahmyVar;
        this.m = ccosVar;
        this.n = fcsuVar3;
        this.t = ahkoVar;
        this.o = fcsuVar4;
        this.p = cbwmVar;
        this.u = ahjzVar;
        fdia fdiaVar = fdia.a;
        this.q = new fdhz(null, fdiaVar);
        cbwt cbwtVar = new cbwt(new fdhz(null, fdiaVar));
        this.r = cbwtVar;
        this.c = new cbwa(cbwtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbum
    public final epvv a(byte[] bArr) throws Throwable {
        Object objA;
        this.j.b();
        eqbi eqbiVar = eqbh.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        bArrCopyOf.getClass();
        fcti fctiVarC = epzk.c(bArrCopyOf);
        Memory memory = (Memory) fctiVarC.a;
        epzp epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_commit_list = eqbh.a.Zinnia_TlsStructConverter_convert_from_serialized_tls_to_commit_list((eqau) fctiVarC.b);
        if (epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_commit_list.isOk == 1) {
            eqam eqamVar = new eqam(epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_commit_list.union.ok);
            eqamVar.a();
            objA = eqamVar;
            if (memory != null) {
                memory.close();
                objA = eqamVar;
            }
        } else {
            eqbs eqbsVar = new eqbs(epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_commit_list.union.err);
            eqbsVar.b();
            if (memory != null) {
                memory.close();
            }
            objA = fctl.a(eqbsVar);
        }
        fctl.b(objA);
        byte[] bArrB = ((eqam) objA).b();
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrB, bArrB.length);
        bArrCopyOf2.getClass();
        epvv epvvVar = (epvv) evsn.parseFrom(epvv.a, bArrCopyOf2);
        epvvVar.getClass();
        return epvvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbum
    public final epwj b(byte[] bArr) throws Throwable {
        Object objA;
        this.j.b();
        eqbi eqbiVar = eqbh.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        bArrCopyOf.getClass();
        fcti fctiVarC = epzk.c(bArrCopyOf);
        Memory memory = (Memory) fctiVarC.a;
        epzp epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_proposal_list = eqbh.a.Zinnia_TlsStructConverter_convert_from_serialized_tls_to_proposal_list((eqau) fctiVarC.b);
        if (epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_proposal_list.isOk == 1) {
            eqam eqamVar = new eqam(epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_proposal_list.union.ok);
            eqamVar.a();
            objA = eqamVar;
            if (memory != null) {
                memory.close();
                objA = eqamVar;
            }
        } else {
            eqbs eqbsVar = new eqbs(epzpVarZinnia_TlsStructConverter_convert_from_serialized_tls_to_proposal_list.union.err);
            eqbsVar.b();
            if (memory != null) {
                memory.close();
            }
            objA = fctl.a(eqbsVar);
        }
        fctl.b(objA);
        byte[] bArrB = ((eqam) objA).b();
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrB, bArrB.length);
        bArrCopyOf2.getClass();
        epwj epwjVar = (epwj) evsn.parseFrom(epwj.a, bArrCopyOf2);
        epwjVar.getClass();
        return epwjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ccep ccepVar, List list, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbwx cbwxVar;
        List list2;
        if (fcxyVar instanceof cbwx) {
            cbwxVar = (cbwx) fcxyVar;
            int i = cbwxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbwxVar.d = i - Integer.MIN_VALUE;
            } else {
                cbwxVar = new cbwx(this, fcxyVar);
            }
        }
        Object objW = cbwxVar.b;
        Object obj = fcyl.a;
        int i2 = cbwxVar.d;
        if (i2 == 0) {
            fctl.b(objW);
            cbwxVar.e = ccepVar;
            cbwxVar.a = list;
            cbwxVar.f = enbaVar;
            cbwxVar.d = 1;
            objW = w(cbwxVar);
            list2 = list;
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        enbaVar = cbwxVar.f;
        Object obj2 = cbwxVar.a;
        ccepVar = cbwxVar.e;
        fctl.b(objW);
        list2 = obj2;
        fcyh fcyhVarA = eicg.a(this.i);
        cbww cbwwVar = new cbww(null, this, ccepVar, list2, enbaVar);
        cbwxVar.e = null;
        cbwxVar.a = null;
        cbwxVar.f = null;
        cbwxVar.d = 2;
        Object objA = fdin.a(fcyhVarA, cbwwVar, cbwxVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ccep ccepVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbwz cbwzVar;
        if (fcxyVar instanceof cbwz) {
            cbwzVar = (cbwz) fcxyVar;
            int i = cbwzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbwzVar.c = i - Integer.MIN_VALUE;
            } else {
                cbwzVar = new cbwz(this, fcxyVar);
            }
        }
        Object objW = cbwzVar.a;
        Object obj = fcyl.a;
        int i2 = cbwzVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbwzVar.d = ccepVar;
            cbwzVar.e = enbaVar;
            cbwzVar.c = 1;
            objW = w(cbwzVar);
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        enbaVar = cbwzVar.e;
        ccepVar = cbwzVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbwy cbwyVar = new cbwy(null, this, ccepVar, enbaVar);
        cbwzVar.d = null;
        cbwzVar.e = null;
        cbwzVar.c = 2;
        Object objA = fdin.a(fcyhVarA, cbwyVar, cbwzVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cbwd cbwdVar, ccep ccepVar, basd basdVar, ccct ccctVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxb cbxbVar;
        ccep ccepVar2;
        enba enbaVar2;
        cbwd cbwdVar2;
        ccct ccctVar2;
        basd basdVar2;
        if (fcxyVar instanceof cbxb) {
            cbxbVar = (cbxb) fcxyVar;
            int i = cbxbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxbVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxbVar = new cbxb(this, fcxyVar);
            }
        }
        cbxb cbxbVar2 = cbxbVar;
        Object obj = cbxbVar2.a;
        Object obj2 = fcyl.a;
        int i2 = cbxbVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!basdVar.k()) {
                throw new IllegalArgumentException("MessageId is empty.");
            }
            cbxbVar2.d = cbwdVar;
            cbxbVar2.e = ccepVar;
            cbxbVar2.f = basdVar;
            cbxbVar2.g = ccctVar;
            cbxbVar2.h = enbaVar;
            cbxbVar2.c = 1;
            Object objW = w(cbxbVar2);
            if (objW != obj2) {
                ccepVar2 = ccepVar;
                obj = objW;
                enbaVar2 = enbaVar;
                cbwdVar2 = cbwdVar;
                ccctVar2 = ccctVar;
                basdVar2 = basdVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        enba enbaVar3 = cbxbVar2.h;
        ccct ccctVar3 = cbxbVar2.g;
        basd basdVar3 = cbxbVar2.f;
        ccep ccepVar3 = cbxbVar2.e;
        cbwd cbwdVar3 = cbxbVar2.d;
        fctl.b(obj);
        ccctVar2 = ccctVar3;
        cbwdVar2 = cbwdVar3;
        basdVar2 = basdVar3;
        ccepVar2 = ccepVar3;
        enbaVar2 = enbaVar3;
        fcyh fcyhVarA = eicg.a(this.i);
        cbxa cbxaVar = new cbxa(null, this, cbwdVar2, ccepVar2, basdVar2, ccctVar2, enbaVar2);
        cbxbVar2.d = null;
        cbxbVar2.e = null;
        cbxbVar2.f = null;
        cbxbVar2.g = null;
        cbxbVar2.h = null;
        cbxbVar2.c = 2;
        Object objA = fdin.a(fcyhVarA, cbxaVar, cbxbVar2);
        return objA == obj2 ? obj2 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ccep ccepVar, eprw eprwVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxd cbxdVar;
        if (fcxyVar instanceof cbxd) {
            cbxdVar = (cbxd) fcxyVar;
            int i = cbxdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxdVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxdVar = new cbxd(this, fcxyVar);
            }
        }
        Object objW = cbxdVar.a;
        Object obj = fcyl.a;
        int i2 = cbxdVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbxdVar.d = ccepVar;
            cbxdVar.e = eprwVar;
            cbxdVar.f = enbaVar;
            cbxdVar.c = 1;
            objW = w(cbxdVar);
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        enbaVar = cbxdVar.f;
        eprwVar = cbxdVar.e;
        ccepVar = cbxdVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbxc cbxcVar = new cbxc(null, this, ccepVar, eprwVar, enbaVar);
        cbxdVar.d = null;
        cbxdVar.e = null;
        cbxdVar.f = null;
        cbxdVar.c = 2;
        Object objA = fdin.a(fcyhVarA, cbxcVar, cbxdVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ccep ccepVar, epsb epsbVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxf cbxfVar;
        if (fcxyVar instanceof cbxf) {
            cbxfVar = (cbxf) fcxyVar;
            int i = cbxfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxfVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxfVar = new cbxf(this, fcxyVar);
            }
        }
        Object objW = cbxfVar.a;
        Object obj = fcyl.a;
        int i2 = cbxfVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbxfVar.d = ccepVar;
            cbxfVar.e = epsbVar;
            cbxfVar.f = enbaVar;
            cbxfVar.c = 1;
            objW = w(cbxfVar);
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        enbaVar = cbxfVar.f;
        epsbVar = cbxfVar.e;
        ccepVar = cbxfVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbxe cbxeVar = new cbxe(null, this, ccepVar, epsbVar, enbaVar);
        cbxfVar.d = null;
        cbxfVar.e = null;
        cbxfVar.f = null;
        cbxfVar.c = 2;
        Object objA = fdin.a(fcyhVarA, cbxeVar, cbxfVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ccep ccepVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxh cbxhVar;
        if (fcxyVar instanceof cbxh) {
            cbxhVar = (cbxh) fcxyVar;
            int i = cbxhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxhVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxhVar = new cbxh(this, fcxyVar);
            }
        }
        Object objW = cbxhVar.a;
        Object obj = fcyl.a;
        int i2 = cbxhVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbxhVar.d = ccepVar;
            cbxhVar.e = enbaVar;
            cbxhVar.c = 1;
            objW = w(cbxhVar);
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        enbaVar = cbxhVar.e;
        ccepVar = cbxhVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbxg cbxgVar = new cbxg(null, this, enbaVar, ccepVar);
        cbxhVar.d = null;
        cbxhVar.e = null;
        cbxhVar.c = 2;
        Object objA = fdin.a(fcyhVarA, cbxgVar, cbxhVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxj cbxjVar;
        if (fcxyVar instanceof cbxj) {
            cbxjVar = (cbxj) fcxyVar;
            int i2 = cbxjVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cbxjVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cbxjVar = new cbxj(this, fcxyVar);
            }
        }
        Object objW = cbxjVar.b;
        Object obj = fcyl.a;
        int i3 = cbxjVar.d;
        if (i3 == 0) {
            fctl.b(objW);
            if (i < 0) {
                throw new IllegalArgumentException(a.g(i, "Count needs to be non-negative: "));
            }
            cbxjVar.e = enbaVar;
            cbxjVar.a = i;
            cbxjVar.d = 1;
            objW = w(cbxjVar);
            if (objW != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        i = cbxjVar.a;
        enbaVar = cbxjVar.e;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbxi cbxiVar = new cbxi(null, this, enbaVar, i);
        cbxjVar.e = null;
        cbxjVar.d = 2;
        Object objA = fdin.a(fcyhVarA, cbxiVar, cbxjVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        cbxk cbxkVar;
        if (fcxyVar instanceof cbxk) {
            cbxkVar = (cbxk) fcxyVar;
            int i = cbxkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxkVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxkVar = new cbxk(this, fcxyVar);
            }
        }
        Object objW = cbxkVar.a;
        Object obj = fcyl.a;
        int i2 = cbxkVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbxkVar.c = 1;
            objW = w(cbxkVar);
            if (objW == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
        }
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbum
    public final Object k(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.i), new cbxm(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(ccep ccepVar, epti eptiVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxo cbxoVar;
        if (fcxyVar instanceof cbxo) {
            cbxoVar = (cbxo) fcxyVar;
            int i = cbxoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxoVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxoVar = new cbxo(this, fcxyVar);
            }
        }
        Object objW = cbxoVar.a;
        Object obj = fcyl.a;
        int i2 = cbxoVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbxoVar.d = ccepVar;
            cbxoVar.e = eptiVar;
            cbxoVar.f = enbaVar;
            cbxoVar.c = 1;
            objW = w(cbxoVar);
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        enbaVar = cbxoVar.f;
        eptiVar = cbxoVar.e;
        ccepVar = cbxoVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbxn cbxnVar = new cbxn(null, this, ccepVar, eptiVar, enbaVar);
        cbxoVar.d = null;
        cbxoVar.e = null;
        cbxoVar.f = null;
        cbxoVar.c = 2;
        Object objA = fdin.a(fcyhVarA, cbxnVar, cbxoVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(cbwd cbwdVar, List list, evqs evqsVar, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxq cbxqVar;
        List list2;
        Object obj;
        enba enbaVar2;
        Object obj2;
        cbwd cbwdVar2;
        if (fcxyVar instanceof cbxq) {
            cbxqVar = (cbxq) fcxyVar;
            int i = cbxqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxqVar.e = i - Integer.MIN_VALUE;
            } else {
                cbxqVar = new cbxq(this, fcxyVar);
            }
        }
        cbxq cbxqVar2 = cbxqVar;
        Object obj3 = cbxqVar2.c;
        Object obj4 = fcyl.a;
        int i2 = cbxqVar2.e;
        if (i2 == 0) {
            fctl.b(obj3);
            cbxqVar2.f = cbwdVar;
            cbxqVar2.a = list;
            cbxqVar2.b = evqsVar;
            cbxqVar2.g = enbaVar;
            cbxqVar2.e = 1;
            Object objW = w(cbxqVar2);
            if (objW != obj4) {
                list2 = list;
                obj = evqsVar;
                enbaVar2 = enbaVar;
                obj2 = objW;
                cbwdVar2 = cbwdVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
            return obj3;
        }
        enba enbaVar3 = cbxqVar2.g;
        Object obj5 = cbxqVar2.b;
        Object obj6 = cbxqVar2.a;
        cbwd cbwdVar3 = cbxqVar2.f;
        fctl.b(obj3);
        enbaVar2 = enbaVar3;
        obj2 = obj3;
        obj = obj5;
        cbwdVar2 = cbwdVar3;
        list2 = obj6;
        fcyh fcyhVarA = eicg.a(this.i);
        cbxp cbxpVar = new cbxp(null, this, cbwdVar2, list2, (evqs) obj, enbaVar2);
        cbxqVar2.f = null;
        cbxqVar2.a = null;
        cbxqVar2.b = null;
        cbxqVar2.g = null;
        cbxqVar2.e = 2;
        Object objA = fdin.a(fcyhVarA, cbxpVar, cbxqVar2);
        return objA == obj4 ? obj4 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(cbwd cbwdVar, cchc cchcVar, epsb epsbVar, int i, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxs cbxsVar;
        int i2;
        cchc cchcVar2;
        enba enbaVar2;
        cbwd cbwdVar2;
        epsb epsbVar2;
        if (fcxyVar instanceof cbxs) {
            cbxsVar = (cbxs) fcxyVar;
            int i3 = cbxsVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cbxsVar.d = i3 - Integer.MIN_VALUE;
            } else {
                cbxsVar = new cbxs(this, fcxyVar);
            }
        }
        cbxs cbxsVar2 = cbxsVar;
        Object obj = cbxsVar2.b;
        Object obj2 = fcyl.a;
        int i4 = cbxsVar2.d;
        if (i4 == 0) {
            fctl.b(obj);
            cbxsVar2.e = cbwdVar;
            cbxsVar2.f = cchcVar;
            cbxsVar2.g = epsbVar;
            cbxsVar2.h = enbaVar;
            i2 = i;
            cbxsVar2.a = i2;
            cbxsVar2.d = 1;
            Object objW = w(cbxsVar2);
            if (objW != obj2) {
                cchcVar2 = cchcVar;
                obj = objW;
                enbaVar2 = enbaVar;
                cbwdVar2 = cbwdVar;
                epsbVar2 = epsbVar;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        int i5 = cbxsVar2.a;
        enba enbaVar3 = cbxsVar2.h;
        epsb epsbVar3 = cbxsVar2.g;
        cchc cchcVar3 = cbxsVar2.f;
        cbwd cbwdVar3 = cbxsVar2.e;
        fctl.b(obj);
        epsbVar2 = epsbVar3;
        cchcVar2 = cchcVar3;
        enbaVar2 = enbaVar3;
        cbwdVar2 = cbwdVar3;
        i2 = i5;
        fcyh fcyhVarA = eicg.a(this.i);
        cbxr cbxrVar = new cbxr(null, this, cbwdVar2, cchcVar2, epsbVar2, i2, enbaVar2);
        cbxsVar2.e = null;
        cbxsVar2.f = null;
        cbxsVar2.g = null;
        cbxsVar2.h = null;
        cbxsVar2.d = 2;
        Object objA = fdin.a(fcyhVarA, cbxrVar, cbxsVar2);
        return objA == obj2 ? obj2 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(cbwd cbwdVar, eyxu eyxuVar, fcxy fcxyVar) throws Throwable {
        cbxu cbxuVar;
        if (fcxyVar instanceof cbxu) {
            cbxuVar = (cbxu) fcxyVar;
            int i = cbxuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxuVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxuVar = new cbxu(this, fcxyVar);
            }
        }
        Object objW = cbxuVar.a;
        Object obj = fcyl.a;
        int i2 = cbxuVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbxuVar.d = cbwdVar;
            cbxuVar.e = eyxuVar;
            cbxuVar.c = 1;
            objW = w(cbxuVar);
            if (objW != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return objW;
        }
        eyxuVar = cbxuVar.e;
        cbwdVar = cbxuVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbxt cbxtVar = new cbxt(null, this, cbwdVar, eyxuVar);
        cbxuVar.d = null;
        cbxuVar.e = null;
        cbxuVar.c = 2;
        Object objA = fdin.a(fcyhVarA, cbxtVar, cbxuVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(cbwd cbwdVar, cchc cchcVar, int i, evqs evqsVar, aubq aubqVar, enba enbaVar, basd basdVar, fcxy fcxyVar) throws Throwable {
        cbxw cbxwVar;
        basd basdVar2;
        cbwd cbwdVar2;
        aubq aubqVar2;
        int i2;
        enba enbaVar2;
        Object obj;
        cchc cchcVar2;
        if (fcxyVar instanceof cbxw) {
            cbxwVar = (cbxw) fcxyVar;
            int i3 = cbxwVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cbxwVar.e = i3 - Integer.MIN_VALUE;
            } else {
                cbxwVar = new cbxw(this, fcxyVar);
            }
        }
        cbxw cbxwVar2 = cbxwVar;
        Object obj2 = cbxwVar2.c;
        Object obj3 = fcyl.a;
        int i4 = cbxwVar2.e;
        if (i4 == 0) {
            fctl.b(obj2);
            cbxwVar2.f = cbwdVar;
            cbxwVar2.g = cchcVar;
            cbxwVar2.a = evqsVar;
            cbxwVar2.h = aubqVar;
            cbxwVar2.i = enbaVar;
            cbxwVar2.j = basdVar;
            cbxwVar2.b = i;
            cbxwVar2.e = 1;
            Object objW = w(cbxwVar2);
            if (objW != obj3) {
                obj2 = objW;
                basdVar2 = basdVar;
                cbwdVar2 = cbwdVar;
                aubqVar2 = aubqVar;
                i2 = i;
                enbaVar2 = enbaVar;
                obj = evqsVar;
                cchcVar2 = cchcVar;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return obj2;
        }
        int i5 = cbxwVar2.b;
        basd basdVar3 = cbxwVar2.j;
        enba enbaVar3 = cbxwVar2.i;
        aubq aubqVar3 = cbxwVar2.h;
        obj = cbxwVar2.a;
        cchc cchcVar3 = cbxwVar2.g;
        cbwd cbwdVar3 = cbxwVar2.f;
        fctl.b(obj2);
        basdVar2 = basdVar3;
        cbwdVar2 = cbwdVar3;
        enbaVar2 = enbaVar3;
        cchcVar2 = cchcVar3;
        aubqVar2 = aubqVar3;
        i2 = i5;
        fcyh fcyhVarA = eicg.a(this.i);
        cbxv cbxvVar = new cbxv(null, this, cbwdVar2, cchcVar2, i2, (evqs) obj, aubqVar2, enbaVar2, basdVar2);
        cbxwVar2.f = null;
        cbxwVar2.g = null;
        cbxwVar2.a = null;
        cbxwVar2.h = null;
        cbxwVar2.i = null;
        cbxwVar2.j = null;
        cbxwVar2.e = 2;
        Object objA = fdin.a(fcyhVarA, cbxvVar, cbxwVar2);
        return objA == obj3 ? obj3 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(cbwd cbwdVar, cchc cchcVar, eprw eprwVar, ccep ccepVar, int i, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbxy cbxyVar;
        int i2;
        enba enbaVar2;
        cbwd cbwdVar2;
        ccep ccepVar2;
        eprw eprwVar2;
        cchc cchcVar2;
        if (fcxyVar instanceof cbxy) {
            cbxyVar = (cbxy) fcxyVar;
            int i3 = cbxyVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cbxyVar.d = i3 - Integer.MIN_VALUE;
            } else {
                cbxyVar = new cbxy(this, fcxyVar);
            }
        }
        cbxy cbxyVar2 = cbxyVar;
        Object obj = cbxyVar2.b;
        Object obj2 = fcyl.a;
        int i4 = cbxyVar2.d;
        if (i4 == 0) {
            fctl.b(obj);
            cbxyVar2.e = cbwdVar;
            cbxyVar2.f = cchcVar;
            cbxyVar2.g = eprwVar;
            cbxyVar2.h = ccepVar;
            cbxyVar2.i = enbaVar;
            i2 = i;
            cbxyVar2.a = i2;
            cbxyVar2.d = 1;
            Object objW = w(cbxyVar2);
            if (objW != obj2) {
                obj = objW;
                enbaVar2 = enbaVar;
                cbwdVar2 = cbwdVar;
                ccepVar2 = ccepVar;
                eprwVar2 = eprwVar;
                cchcVar2 = cchcVar;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        int i5 = cbxyVar2.a;
        enba enbaVar3 = cbxyVar2.i;
        ccep ccepVar3 = cbxyVar2.h;
        eprwVar2 = cbxyVar2.g;
        cchc cchcVar3 = cbxyVar2.f;
        cbwd cbwdVar3 = cbxyVar2.e;
        fctl.b(obj);
        ccepVar2 = ccepVar3;
        cchcVar2 = cchcVar3;
        enbaVar2 = enbaVar3;
        cbwdVar2 = cbwdVar3;
        i2 = i5;
        fcyh fcyhVarA = eicg.a(this.i);
        cbxx cbxxVar = new cbxx(null, this, cbwdVar2, cchcVar2, eprwVar2, ccepVar2, i2, enbaVar2);
        cbxyVar2.e = null;
        cbxyVar2.f = null;
        cbxyVar2.g = null;
        cbxyVar2.h = null;
        cbxyVar2.i = null;
        cbxyVar2.d = 2;
        Object objA = fdin.a(fcyhVarA, cbxxVar, cbxyVar2);
        return objA == obj2 ? obj2 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(cbwd cbwdVar, cchc cchcVar, eprw eprwVar, int i, enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbya cbyaVar;
        int i2;
        cchc cchcVar2;
        enba enbaVar2;
        cbwd cbwdVar2;
        eprw eprwVar2;
        if (fcxyVar instanceof cbya) {
            cbyaVar = (cbya) fcxyVar;
            int i3 = cbyaVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cbyaVar.d = i3 - Integer.MIN_VALUE;
            } else {
                cbyaVar = new cbya(this, fcxyVar);
            }
        }
        cbya cbyaVar2 = cbyaVar;
        Object obj = cbyaVar2.b;
        Object obj2 = fcyl.a;
        int i4 = cbyaVar2.d;
        if (i4 == 0) {
            fctl.b(obj);
            cbyaVar2.e = cbwdVar;
            cbyaVar2.f = cchcVar;
            cbyaVar2.g = eprwVar;
            cbyaVar2.h = enbaVar;
            i2 = i;
            cbyaVar2.a = i2;
            cbyaVar2.d = 1;
            Object objW = w(cbyaVar2);
            if (objW != obj2) {
                cchcVar2 = cchcVar;
                obj = objW;
                enbaVar2 = enbaVar;
                cbwdVar2 = cbwdVar;
                eprwVar2 = eprwVar;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        int i5 = cbyaVar2.a;
        enba enbaVar3 = cbyaVar2.h;
        eprw eprwVar3 = cbyaVar2.g;
        cchc cchcVar3 = cbyaVar2.f;
        cbwd cbwdVar3 = cbyaVar2.e;
        fctl.b(obj);
        eprwVar2 = eprwVar3;
        cchcVar2 = cchcVar3;
        enbaVar2 = enbaVar3;
        cbwdVar2 = cbwdVar3;
        i2 = i5;
        fcyh fcyhVarA = eicg.a(this.i);
        cbxz cbxzVar = new cbxz(null, this, cbwdVar2, cchcVar2, eprwVar2, i2, enbaVar2);
        cbyaVar2.e = null;
        cbyaVar2.f = null;
        cbyaVar2.g = null;
        cbyaVar2.h = null;
        cbyaVar2.d = 2;
        Object objA = fdin.a(fcyhVarA, cbxzVar, cbyaVar2);
        return objA == obj2 ? obj2 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(fcxy fcxyVar) throws Throwable {
        cbyc cbycVar;
        if (fcxyVar instanceof cbyc) {
            cbycVar = (cbyc) fcxyVar;
            int i = cbycVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbycVar.c = i - Integer.MIN_VALUE;
            } else {
                cbycVar = new cbyc(this, fcxyVar);
            }
        }
        Object objA = cbycVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbycVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.i);
            cbyb cbybVar = new cbyb(null, this);
            cbycVar.c = 1;
            objA = fdin.a(fcyhVarA, cbybVar, cbycVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (defpackage.fdin.a(r7, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbum
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(enba enbaVar, fcxy fcxyVar) throws Throwable {
        cbyf cbyfVar;
        if (fcxyVar instanceof cbyf) {
            cbyfVar = (cbyf) fcxyVar;
            int i = cbyfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbyfVar.c = i - Integer.MIN_VALUE;
            } else {
                cbyfVar = new cbyf(this, fcxyVar);
            }
        }
        Object objW = cbyfVar.a;
        Object obj = fcyl.a;
        int i2 = cbyfVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cbyfVar.d = enbaVar;
            cbyfVar.c = 1;
            objW = w(cbyfVar);
            if (objW != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objW);
            return fctx.a;
        }
        enbaVar = cbyfVar.d;
        fctl.b(objW);
        fcyh fcyhVarA = eicg.a(this.i);
        cbye cbyeVar = new cbye(null, this, enbaVar);
        cbyfVar.d = null;
        cbyfVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbum
    public final byte[] u(epws epwsVar) throws Throwable {
        Object objA;
        this.j.b();
        eqbi eqbiVar = eqbh.a;
        byte[] byteArray = epwsVar.toByteArray();
        byte[] bArrCopyOf = Arrays.copyOf(byteArray, byteArray.length);
        bArrCopyOf.getClass();
        fcti fctiVarC = epzk.c(bArrCopyOf);
        Memory memory = (Memory) fctiVarC.a;
        epzp epzpVarZinnia_TlsStructConverter_convert_to_serialized_tls = eqbh.a.Zinnia_TlsStructConverter_convert_to_serialized_tls((eqau) fctiVarC.b);
        if (epzpVarZinnia_TlsStructConverter_convert_to_serialized_tls.isOk == 1) {
            eqam eqamVar = new eqam(epzpVarZinnia_TlsStructConverter_convert_to_serialized_tls.union.ok);
            eqamVar.a();
            objA = eqamVar;
            if (memory != null) {
                memory.close();
                objA = eqamVar;
            }
        } else {
            eqbs eqbsVar = new eqbs(epzpVarZinnia_TlsStructConverter_convert_to_serialized_tls.union.err);
            eqbsVar.b();
            if (memory != null) {
                memory.close();
            }
            objA = fctl.a(eqbsVar);
        }
        fctl.b(objA);
        byte[] bArrB = ((eqam) objA).b();
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrB, bArrB.length);
        bArrCopyOf2.getClass();
        return bArrCopyOf2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6 A[PHI: r4 r9
      0x00e6: PHI (r4v10 ccio) = (r4v9 ccio), (r4v5 ccio), (r4v32 ccio) binds: [B:28:0x00e4, B:26:0x00b2, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r9v4 ccil) = (r9v3 ccil), (r9v3 ccil), (r9v12 ccil) binds: [B:28:0x00e4, B:26:0x00b2, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x049e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(fcxy fcxyVar) throws Throwable {
        cbwv cbwvVar;
        ccil ccilVar;
        ccio ccioVarA;
        evqs evqsVarX;
        ccnl ccnlVar;
        Collection collection;
        epwn epwnVar;
        Path path;
        ccom ccomVar;
        cccq cccqVar;
        Collection collectionAh;
        Collection collection2;
        String str;
        String str2;
        ccnl ccnlVar2;
        String str3;
        epwn epwnVar2;
        epzp epzpVarZinnia_FfiClient_create_client;
        Object objA;
        if (fcxyVar instanceof cbwv) {
            cbwvVar = (cbwv) fcxyVar;
            int i = cbwvVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbwvVar.h = i - Integer.MIN_VALUE;
            } else {
                cbwvVar = new cbwv(this, fcxyVar);
            }
        }
        Object obj = cbwvVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = cbwvVar.h;
        if (i2 == 0) {
            fctl.b(obj);
            this.j.b();
            ccil ccilVarA = this.d.a(this.a.b(), cbwr.b(this.b));
            cbwvVar.a = ccilVarA;
            cbwvVar.h = 1;
            Object objD = ccilVarA.d(cbwvVar);
            if (objD != fcylVar) {
                ccilVar = ccilVarA;
                obj = objD;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ccioVarA = (ccio) cbwvVar.b;
                ccilVar = (ccil) cbwvVar.a;
                fctl.b(obj);
                if (!((arny) this.n.b()).a() && ccioVarA.a()) {
                    throw new cbws();
                }
                if (!ccioVarA.a()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                epvr epvrVar = this.b;
                if (epvrVar == epvr.CIPHER_SUITE_P256_AES128) {
                    byte[] bArrI = ccioVarA.a.I();
                    bArrI.getClass();
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArrI));
                    ECPublicKey eCPublicKey = publicKeyGeneratePublic instanceof ECPublicKey ? (ECPublicKey) publicKeyGeneratePublic : null;
                    if (!(eCPublicKey instanceof ECPublicKey)) {
                        throw new IllegalArgumentException("Not an ECPublicKey");
                    }
                    eCPublicKey.getClass();
                    ECPoint w = eCPublicKey.getW();
                    w.getClass();
                    byte[] byteArray = w.getAffineX().toByteArray();
                    byteArray.getClass();
                    byte[] byteArray2 = w.getAffineY().toByteArray();
                    byteArray2.getClass();
                    byte[] bArrA = cbwg.a(byteArray);
                    byte[] bArrA2 = cbwg.a(byteArray2);
                    byte[] bArr = new byte[65];
                    bArr[0] = 4;
                    System.arraycopy(bArrA, 0, bArr, 1, 32);
                    System.arraycopy(bArrA2, 0, bArr, 33, 32);
                    evqsVarX = evqs.x(bArr);
                } else {
                    evqsVarX = ccioVarA.a;
                }
                epwm epwmVar = (epwm) epwn.a.createBuilder();
                epwmVar.getClass();
                epwmVar.copyOnWrite();
                epwn epwnVar3 = (epwn) epwmVar.instance;
                epwnVar3.c = epvrVar.a();
                epwnVar3.b |= 1;
                epwmVar.copyOnWrite();
                epwn epwnVar4 = (epwn) epwmVar.instance;
                epwnVar4.b |= 2;
                epwnVar4.d = evqsVarX;
                evqs evqsVar = ccioVarA.b;
                epwmVar.copyOnWrite();
                epwn epwnVar5 = (epwn) epwmVar.instance;
                epwnVar5.b |= 4;
                epwnVar5.e = evqsVar;
                evsn evsnVarBuild = epwmVar.build();
                evsnVarBuild.getClass();
                ahmy ahmyVar = this.s;
                ccpl ccplVar = this.a;
                epwn epwnVar6 = (epwn) evsnVarBuild;
                ahnh ahnhVar = ahmyVar.a.a.a;
                ccnlVar = new ccnl(new ccnm(new ccny(ahnhVar.ug, ahnhVar.qq, ahnhVar.ui), ccplVar.b()));
                ccom ccomVar2 = new ccom(new ccoq(ccplVar.b()));
                String lowerCase = eldz.h.j(epwnVar6.d.I()).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Path path2 = FileRetargetClass.toPath(this.h.getDatabasePath(lowerCase.concat("-zinnia.db")));
                path2.getClass();
                collection = fcvo.a;
                cbwvVar.a = epwnVar6;
                cbwvVar.b = ccnlVar;
                cbwvVar.c = ccomVar2;
                cbwvVar.d = path2;
                cbwvVar.e = collection;
                cbwvVar.h = 3;
                Object objA2 = ccilVar.a(cbwvVar);
                if (objA2 != fcylVar) {
                    epwnVar = epwnVar6;
                    obj = objA2;
                    path = path2;
                    ccomVar = ccomVar2;
                    cccqVar = (cccq) obj;
                    if (cccqVar == null) {
                    }
                    eqbz eqbzVar = eqca.a;
                    String string = path.toString();
                    if (this.k) {
                    }
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                epwnVar2 = cbwvVar.i;
                str3 = (String) cbwvVar.e;
                collection2 = (List) cbwvVar.c;
                ccomVar = (ccom) cbwvVar.b;
                ccnlVar2 = (ccnl) cbwvVar.a;
                fctl.b(obj);
                str = (String) obj;
                String str4 = str3;
                ccnlVar = ccnlVar2;
                str2 = str4;
                epwnVar = epwnVar2;
                Object objB = this.l.b();
                objB.getClass();
                epzh epzhVar = (epzh) objB;
                Object objB2 = this.o.b();
                objB2.getClass();
                ccol ccolVar = new ccol((ccoc) objB2);
                ccos ccosVar = this.m;
                str2.getClass();
                epwnVar.getClass();
                str.getClass();
                collection2.getClass();
                ccnlVar.getClass();
                ccomVar.getClass();
                eprm eprmVar = (eprm) eprn.a.createBuilder();
                eprmVar.copyOnWrite();
                eprn eprnVar = (eprn) eprmVar.instance;
                eprnVar.b |= 1;
                eprnVar.c = str2;
                eprmVar.copyOnWrite();
                eprn eprnVar2 = (eprn) eprmVar.instance;
                eprnVar2.d = epwnVar;
                eprnVar2.b = 2 | eprnVar2.b;
                if (str.length() != 0) {
                    eprmVar.copyOnWrite();
                    eprn eprnVar3 = (eprn) eprmVar.instance;
                    evtg evtgVar = eprnVar3.e;
                    if (!evtgVar.c()) {
                        eprnVar3.e = evsn.mutableCopy(evtgVar);
                    }
                    evpz.addAll(collection2, eprnVar3.e);
                } else {
                    evqs evqsVarA = evqs.A(str);
                    eprmVar.copyOnWrite();
                    eprn eprnVar4 = (eprn) eprmVar.instance;
                    eprnVar4.b |= 4;
                    eprnVar4.f = evqsVarA;
                }
                evsn evsnVarBuild2 = eprmVar.build();
                evsnVarBuild2.getClass();
                epzd epzdVar = epzc.a;
                byte[] byteArray3 = ((eprn) evsnVarBuild2).toByteArray();
                byte[] bArrCopyOf = Arrays.copyOf(byteArray3, byteArray3.length);
                bArrCopyOf.getClass();
                fcti fctiVarC = epzk.c(bArrCopyOf);
                Memory memory = (Memory) fctiVarC.a;
                eqau eqauVar = (eqau) fctiVarC.b;
                epzd epzdVar2 = epzc.a;
                int i3 = epxy.b;
                epxt epxtVar = new epxt();
                epxtVar.run_delete_callback = new epxu(epzhVar);
                epxtVar.run_deleteExpired_callback = new epxv(epzhVar);
                epxtVar.run_insert_callback = new epxx(epzhVar);
                epxtVar.run_get_callback = new epxw(epzhVar);
                epxz epxzVar = new epxz();
                epxzVar.vtable = epxtVar;
                epxy epxyVar = new epxy(epxzVar);
                epxz epxzVar2 = epxyVar.a;
                epwx epwxVar = epww.a;
                epxzVar2.data_ = epwv.a(epxyVar);
                int i4 = epxn.b;
                epxf epxfVar = new epxf();
                epxfVar.run_state_callback = new epxl(ccnlVar);
                epxfVar.run_epoch_callback = new epxj(ccnlVar);
                epxfVar.run_write_callback = new epxm(ccnlVar);
                epxfVar.run_maxEpochId_callback = new epxk(ccnlVar);
                epxfVar.run_deleteExpired_callback = new epxh(ccnlVar);
                epxfVar.run_deleteGroup_callback = new epxi(ccnlVar);
                epxfVar.run_addEmptyEpochRecord_callback = new epxg(ccnlVar);
                epxo epxoVar = new epxo();
                epxoVar.vtable = epxfVar;
                epxn epxnVar = new epxn(epxoVar);
                epxo epxoVar2 = epxnVar.a;
                epxoVar2.data_ = epwv.a(epxnVar);
                int i5 = epyx.b;
                epyt epytVar = new epyt();
                epytVar.run_state_callback = new epyv(ccomVar);
                epytVar.run_write_callback = new epyw(ccomVar);
                epytVar.run_delete_callback = new epyu(ccomVar);
                epyy epyyVar = new epyy();
                epyyVar.vtable = epytVar;
                epyx epyxVar = new epyx(epyyVar);
                epyy epyyVar2 = epyxVar.a;
                epyyVar2.data_ = epwv.a(epyxVar);
                int i6 = epyj.b;
                epye epyeVar = new epye();
                epyeVar.run_getMessageContent_callback = new epyg(ccolVar);
                epyeVar.run_getMessageDeliveryStatusAsImdn_callback = new epyh(ccolVar);
                epyeVar.run_getMessageEpoch_callback = new epyi(ccolVar);
                epyeVar.run_generateMessageId_callback = new epyf(ccolVar);
                epyk epykVar = new epyk();
                epykVar.vtable = epyeVar;
                epyj epyjVar = new epyj(epykVar);
                epyk epykVar2 = epyjVar.a;
                epykVar2.data_ = epwv.a(epyjVar);
                int i7 = epyo.b;
                epym epymVar = new epym();
                epymVar.run_getCurrentTimeMs_callback = new epyn(ccosVar);
                epyp epypVar = new epyp();
                epypVar.vtable = epymVar;
                epyo epyoVar = new epyo(epypVar);
                epyp epypVar2 = epyoVar.a;
                epypVar2.data_ = epwv.a(epyoVar);
                epzpVarZinnia_FfiClient_create_client = epzdVar2.Zinnia_FfiClient_create_client(eqauVar, epxzVar2, epxoVar2, epyyVar2, epykVar2, epypVar2);
                if (epzpVarZinnia_FfiClient_create_client.isOk != 1) {
                    epzc epzcVar = new epzc(epzpVarZinnia_FfiClient_create_client.union.ok);
                    epzcVar.c = true;
                    objA = epzcVar;
                    if (memory != null) {
                        memory.close();
                        objA = epzcVar;
                    }
                } else {
                    eqbs eqbsVar = new eqbs(epzpVarZinnia_FfiClient_create_client.union.err);
                    eqbsVar.b();
                    if (memory != null) {
                        memory.close();
                    }
                    objA = fctl.a(eqbsVar);
                }
                fctl.b(objA);
                return new eqca((epzc) objA);
            }
            Collection collection3 = (List) cbwvVar.e;
            path = (Path) cbwvVar.d;
            ccomVar = (ccom) cbwvVar.c;
            ccnl ccnlVar3 = (ccnl) cbwvVar.b;
            epwnVar = (epwn) cbwvVar.a;
            fctl.b(obj);
            collection = collection3;
            ccnlVar = ccnlVar3;
            cccqVar = (cccq) obj;
            if (cccqVar == null) {
                ccco cccoVar = cccqVar.c;
                if (cccoVar == null) {
                    cccoVar = ccco.a;
                }
                List listB = fcva.b(cccoVar.c);
                evtg evtgVar2 = cccqVar.d;
                evtgVar2.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(evtgVar2, 10));
                Iterator<E> it = evtgVar2.iterator();
                while (it.hasNext()) {
                    evqs evqsVar2 = ((ccco) it.next()).c;
                    evqsVar2.getClass();
                    arrayList.add(evqsVar2);
                }
                collectionAh = fcva.ah(listB, arrayList);
            } else {
                collectionAh = collection;
            }
            eqbz eqbzVar2 = eqca.a;
            String string2 = path.toString();
            if (this.k) {
                collection2 = collectionAh;
                str = "";
                str2 = string2;
                Object objB3 = this.l.b();
                objB3.getClass();
                epzh epzhVar2 = (epzh) objB3;
                Object objB22 = this.o.b();
                objB22.getClass();
                ccol ccolVar2 = new ccol((ccoc) objB22);
                ccos ccosVar2 = this.m;
                str2.getClass();
                epwnVar.getClass();
                str.getClass();
                collection2.getClass();
                ccnlVar.getClass();
                ccomVar.getClass();
                eprm eprmVar2 = (eprm) eprn.a.createBuilder();
                eprmVar2.copyOnWrite();
                eprn eprnVar5 = (eprn) eprmVar2.instance;
                eprnVar5.b |= 1;
                eprnVar5.c = str2;
                eprmVar2.copyOnWrite();
                eprn eprnVar22 = (eprn) eprmVar2.instance;
                eprnVar22.d = epwnVar;
                eprnVar22.b = 2 | eprnVar22.b;
                if (str.length() != 0) {
                }
                evsn evsnVarBuild22 = eprmVar2.build();
                evsnVarBuild22.getClass();
                epzd epzdVar3 = epzc.a;
                byte[] byteArray32 = ((eprn) evsnVarBuild22).toByteArray();
                byte[] bArrCopyOf2 = Arrays.copyOf(byteArray32, byteArray32.length);
                bArrCopyOf2.getClass();
                fcti fctiVarC2 = epzk.c(bArrCopyOf2);
                Memory memory2 = (Memory) fctiVarC2.a;
                eqau eqauVar2 = (eqau) fctiVarC2.b;
                epzd epzdVar22 = epzc.a;
                int i32 = epxy.b;
                epxt epxtVar2 = new epxt();
                epxtVar2.run_delete_callback = new epxu(epzhVar2);
                epxtVar2.run_deleteExpired_callback = new epxv(epzhVar2);
                epxtVar2.run_insert_callback = new epxx(epzhVar2);
                epxtVar2.run_get_callback = new epxw(epzhVar2);
                epxz epxzVar3 = new epxz();
                epxzVar3.vtable = epxtVar2;
                epxy epxyVar2 = new epxy(epxzVar3);
                epxz epxzVar22 = epxyVar2.a;
                epwx epwxVar2 = epww.a;
                epxzVar22.data_ = epwv.a(epxyVar2);
                int i42 = epxn.b;
                epxf epxfVar2 = new epxf();
                epxfVar2.run_state_callback = new epxl(ccnlVar);
                epxfVar2.run_epoch_callback = new epxj(ccnlVar);
                epxfVar2.run_write_callback = new epxm(ccnlVar);
                epxfVar2.run_maxEpochId_callback = new epxk(ccnlVar);
                epxfVar2.run_deleteExpired_callback = new epxh(ccnlVar);
                epxfVar2.run_deleteGroup_callback = new epxi(ccnlVar);
                epxfVar2.run_addEmptyEpochRecord_callback = new epxg(ccnlVar);
                epxo epxoVar3 = new epxo();
                epxoVar3.vtable = epxfVar2;
                epxn epxnVar2 = new epxn(epxoVar3);
                epxo epxoVar22 = epxnVar2.a;
                epxoVar22.data_ = epwv.a(epxnVar2);
                int i52 = epyx.b;
                epyt epytVar2 = new epyt();
                epytVar2.run_state_callback = new epyv(ccomVar);
                epytVar2.run_write_callback = new epyw(ccomVar);
                epytVar2.run_delete_callback = new epyu(ccomVar);
                epyy epyyVar3 = new epyy();
                epyyVar3.vtable = epytVar2;
                epyx epyxVar2 = new epyx(epyyVar3);
                epyy epyyVar22 = epyxVar2.a;
                epyyVar22.data_ = epwv.a(epyxVar2);
                int i62 = epyj.b;
                epye epyeVar2 = new epye();
                epyeVar2.run_getMessageContent_callback = new epyg(ccolVar2);
                epyeVar2.run_getMessageDeliveryStatusAsImdn_callback = new epyh(ccolVar2);
                epyeVar2.run_getMessageEpoch_callback = new epyi(ccolVar2);
                epyeVar2.run_generateMessageId_callback = new epyf(ccolVar2);
                epyk epykVar3 = new epyk();
                epykVar3.vtable = epyeVar2;
                epyj epyjVar2 = new epyj(epykVar3);
                epyk epykVar22 = epyjVar2.a;
                epykVar22.data_ = epwv.a(epyjVar2);
                int i72 = epyo.b;
                epym epymVar2 = new epym();
                epymVar2.run_getCurrentTimeMs_callback = new epyn(ccosVar2);
                epyp epypVar3 = new epyp();
                epypVar3.vtable = epymVar2;
                epyo epyoVar2 = new epyo(epypVar3);
                epyp epypVar22 = epyoVar2.a;
                epypVar22.data_ = epwv.a(epyoVar2);
                epzpVarZinnia_FfiClient_create_client = epzdVar22.Zinnia_FfiClient_create_client(eqauVar2, epxzVar22, epxoVar22, epyyVar22, epykVar22, epypVar22);
                if (epzpVarZinnia_FfiClient_create_client.isOk != 1) {
                }
                fctl.b(objA);
                return new eqca((epzc) objA);
            }
            ccpl ccplVar2 = this.a;
            cbwvVar.a = ccnlVar;
            cbwvVar.b = ccomVar;
            cbwvVar.c = collectionAh;
            cbwvVar.d = eqbzVar2;
            cbwvVar.e = string2;
            cbwvVar.i = epwnVar;
            cbwvVar.h = 4;
            Object objC = ccplVar2.c();
            if (objC != fcylVar) {
                collection2 = collectionAh;
                obj = objC;
                ccnlVar2 = ccnlVar;
                str3 = string2;
                epwnVar2 = epwnVar;
                str = (String) obj;
                String str42 = str3;
                ccnlVar = ccnlVar2;
                str2 = str42;
                epwnVar = epwnVar2;
                Object objB32 = this.l.b();
                objB32.getClass();
                epzh epzhVar22 = (epzh) objB32;
                Object objB222 = this.o.b();
                objB222.getClass();
                ccol ccolVar22 = new ccol((ccoc) objB222);
                ccos ccosVar22 = this.m;
                str2.getClass();
                epwnVar.getClass();
                str.getClass();
                collection2.getClass();
                ccnlVar.getClass();
                ccomVar.getClass();
                eprm eprmVar22 = (eprm) eprn.a.createBuilder();
                eprmVar22.copyOnWrite();
                eprn eprnVar52 = (eprn) eprmVar22.instance;
                eprnVar52.b |= 1;
                eprnVar52.c = str2;
                eprmVar22.copyOnWrite();
                eprn eprnVar222 = (eprn) eprmVar22.instance;
                eprnVar222.d = epwnVar;
                eprnVar222.b = 2 | eprnVar222.b;
                if (str.length() != 0) {
                }
                evsn evsnVarBuild222 = eprmVar22.build();
                evsnVarBuild222.getClass();
                epzd epzdVar32 = epzc.a;
                byte[] byteArray322 = ((eprn) evsnVarBuild222).toByteArray();
                byte[] bArrCopyOf22 = Arrays.copyOf(byteArray322, byteArray322.length);
                bArrCopyOf22.getClass();
                fcti fctiVarC22 = epzk.c(bArrCopyOf22);
                Memory memory22 = (Memory) fctiVarC22.a;
                eqau eqauVar22 = (eqau) fctiVarC22.b;
                epzd epzdVar222 = epzc.a;
                int i322 = epxy.b;
                epxt epxtVar22 = new epxt();
                epxtVar22.run_delete_callback = new epxu(epzhVar22);
                epxtVar22.run_deleteExpired_callback = new epxv(epzhVar22);
                epxtVar22.run_insert_callback = new epxx(epzhVar22);
                epxtVar22.run_get_callback = new epxw(epzhVar22);
                epxz epxzVar32 = new epxz();
                epxzVar32.vtable = epxtVar22;
                epxy epxyVar22 = new epxy(epxzVar32);
                epxz epxzVar222 = epxyVar22.a;
                epwx epwxVar22 = epww.a;
                epxzVar222.data_ = epwv.a(epxyVar22);
                int i422 = epxn.b;
                epxf epxfVar22 = new epxf();
                epxfVar22.run_state_callback = new epxl(ccnlVar);
                epxfVar22.run_epoch_callback = new epxj(ccnlVar);
                epxfVar22.run_write_callback = new epxm(ccnlVar);
                epxfVar22.run_maxEpochId_callback = new epxk(ccnlVar);
                epxfVar22.run_deleteExpired_callback = new epxh(ccnlVar);
                epxfVar22.run_deleteGroup_callback = new epxi(ccnlVar);
                epxfVar22.run_addEmptyEpochRecord_callback = new epxg(ccnlVar);
                epxo epxoVar32 = new epxo();
                epxoVar32.vtable = epxfVar22;
                epxn epxnVar22 = new epxn(epxoVar32);
                epxo epxoVar222 = epxnVar22.a;
                epxoVar222.data_ = epwv.a(epxnVar22);
                int i522 = epyx.b;
                epyt epytVar22 = new epyt();
                epytVar22.run_state_callback = new epyv(ccomVar);
                epytVar22.run_write_callback = new epyw(ccomVar);
                epytVar22.run_delete_callback = new epyu(ccomVar);
                epyy epyyVar32 = new epyy();
                epyyVar32.vtable = epytVar22;
                epyx epyxVar22 = new epyx(epyyVar32);
                epyy epyyVar222 = epyxVar22.a;
                epyyVar222.data_ = epwv.a(epyxVar22);
                int i622 = epyj.b;
                epye epyeVar22 = new epye();
                epyeVar22.run_getMessageContent_callback = new epyg(ccolVar22);
                epyeVar22.run_getMessageDeliveryStatusAsImdn_callback = new epyh(ccolVar22);
                epyeVar22.run_getMessageEpoch_callback = new epyi(ccolVar22);
                epyeVar22.run_generateMessageId_callback = new epyf(ccolVar22);
                epyk epykVar32 = new epyk();
                epykVar32.vtable = epyeVar22;
                epyj epyjVar22 = new epyj(epykVar32);
                epyk epykVar222 = epyjVar22.a;
                epykVar222.data_ = epwv.a(epyjVar22);
                int i722 = epyo.b;
                epym epymVar22 = new epym();
                epymVar22.run_getCurrentTimeMs_callback = new epyn(ccosVar22);
                epyp epypVar32 = new epyp();
                epypVar32.vtable = epymVar22;
                epyo epyoVar22 = new epyo(epypVar32);
                epyp epypVar222 = epyoVar22.a;
                epypVar222.data_ = epwv.a(epyoVar22);
                epzpVarZinnia_FfiClient_create_client = epzdVar222.Zinnia_FfiClient_create_client(eqauVar22, epxzVar222, epxoVar222, epyyVar222, epykVar222, epypVar222);
                if (epzpVarZinnia_FfiClient_create_client.isOk != 1) {
                }
                fctl.b(objA);
                return new eqca((epzc) objA);
            }
            return fcylVar;
        }
        ccil ccilVar2 = (ccil) cbwvVar.a;
        fctl.b(obj);
        ccilVar = ccilVar2;
        ccioVarA = (ccio) obj;
        if (ccioVarA == null || ccioVarA.a()) {
            ekrw ekrwVarH = f.h();
            ekrwVarH.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/client/ZinniaMlsClient", "createClient", 638, "ZinniaMlsClient.kt")).q("The device signature key pair does not exist. Generating a new pair.");
            ccioVarA = cbwr.a(this.b);
            cbwvVar.a = ccilVar;
            cbwvVar.b = ccioVarA;
            cbwvVar.h = 2;
            if (ccilVar.g(ccioVarA, cbwvVar) != fcylVar) {
                if (!((arny) this.n.b()).a()) {
                }
                if (!ccioVarA.a()) {
                }
            }
            return fcylVar;
        }
        Object objB322 = this.l.b();
        objB322.getClass();
        epzh epzhVar222 = (epzh) objB322;
        Object objB2222 = this.o.b();
        objB2222.getClass();
        ccol ccolVar222 = new ccol((ccoc) objB2222);
        ccos ccosVar222 = this.m;
        str2.getClass();
        epwnVar.getClass();
        str.getClass();
        collection2.getClass();
        ccnlVar.getClass();
        ccomVar.getClass();
        eprm eprmVar222 = (eprm) eprn.a.createBuilder();
        eprmVar222.copyOnWrite();
        eprn eprnVar522 = (eprn) eprmVar222.instance;
        eprnVar522.b |= 1;
        eprnVar522.c = str2;
        eprmVar222.copyOnWrite();
        eprn eprnVar2222 = (eprn) eprmVar222.instance;
        eprnVar2222.d = epwnVar;
        eprnVar2222.b = 2 | eprnVar2222.b;
        if (str.length() != 0) {
        }
        evsn evsnVarBuild2222 = eprmVar222.build();
        evsnVarBuild2222.getClass();
        epzd epzdVar322 = epzc.a;
        byte[] byteArray3222 = ((eprn) evsnVarBuild2222).toByteArray();
        byte[] bArrCopyOf222 = Arrays.copyOf(byteArray3222, byteArray3222.length);
        bArrCopyOf222.getClass();
        fcti fctiVarC222 = epzk.c(bArrCopyOf222);
        Memory memory222 = (Memory) fctiVarC222.a;
        eqau eqauVar222 = (eqau) fctiVarC222.b;
        epzd epzdVar2222 = epzc.a;
        int i3222 = epxy.b;
        epxt epxtVar222 = new epxt();
        epxtVar222.run_delete_callback = new epxu(epzhVar222);
        epxtVar222.run_deleteExpired_callback = new epxv(epzhVar222);
        epxtVar222.run_insert_callback = new epxx(epzhVar222);
        epxtVar222.run_get_callback = new epxw(epzhVar222);
        epxz epxzVar322 = new epxz();
        epxzVar322.vtable = epxtVar222;
        epxy epxyVar222 = new epxy(epxzVar322);
        epxz epxzVar2222 = epxyVar222.a;
        epwx epwxVar222 = epww.a;
        epxzVar2222.data_ = epwv.a(epxyVar222);
        int i4222 = epxn.b;
        epxf epxfVar222 = new epxf();
        epxfVar222.run_state_callback = new epxl(ccnlVar);
        epxfVar222.run_epoch_callback = new epxj(ccnlVar);
        epxfVar222.run_write_callback = new epxm(ccnlVar);
        epxfVar222.run_maxEpochId_callback = new epxk(ccnlVar);
        epxfVar222.run_deleteExpired_callback = new epxh(ccnlVar);
        epxfVar222.run_deleteGroup_callback = new epxi(ccnlVar);
        epxfVar222.run_addEmptyEpochRecord_callback = new epxg(ccnlVar);
        epxo epxoVar322 = new epxo();
        epxoVar322.vtable = epxfVar222;
        epxn epxnVar222 = new epxn(epxoVar322);
        epxo epxoVar2222 = epxnVar222.a;
        epxoVar2222.data_ = epwv.a(epxnVar222);
        int i5222 = epyx.b;
        epyt epytVar222 = new epyt();
        epytVar222.run_state_callback = new epyv(ccomVar);
        epytVar222.run_write_callback = new epyw(ccomVar);
        epytVar222.run_delete_callback = new epyu(ccomVar);
        epyy epyyVar322 = new epyy();
        epyyVar322.vtable = epytVar222;
        epyx epyxVar222 = new epyx(epyyVar322);
        epyy epyyVar2222 = epyxVar222.a;
        epyyVar2222.data_ = epwv.a(epyxVar222);
        int i6222 = epyj.b;
        epye epyeVar222 = new epye();
        epyeVar222.run_getMessageContent_callback = new epyg(ccolVar222);
        epyeVar222.run_getMessageDeliveryStatusAsImdn_callback = new epyh(ccolVar222);
        epyeVar222.run_getMessageEpoch_callback = new epyi(ccolVar222);
        epyeVar222.run_generateMessageId_callback = new epyf(ccolVar222);
        epyk epykVar322 = new epyk();
        epykVar322.vtable = epyeVar222;
        epyj epyjVar222 = new epyj(epykVar322);
        epyk epykVar2222 = epyjVar222.a;
        epykVar2222.data_ = epwv.a(epyjVar222);
        int i7222 = epyo.b;
        epym epymVar222 = new epym();
        epymVar222.run_getCurrentTimeMs_callback = new epyn(ccosVar222);
        epyp epypVar322 = new epyp();
        epypVar322.vtable = epymVar222;
        epyo epyoVar222 = new epyo(epypVar322);
        epyp epypVar2222 = epyoVar222.a;
        epypVar2222.data_ = epwv.a(epyoVar222);
        epzpVarZinnia_FfiClient_create_client = epzdVar2222.Zinnia_FfiClient_create_client(eqauVar222, epxzVar2222, epxoVar2222, epyyVar2222, epykVar2222, epypVar2222);
        if (epzpVarZinnia_FfiClient_create_client.isOk != 1) {
        }
        fctl.b(objA);
        return new eqca((epzc) objA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(fcxy fcxyVar) throws Throwable {
        cbxl cbxlVar;
        feav feavVar;
        feav feavVar2;
        Throwable th;
        cbvk cbvkVar;
        if (fcxyVar instanceof cbxl) {
            cbxlVar = (cbxl) fcxyVar;
            int i = cbxlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbxlVar.c = i - Integer.MIN_VALUE;
            } else {
                cbxlVar = new cbxl(this, fcxyVar);
            }
        }
        Object obj = cbxlVar.a;
        Object obj2 = fcyl.a;
        int i2 = cbxlVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.r.b()) {
                    return this.c;
                }
                feavVar = g;
                cbxlVar.d = (feaz) feavVar;
                cbxlVar.c = 1;
                if (feavVar.b(cbxlVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = cbxlVar.d;
                try {
                    fctl.b(obj);
                    feav feavVar3 = feavVar2;
                    cbvkVar = (cbvk) obj;
                    feavVar = feavVar3;
                    feavVar.d();
                    return cbvkVar;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = cbxlVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            if (this.r.b()) {
                cbvkVar = this.c;
                feavVar.d();
                return cbvkVar;
            }
            cbxlVar.d = (feaz) feavVar;
            cbxlVar.c = 2;
            Object objY = y(cbxlVar);
            if (objY != obj2) {
                feavVar2 = feavVar;
                obj = objY;
                feav feavVar32 = feavVar2;
                cbvkVar = (cbvk) obj;
                feavVar = feavVar32;
                feavVar.d();
                return cbvkVar;
            }
            return obj2;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(fcxy fcxyVar) throws Throwable {
        cbyd cbydVar;
        feav feavVar;
        feav feavVar2;
        Throwable th;
        if (fcxyVar instanceof cbyd) {
            cbydVar = (cbyd) fcxyVar;
            int i = cbydVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbydVar.c = i - Integer.MIN_VALUE;
            } else {
                cbydVar = new cbyd(this, fcxyVar);
            }
        }
        Object obj = cbydVar.a;
        Object obj2 = fcyl.a;
        int i2 = cbydVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = g;
                cbydVar.d = (feaz) feavVar;
                cbydVar.c = 1;
                if (feavVar.b(cbydVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = cbydVar.d;
                try {
                    fctl.b(obj);
                    cbvk cbvkVar = (cbvk) obj;
                    feavVar2.d();
                    return cbvkVar;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = cbydVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            cbydVar.d = (feaz) feavVar;
            cbydVar.c = 2;
            Object objY = y(cbydVar);
            if (objY != obj2) {
                feavVar2 = feavVar;
                obj = objY;
                cbvk cbvkVar2 = (cbvk) obj;
                feavVar2.d();
                return cbvkVar2;
            }
            return obj2;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(fcxy fcxyVar) throws Throwable {
        cbyg cbygVar;
        ahjz ahjzVar;
        cbwm cbwmVar;
        ahko ahkoVar;
        cbyh cbyhVar;
        if (fcxyVar instanceof cbyg) {
            cbygVar = (cbyg) fcxyVar;
            int i = cbygVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbygVar.c = i - Integer.MIN_VALUE;
            } else {
                cbygVar = new cbyg(this, fcxyVar);
            }
        }
        Object obj = cbygVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbygVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cbwm cbwmVar2 = this.p;
            ahjzVar = this.u;
            ahko ahkoVar2 = this.t;
            cbygVar.d = this;
            cbygVar.e = cbwmVar2;
            cbygVar.f = ahjzVar;
            cbygVar.g = ahkoVar2;
            cbygVar.c = 1;
            Object objV = v(cbygVar);
            if (objV == fcylVar) {
                return fcylVar;
            }
            cbwmVar = cbwmVar2;
            obj = objV;
            ahkoVar = ahkoVar2;
            cbyhVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ahkoVar = cbygVar.g;
            ahjzVar = cbygVar.f;
            cbwmVar = cbygVar.e;
            cbyhVar = cbygVar.d;
            fctl.b(obj);
        }
        cbyhVar.q = new fdhz(new cbwa(new cbwn(cbwmVar.a, new cbuj((cbui) ahjzVar.a.a.nG.b(), new cbyx(ahkoVar.a.a.a.uc, (eqca) obj)))), fdia.a);
        cbwt cbwtVar = this.r;
        Object obj2 = this.q.a;
        obj2.getClass();
        cbwtVar.a.c((cbvk) obj2);
        return this.c;
    }
}
