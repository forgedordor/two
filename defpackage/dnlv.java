package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnlv implements dnky {
    public final ecjh a;
    public boolean b;
    public final Map c;
    public final Map d;
    private final fdjx e;
    private final dnkk f;
    private final dnkh g;
    private final fctc h;
    private fdlr i;
    private final CopyOnWriteArrayList j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnlv(final fcsu fcsuVar, ecjh ecjhVar, fdjx fdjxVar, dnkk dnkkVar, dnkh dnkhVar) {
        fcsuVar.getClass();
        ecjhVar.getClass();
        fdjxVar.getClass();
        dnkkVar.getClass();
        dnkhVar.getClass();
        this.a = ecjhVar;
        this.e = fdjxVar;
        this.f = dnkkVar;
        this.g = dnkhVar;
        this.h = fctd.a(new fdae() { // from class: dnlc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Object objB = fcsuVar.b();
                objB.getClass();
                Optional optional = (Optional) objB;
                return ((dnov) (optional.isPresent() ? optional.get() : new dnov(null, null, 255))).a;
            }
        });
        this.j = new CopyOnWriteArrayList();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dnlw k() {
        return (dnlw) this.h.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object l(fdap fdapVar, fcxy fcxyVar) {
        final dnlp dnlpVar = new dnlp(fdapVar);
        ListenableFuture listenableFutureB = this.a.b(new ejvr() { // from class: dnlt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final /* synthetic */ Object apply(Object obj) {
                return dnlpVar.invoke(obj);
            }
        }, eoqg.a);
        fdkf fdkfVarC = fdil.c(this.e, null, new dnln(listenableFutureB, null), 3);
        fdkfVarC.hK(new dnlo(listenableFutureB));
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((dnkx) it.next()).b();
        }
        Object objC = fdkfVarC.c(fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object m(dnmj dnmjVar, final dnjw dnjwVar, fcxy fcxyVar) {
        return i(dnmjVar, new fdap() { // from class: dnlf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnlh dnlhVar = (dnlh) obj;
                dnlhVar.getClass();
                return Boolean.valueOf(dnlhVar.a != dnjwVar);
            }
        }, new fdap() { // from class: dnlg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnlh dnlhVar = (dnlh) obj;
                dnlhVar.getClass();
                dnjw dnjwVar2 = dnjwVar;
                if (dnjwVar2 == dnjw.b) {
                    dnjwVar2 = null;
                }
                dnlhVar.a = dnjwVar2;
                return fctx.a;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object n(dnmj dnmjVar, final dnjw dnjwVar, final dnjz dnjzVar, fcxy fcxyVar) {
        return i(dnmjVar, new fdap() { // from class: dnld
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnlh dnlhVar = (dnlh) obj;
                dnlhVar.getClass();
                boolean z = true;
                if (dnlhVar.a == dnjwVar) {
                    if (dnlhVar.b == dnjzVar) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            }
        }, new fdap() { // from class: dnle
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnlh dnlhVar = (dnlh) obj;
                dnlhVar.getClass();
                dnjw dnjwVar2 = dnjwVar;
                if (dnjwVar2 == dnjw.b) {
                    dnjwVar2 = null;
                }
                dnlhVar.a = dnjwVar2;
                dnjz dnjzVar2 = dnjzVar;
                dnlhVar.b = dnjzVar2 != dnjz.b ? dnjzVar2 : null;
                return fctx.a;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object o(dnmj dnmjVar, final dnjz dnjzVar, fcxy fcxyVar) {
        return i(dnmjVar, new fdap() { // from class: dnkz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnlh dnlhVar = (dnlh) obj;
                dnlhVar.getClass();
                return Boolean.valueOf(dnlhVar.b != dnjzVar);
            }
        }, new fdap() { // from class: dnla
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnlh dnlhVar = (dnlh) obj;
                dnlhVar.getClass();
                dnjz dnjzVar2 = dnjzVar;
                if (dnjzVar2 == dnjz.b) {
                    dnjzVar2 = null;
                }
                dnlhVar.b = dnjzVar2;
                return fctx.a;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object p(dnkf dnkfVar, fcxy fcxyVar) {
        final CharSequence charSequenceA = dnkfVar.b().a();
        final CharSequence charSequenceA2 = dnkfVar.a();
        if (fdbq.f(charSequenceA2, charSequenceA) ? this.c.remove(charSequenceA) != null : !fdbq.f(this.c.put(charSequenceA, charSequenceA2), charSequenceA2)) {
            Object objL = l(new fdap() { // from class: dnlb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    dnne dnneVar = (dnne) obj;
                    dnneVar.getClass();
                    CharSequence charSequence = charSequenceA2;
                    String string = charSequenceA.toString();
                    String string2 = charSequence.toString();
                    string.getClass();
                    string2.getClass();
                    dnneVar.copyOnWrite();
                    dnnj dnnjVar = (dnnj) dnneVar.instance;
                    dnnj dnnjVar2 = dnnj.a;
                    evub evubVar = dnnjVar.b;
                    if (!evubVar.b) {
                        dnnjVar.b = evubVar.a();
                    }
                    dnnjVar.b.put(string, string2);
                    return fctx.a;
                }
            }, fcxyVar);
            if (objL == fcyl.a) {
                return objL;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e4, code lost:
    
        if (r10 != r1) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnky
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dnmj dnmjVar, fcxy fcxyVar) throws Throwable {
        dnll dnllVar;
        Object obj;
        Object obj2;
        String str;
        dnlh dnlhVar;
        Object objH;
        if (fcxyVar instanceof dnll) {
            dnllVar = (dnll) fcxyVar;
            int i = dnllVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnllVar.d = i - Integer.MIN_VALUE;
            } else {
                dnllVar = new dnll(this, fcxyVar);
            }
        }
        Object objG = dnllVar.b;
        Object obj3 = fcyl.a;
        int i2 = dnllVar.d;
        if (i2 == 0) {
            fctl.b(objG);
            dnllVar.a = dnmjVar;
            dnllVar.d = 1;
            obj = dnmjVar;
            if (f(dnllVar) != obj3) {
            }
            return obj3;
        }
        if (i2 == 1) {
            Object obj4 = dnllVar.a;
            fctl.b(objG);
            obj = obj4;
        } else {
            if (i2 == 2) {
                fctl.b(objG);
                return objG;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                return (dnkf) objG;
            }
            Object obj5 = dnllVar.a;
            fctl.b(objG);
            obj2 = obj5;
            str = (String) objG;
            if (str != null || (dnlhVar = (dnlh) this.d.get(str)) == null) {
                return null;
            }
            dnjw dnjwVar = dnlhVar.a;
            dnjz dnjzVar = dnlhVar.b;
            dnllVar.a = null;
            dnllVar.d = 4;
            if (obj2 instanceof dnmi) {
                if (dnjzVar != null) {
                    if (dnjzVar == dnjz.b) {
                        dnjzVar = null;
                    }
                    if (dnjzVar != null) {
                        objH = ((dnmi) obj2).b(dnjzVar);
                        objG = objH;
                    }
                }
                objG = null;
            } else if (obj2 instanceof dnmg) {
                if (dnjwVar != null) {
                    if (dnjwVar == dnjw.b) {
                        dnjwVar = null;
                    }
                    if (dnjwVar != null) {
                        objH = ((dnmg) obj2).b(dnjwVar);
                        objG = objH;
                    }
                }
                objG = null;
            } else if (obj2 instanceof dnme) {
                Object obj6 = obj2;
                obj6 = obj2;
                if (dnjzVar == null && dnjwVar == null) {
                    obj6 = null;
                    dnjwVar = null;
                }
                dnme dnmeVar = (dnme) obj6;
                if (dnmeVar != null) {
                    if (dnjwVar == null) {
                        dnjwVar = dnjw.b;
                    }
                    if (dnjzVar == null) {
                        dnjzVar = dnjz.b;
                    }
                    objH = dnmeVar.b(dnjwVar, dnjzVar);
                    objG = objH;
                }
                objG = null;
            } else if (obj2 instanceof dnmb) {
                objH = h((dnmj) obj2, dnllVar);
                objG = objH;
            } else {
                if (!(obj2 instanceof dnmh)) {
                    throw new fctg();
                }
                objG = null;
            }
        }
        if (k() == dnlw.a || (obj instanceof dnmb)) {
            dnllVar.a = null;
            dnllVar.d = 2;
            Object objH2 = h((dnmj) obj, dnllVar);
            if (objH2 != obj3) {
                return objH2;
            }
        } else {
            dnllVar.a = obj;
            dnllVar.d = 3;
            objG = g((dnmj) obj, dnllVar);
            obj2 = obj;
            if (objG != obj3) {
                str = (String) objG;
                if (str != null) {
                }
                return null;
            }
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (p((defpackage.dnkf) r6, r0) != r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d3, code lost:
    
        if (p((defpackage.dnkf) r6, r0) != r1) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnky
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dnmj dnmjVar, dnkf dnkfVar, fcxy fcxyVar) throws Throwable {
        dnlu dnluVar;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof dnlu) {
            dnluVar = (dnlu) fcxyVar;
            int i = dnluVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnluVar.e = i - Integer.MIN_VALUE;
            } else {
                dnluVar = new dnlu(this, fcxyVar);
            }
        }
        Object obj3 = dnluVar.c;
        Object obj4 = fcyl.a;
        switch (dnluVar.e) {
            case 0:
                fctl.b(obj3);
                dnluVar.a = dnmjVar;
                dnluVar.b = dnkfVar;
                dnluVar.e = 1;
                obj2 = dnmjVar;
                obj = dnkfVar;
                if (f(dnluVar) != obj4) {
                    if (k() != dnlw.a) {
                        dnluVar.a = null;
                        dnluVar.b = null;
                        dnluVar.e = 2;
                        break;
                    } else if (obj instanceof dnkb) {
                        dnjw dnjwVar = ((dnkb) obj).a;
                        dnluVar.a = null;
                        dnluVar.b = null;
                        dnluVar.e = 3;
                        Object objM = m((dnmj) obj2, dnjwVar, dnluVar);
                        if (objM != obj4) {
                            return objM;
                        }
                    } else if (obj instanceof dnkd) {
                        dnjz dnjzVar = ((dnkd) obj).b;
                        dnluVar.a = null;
                        dnluVar.b = null;
                        dnluVar.e = 4;
                        Object objO = o((dnmj) obj2, dnjzVar, dnluVar);
                        if (objO != obj4) {
                            return objO;
                        }
                    } else if (obj instanceof dnkc) {
                        dnkc dnkcVar = (dnkc) obj;
                        dnjw dnjwVar2 = dnkcVar.a;
                        dnjz dnjzVar2 = dnkcVar.b;
                        dnluVar.a = null;
                        dnluVar.b = null;
                        dnluVar.e = 5;
                        Object objN = n((dnmj) obj2, dnjwVar2, dnjzVar2, dnluVar);
                        if (objN != obj4) {
                            return objN;
                        }
                    } else if (obj instanceof dnka) {
                        dnluVar.a = null;
                        dnluVar.b = null;
                        dnluVar.e = 6;
                        break;
                    } else {
                        if (!(obj instanceof dnjr) && !(obj instanceof dnjq)) {
                            throw new fctg();
                        }
                        dnluVar.a = null;
                        dnluVar.b = null;
                        dnluVar.e = 7;
                        Object objJ = j((dnmj) obj2, dnluVar);
                        if (objJ != obj4) {
                            return objJ;
                        }
                    }
                }
                return obj4;
            case 1:
                Object obj5 = dnluVar.b;
                Object obj6 = dnluVar.a;
                fctl.b(obj3);
                obj2 = obj6;
                obj = obj5;
                if (k() != dnlw.a) {
                }
                return obj4;
            case 2:
                fctl.b(obj3);
                return fctx.a;
            case 3:
                fctl.b(obj3);
                return obj3;
            case 4:
                fctl.b(obj3);
                return obj3;
            case 5:
                fctl.b(obj3);
                return obj3;
            case 6:
                fctl.b(obj3);
                return fctx.a;
            case 7:
                fctl.b(obj3);
                return obj3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnky
    public final void c(dnkx dnkxVar) {
        dnkxVar.getClass();
        this.j.add(dnkxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnky
    public final void d(dnkx dnkxVar) {
        dnkxVar.getClass();
        this.j.remove(dnkxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnky
    public final Object e() {
        fdlr fdlrVar = this.i;
        if ((fdlrVar == null || fdlrVar.y()) && !this.b) {
            this.i = fdil.d(this.e, null, null, new dnli(this, null), 3);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r6.o(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        dnlj dnljVar;
        if (fcxyVar instanceof dnlj) {
            dnljVar = (dnlj) fcxyVar;
            int i = dnljVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnljVar.c = i - Integer.MIN_VALUE;
            } else {
                dnljVar = new dnlj(this, fcxyVar);
            }
        }
        Object obj = dnljVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnljVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dnljVar.c = 1;
            if (e() != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        fdlr fdlrVar = this.i;
        if (fdlrVar != null) {
            dnljVar.c = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r7 != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(dnmj dnmjVar, fcxy fcxyVar) throws Throwable {
        dnlk dnlkVar;
        dnkg dnkgVar;
        if (fcxyVar instanceof dnlk) {
            dnlkVar = (dnlk) fcxyVar;
            int i = dnlkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnlkVar.c = i - Integer.MIN_VALUE;
            } else {
                dnlkVar = new dnlk(this, fcxyVar);
            }
        }
        Object objA = dnlkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnlkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (k() == dnlw.c) {
                return "__GLOBAL__";
            }
            dnkh dnkhVar = this.g;
            dnlkVar.c = 1;
            objA = dnkhVar.a(dnmjVar, dnlkVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dnkgVar = dnlkVar.d;
            fctl.b(objA);
            return fdbq.f(dnkgVar, fcva.N((List) objA)) ? "body-parts" : "person";
        }
        fctl.b(objA);
        dnkgVar = (dnkg) objA;
        if (dnkgVar == null) {
            return null;
        }
        dnkh dnkhVar2 = this.g;
        dnlkVar.d = dnkgVar;
        dnlkVar.c = 2;
        objA = dnkhVar2.b(dnlkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r7 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(dnmj dnmjVar, fcxy fcxyVar) throws Throwable {
        dnlm dnlmVar;
        Object obj;
        if (fcxyVar instanceof dnlm) {
            dnlmVar = (dnlm) fcxyVar;
            int i = dnlmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnlmVar.d = i - Integer.MIN_VALUE;
            } else {
                dnlmVar = new dnlm(this, fcxyVar);
            }
        }
        Object objD = dnlmVar.b;
        Object obj2 = fcyl.a;
        int i2 = dnlmVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            dnlmVar.a = dnmjVar;
            dnlmVar.d = 1;
            obj = dnmjVar;
            if (f(dnlmVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return (dnkf) objD;
        }
        Object obj3 = dnlmVar.a;
        fctl.b(objD);
        obj = obj3;
        CharSequence charSequence = (CharSequence) this.c.get(((dnmj) obj).a().a());
        if (charSequence == null) {
            return null;
        }
        dnkk dnkkVar = this.f;
        dnlmVar.a = null;
        dnlmVar.d = 2;
        objD = dnkkVar.d(charSequence, dnlmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        if (l(r8, r0) != r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(dnmj dnmjVar, fdap fdapVar, fdap fdapVar2, fcxy fcxyVar) throws Throwable {
        dnlq dnlqVar;
        fdap fdapVar3;
        fdap fdapVar4;
        fdap fdapVar5;
        fdap fdapVar6;
        String str;
        if (fcxyVar instanceof dnlq) {
            dnlqVar = (dnlq) fcxyVar;
            int i = dnlqVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnlqVar.f = i - Integer.MIN_VALUE;
            } else {
                dnlqVar = new dnlq(this, fcxyVar);
            }
        }
        Object objG = dnlqVar.d;
        Object obj = fcyl.a;
        int i2 = dnlqVar.f;
        if (i2 == 0) {
            fctl.b(objG);
            dnlqVar.a = dnmjVar;
            dnlqVar.b = fdapVar;
            dnlqVar.c = fdapVar2;
            dnlqVar.f = 1;
            fdapVar4 = fdapVar;
            fdapVar3 = fdapVar2;
            if (f(dnlqVar) != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                return fctx.a;
            }
            Object obj2 = dnlqVar.b;
            fdap fdapVar7 = (fdap) dnlqVar.a;
            fctl.b(objG);
            fdapVar5 = obj2;
            fdapVar6 = fdapVar7;
            str = (String) objG;
            if (str != null) {
                return null;
            }
            Map map = this.d;
            Object dnlhVar = map.get(str);
            if (dnlhVar == null) {
                dnlhVar = new dnlh(null);
                map.put(str, dnlhVar);
            }
            dnlh dnlhVar2 = (dnlh) dnlhVar;
            if (((Boolean) fdapVar6.invoke(dnlhVar2)).booleanValue()) {
                fdapVar5.invoke(dnlhVar2);
                fdap dnlrVar = new dnlr(str, dnlhVar2);
                dnlqVar.a = null;
                dnlqVar.b = null;
                dnlqVar.f = 3;
            }
            return fctx.a;
        }
        Object obj3 = dnlqVar.c;
        Object obj4 = dnlqVar.b;
        dnmjVar = (dnmj) dnlqVar.a;
        fctl.b(objG);
        fdapVar4 = obj4;
        fdapVar3 = obj3;
        dnlqVar.a = fdapVar4;
        dnlqVar.b = fdapVar3;
        dnlqVar.c = null;
        dnlqVar.f = 2;
        objG = g(dnmjVar, dnlqVar);
        if (objG != obj) {
            fdapVar5 = fdapVar3;
            fdapVar6 = fdapVar4;
            str = (String) objG;
            if (str != null) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
    
        if (p(r9, r0) != r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(dnmj dnmjVar, fcxy fcxyVar) throws Throwable {
        dnls dnlsVar;
        Object obj;
        if (fcxyVar instanceof dnls) {
            dnlsVar = (dnls) fcxyVar;
            int i = dnlsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnlsVar.d = i - Integer.MIN_VALUE;
            } else {
                dnlsVar = new dnls(this, fcxyVar);
            }
        }
        Object obj2 = dnlsVar.b;
        Object obj3 = fcyl.a;
        int i2 = dnlsVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            dnlsVar.a = dnmjVar;
            dnlsVar.d = 1;
            obj = dnmjVar;
            if (f(dnlsVar) != obj3) {
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(obj2);
                return obj2;
            }
            if (i2 == 3) {
                fctl.b(obj2);
                return obj2;
            }
            if (i2 == 4) {
                fctl.b(obj2);
                return obj2;
            }
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj4 = dnlsVar.a;
        fctl.b(obj2);
        obj = obj4;
        if (obj instanceof dnmg) {
            dnlsVar.a = null;
            dnlsVar.d = 2;
            Object objM = m((dnmj) obj, null, dnlsVar);
            if (objM != obj3) {
                return objM;
            }
        } else if (obj instanceof dnmi) {
            dnlsVar.a = null;
            dnlsVar.d = 3;
            Object objO = o((dnmj) obj, null, dnlsVar);
            if (objO != obj3) {
                return objO;
            }
        } else if (obj instanceof dnme) {
            dnlsVar.a = null;
            dnlsVar.d = 4;
            Object objN = n((dnmj) obj, null, null, dnlsVar);
            if (objN != obj3) {
                return objN;
            }
        } else {
            if (!(obj instanceof dnmb)) {
                if (obj instanceof dnmh) {
                    return fctx.a;
                }
                throw new fctg();
            }
            dnkf dnkfVarA = ((dnmb) obj).a();
            dnlsVar.a = null;
            dnlsVar.d = 5;
        }
        return obj3;
    }
}
