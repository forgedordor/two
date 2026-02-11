package defpackage;

import android.net.Uri;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akho implements akhp {
    private final fdjx a;
    private final atol b;
    private final cifw c;
    private final asra d;
    private final atut e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akho(fdjx fdjxVar, atol atolVar, cifw cifwVar, asra asraVar, atut atutVar, ardl ardlVar, awnf awnfVar) {
        fdjxVar.getClass();
        atolVar.getClass();
        cifwVar.getClass();
        asraVar.getClass();
        ardlVar.getClass();
        awnfVar.getClass();
        this.a = fdjxVar;
        this.b = atolVar;
        this.c = cifwVar;
        this.d = asraVar;
        this.e = atutVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013d A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:13:0x0029, B:44:0x012d, B:46:0x013d, B:47:0x013f, B:51:0x0145, B:20:0x003b, B:37:0x0073, B:39:0x00a5, B:41:0x00b5, B:42:0x00cb, B:28:0x0058, B:32:0x0067, B:36:0x006f), top: B:56:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ajts ajtsVar, auib auibVar, String str, Uri uri, fcxy fcxyVar) throws Exception {
        akhn akhnVar;
        aubq aubqVarF;
        audu auduVarA;
        aubk aubkVarB;
        if (fcxyVar instanceof akhn) {
            akhnVar = (akhn) fcxyVar;
            int i = akhnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akhnVar.c = i - Integer.MIN_VALUE;
            } else {
                akhnVar = new akhn(this, fcxyVar);
            }
        }
        Object objA = akhnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akhnVar.c;
        boolean z = true;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                if (str == null && uri == null) {
                    throw new IllegalArgumentException("Either a new group name or icon must be provided");
                }
                aubqVarF = f(ajtsVar);
                asra asraVar = this.d;
                String strN = ajtsVar.N();
                String str2 = "";
                if (strN == null) {
                    strN = "";
                }
                String strM = ajtsVar.M();
                if (strM != null) {
                    str2 = strM;
                }
                auduVarA = asraVar.a(strN, str2);
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    auibVar = akhnVar.d;
                    fctl.b(objA);
                    aubl aublVar = (aubl) objA;
                    this.c.q(auibVar, aublVar, 3);
                    aubkVarB = aubk.b(aublVar.c);
                    if (aubkVarB == null) {
                        aubkVarB = aubk.UNKNOWN_STATUS;
                    }
                    if (aubkVarB == aubk.OK) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                auibVar = akhnVar.d;
                fctl.b(objA);
                auduVarA = ((awmp) objA).a();
                str = null;
                uri = null;
                aubqVarF = null;
            }
            atol atolVar = this.b;
            auio auioVar = (auio) auip.a.createBuilder();
            auioVar.getClass();
            auduVarA.getClass();
            auioVar.copyOnWrite();
            auip auipVar = (auip) auioVar.instance;
            auipVar.c = auduVarA;
            auipVar.b |= 1;
            aubqVarF.getClass();
            auioVar.copyOnWrite();
            auip auipVar2 = (auip) auioVar.instance;
            auipVar2.f = aubqVarF;
            auipVar2.b |= 8;
            if (str != null) {
                auioVar.copyOnWrite();
                auip auipVar3 = (auip) auioVar.instance;
                auipVar3.b |= 2;
                auipVar3.d = str;
            }
            if (uri != null) {
                String string = uri.toString();
                string.getClass();
                auioVar.copyOnWrite();
                auip auipVar4 = (auip) auioVar.instance;
                auipVar4.b |= 32;
                auipVar4.h = string;
            }
            auibVar.getClass();
            auioVar.copyOnWrite();
            auip auipVar5 = (auip) auioVar.instance;
            auipVar5.g = auibVar;
            auipVar5.b |= 16;
            auil auilVar = (auil) auim.a.createBuilder();
            auilVar.getClass();
            String str3 = auduVarA.c;
            str3.getClass();
            auilVar.copyOnWrite();
            auim auimVar = (auim) auilVar.instance;
            auimVar.b |= 2;
            auimVar.d = str3;
            auibVar.getClass();
            auilVar.copyOnWrite();
            auim auimVar2 = (auim) auilVar.instance;
            auimVar2.e = auibVar;
            auimVar2.b |= 4;
            auiq.b(auin.a(auilVar).toByteString(), auioVar);
            auip auipVarA = auiq.a(auioVar);
            akhnVar.d = auibVar;
            akhnVar.c = 2;
            objA = fdna.a(atolVar.b, new atok(atolVar, auipVarA, null), akhnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            aubl aublVar2 = (aubl) objA;
            this.c.q(auibVar, aublVar2, 3);
            aubkVarB = aubk.b(aublVar2.c);
            if (aubkVarB == null) {
            }
            if (aubkVarB == aubk.OK) {
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            cifw cifwVar = this.c;
            aubg aubgVar = (aubg) aubl.a.createBuilder();
            aubgVar.getClass();
            aubm.b(aubk.FAILED_PERMANENTLY, aubgVar);
            cifwVar.q(auibVar, aubm.a(aubgVar), 2);
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final aubq f(ajts ajtsVar) throws X {
        aoer aoerVarH = ajtsVar.h();
        if (aoerVarH == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Optional optionalO = aoerVarH.o();
        final fdap fdapVar = new fdap() { // from class: akhh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return ((alqm) obj).e();
            }
        };
        Object objOrElseThrow = optionalO.flatMap(new Function() { // from class: akhi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElseThrow(new Supplier() { // from class: akhj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new IllegalArgumentException("Active self identity required");
            }
        });
        objOrElseThrow.getClass();
        return (aubq) objOrElseThrow;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akhp
    public final eiju a(ajts ajtsVar, Uri uri) {
        ajtsVar.getClass();
        cifw cifwVar = this.c;
        auib auibVarA = cifwVar.a();
        cifw.v(cifwVar, 24, 0, null, auibVarA, null, null, 0, null, null, 502);
        return auvw.c(this.a, fcyi.a, fdjz.a, new akhk(this, ajtsVar, auibVarA, uri, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akhp
    public final eiju b(ajts ajtsVar, String str) {
        ajtsVar.getClass();
        str.getClass();
        cifw cifwVar = this.c;
        auib auibVarA = cifwVar.a();
        cifw.v(cifwVar, 22, 0, null, auibVarA, null, null, 0, null, null, 502);
        return auvw.c(this.a, fcyi.a, fdjz.a, new akhm(this, ajtsVar, auibVarA, str, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ajts ajtsVar, auib auibVar, Uri uri, fcxy fcxyVar) {
        akhl akhlVar;
        ajts ajtsVar2;
        auib auibVar2;
        if (fcxyVar instanceof akhl) {
            akhlVar = (akhl) fcxyVar;
            int i = akhlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akhlVar.d = i - Integer.MIN_VALUE;
            } else {
                akhlVar = new akhl(this, fcxyVar);
            }
        }
        akhl akhlVar2 = akhlVar;
        Object objA = akhlVar2.b;
        Object obj = fcyl.a;
        int i2 = akhlVar2.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (fdbq.f(uri, Uri.EMPTY)) {
                Uri uri2 = Uri.EMPTY;
                akhlVar2.d = 1;
                Object objE = e(ajtsVar, auibVar, null, uri2, akhlVar2);
                if (objE != obj) {
                    return objE;
                }
            } else {
                aubq aubqVarF = f(ajtsVar);
                atut atutVar = this.e;
                akhlVar2.a = ajtsVar;
                akhlVar2.e = auibVar;
                akhlVar2.d = 2;
                objA = atutVar.a(aubqVarF, uri, akhlVar2);
                if (objA != obj) {
                    ajtsVar2 = ajtsVar;
                    auibVar2 = auibVar;
                }
            }
        }
        if (i2 == 1) {
            fctl.b(objA);
            return objA;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        auib auibVar3 = akhlVar2.e;
        Object obj2 = akhlVar2.a;
        fctl.b(objA);
        auibVar2 = auibVar3;
        ajtsVar2 = obj2;
        atus atusVar = (atus) objA;
        if (atusVar instanceof atur) {
            Uri uri3 = ((atur) atusVar).a;
            akhlVar2.a = null;
            akhlVar2.e = null;
            akhlVar2.d = 3;
            Object objE2 = e(ajtsVar2, auibVar2, null, uri3, akhlVar2);
            return objE2 == obj ? obj : objE2;
        }
        if (!(atusVar instanceof atuq)) {
            throw new fctg();
        }
        cifw cifwVar = this.c;
        auibVar2.getClass();
        cifw.v(cifwVar, 26, 3, null, auibVar2, null, cifw.t(cifwVar, 2), 0, null, null, 468);
        return false;
    }
}
