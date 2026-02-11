package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbph {
    static final /* synthetic */ fdeh[] a;
    public static final /* synthetic */ int d = 0;
    public final cbor b;
    public final dqsn c;
    private final feav e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbt fdbtVar = new fdbt(cbph.class);
        int i = fdcj.a;
        a = new fdeh[]{fdbtVar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbph(cbor cborVar, dqsn dqsnVar) {
        cborVar.getClass();
        dqsnVar.getClass();
        this.b = cborVar;
        this.c = dqsnVar;
        this.e = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0035, code lost:
    
        if (r0 == defpackage.cbov.STOPPING) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003a, code lost:
    
        if (r0 == defpackage.cbov.RUNNING) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0043, code lost:
    
        if (r0 != defpackage.cbov.RESTARTING) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0048, code lost:
    
        if (r0 == defpackage.cbov.NONE) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0055, code lost:
    
        if (r0 != defpackage.cbov.RESTARTING) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0057, code lost:
    
        r3 = defpackage.cbov.b(r3.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x005f, code lost:
    
        if (r3 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0061, code lost:
    
        r3 = defpackage.cbov.UNRECOGNIZED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0063, code lost:
    
        r3.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0069, code lost:
    
        throw new defpackage.cbpc(r3, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final cbow e(cbow cbowVar, cbov cbovVar) {
        int i = cbowVar.b;
        cbov cbovVarB = cbov.b(i);
        if (cbovVarB == null) {
            cbovVarB = cbov.UNRECOGNIZED;
        }
        if (cbovVarB == cbovVar) {
            return cbowVar;
        }
        cbov cbovVarB2 = cbov.b(i);
        if (cbovVarB2 == null) {
            cbovVarB2 = cbov.UNRECOGNIZED;
        }
        cbovVarB2.getClass();
        int iOrdinal = cbovVar.ordinal();
        if (iOrdinal == 0) {
            if (cbovVarB2 != cbov.STOPPING) {
                if (cbovVarB2 != cbov.STARTING) {
                }
            }
            cbos cbosVar = (cbos) cbowVar.toBuilder();
            cbosVar.getClass();
            cbovVar.getClass();
            cbosVar.copyOnWrite();
            ((cbow) cbosVar.instance).b = cbovVar.a();
            evsn evsnVarBuild = cbosVar.build();
            evsnVarBuild.getClass();
            return (cbow) evsnVarBuild;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if (cbovVarB2 != cbov.STARTING) {
                }
                cbos cbosVar2 = (cbos) cbowVar.toBuilder();
                cbosVar2.getClass();
                cbovVar.getClass();
                cbosVar2.copyOnWrite();
                ((cbow) cbosVar2.instance).b = cbovVar.a();
                evsn evsnVarBuild2 = cbosVar2.build();
                evsnVarBuild2.getClass();
                return (cbow) evsnVarBuild2;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    if (iOrdinal != 5) {
                        throw new fctg();
                    }
                }
                cbos cbosVar22 = (cbos) cbowVar.toBuilder();
                cbosVar22.getClass();
                cbovVar.getClass();
                cbosVar22.copyOnWrite();
                ((cbow) cbosVar22.instance).b = cbovVar.a();
                evsn evsnVarBuild22 = cbosVar22.build();
                evsnVarBuild22.getClass();
                return (cbow) evsnVarBuild22;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cbpd cbpdVar;
        if (fcxyVar instanceof cbpd) {
            cbpdVar = (cbpd) fcxyVar;
            int i = cbpdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbpdVar.c = i - Integer.MIN_VALUE;
            } else {
                cbpdVar = new cbpd(this, fcxyVar);
            }
        }
        Object objC = cbpdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbpdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarH = this.b.a().h();
            cbpdVar.c = 1;
            objC = fdxs.c(eijuVarH, cbpdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        cbov cbovVarB = cbov.b(((cbow) objC).b);
        if (cbovVarB == null) {
            cbovVarB = cbov.UNRECOGNIZED;
        }
        cbovVarB.getClass();
        return cbovVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final cbov cbovVar, final cbov cbovVar2, fcxy fcxyVar) throws Throwable {
        cbpe cbpeVar;
        feav feavVar;
        Throwable th;
        feav feavVar2;
        if (fcxyVar instanceof cbpe) {
            cbpeVar = (cbpe) fcxyVar;
            int i = cbpeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbpeVar.d = i - Integer.MIN_VALUE;
            } else {
                cbpeVar = new cbpe(this, fcxyVar);
            }
        }
        Object obj = cbpeVar.b;
        Object obj2 = fcyl.a;
        int i2 = cbpeVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.e;
                cbpeVar.a = cbovVar;
                cbpeVar.e = cbovVar2;
                cbpeVar.f = (feaz) feavVar;
                cbpeVar.d = 1;
                if (feavVar.b(cbpeVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = (feav) cbpeVar.a;
                try {
                    fctl.b(obj);
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    feavVar2.d();
                    return bool;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = cbpeVar.f;
            cbovVar2 = cbpeVar.e;
            cbov cbovVar3 = (cbov) cbpeVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            cbovVar = cbovVar3;
            cmfo cmfoVarA = this.b.a();
            fdap fdapVar = new fdap() { // from class: cbox
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    cbow cbowVar = (cbow) obj3;
                    cbowVar.getClass();
                    cbov cbovVarB = cbov.b(cbowVar.b);
                    if (cbovVarB == null) {
                        cbovVarB = cbov.UNRECOGNIZED;
                    }
                    return cbovVarB != cbovVar ? cbowVar : cbph.e(cbowVar, cbovVar2);
                }
            };
            cbpeVar.a = feavVar;
            cbpeVar.e = null;
            cbpeVar.f = null;
            cbpeVar.d = 2;
            Object objD = d(cmfoVarA, fdapVar, cbpeVar);
            if (objD != obj2) {
                feav feavVar3 = feavVar;
                obj = objD;
                feavVar2 = feavVar3;
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                feavVar2.d();
                return bool2;
            }
            return obj2;
        } catch (Throwable th3) {
            th = th3;
            feavVar2 = feavVar;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(final cbov cbovVar, fcxy fcxyVar) throws Throwable {
        cbpf cbpfVar;
        feav feavVar;
        Throwable th;
        feav feavVar2;
        if (fcxyVar instanceof cbpf) {
            cbpfVar = (cbpf) fcxyVar;
            int i = cbpfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbpfVar.d = i - Integer.MIN_VALUE;
            } else {
                cbpfVar = new cbpf(this, fcxyVar);
            }
        }
        Object obj = cbpfVar.b;
        Object obj2 = fcyl.a;
        int i2 = cbpfVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.e;
                cbpfVar.a = cbovVar;
                cbpfVar.e = (feaz) feavVar;
                cbpfVar.d = 1;
                if (feavVar.b(cbpfVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = (feav) cbpfVar.a;
                try {
                    fctl.b(obj);
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    feavVar2.d();
                    return bool;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = cbpfVar.e;
            cbov cbovVar2 = (cbov) cbpfVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            cbovVar = cbovVar2;
            cmfo cmfoVarA = this.b.a();
            fdap fdapVar = new fdap() { // from class: cbpb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    cbow cbowVar = (cbow) obj3;
                    cbowVar.getClass();
                    return cbph.e(cbowVar, cbovVar);
                }
            };
            cbpfVar.a = feavVar;
            cbpfVar.e = null;
            cbpfVar.d = 2;
            Object objD = d(cmfoVarA, fdapVar, cbpfVar);
            if (objD != obj2) {
                feav feavVar3 = feavVar;
                obj = objD;
                feavVar2 = feavVar3;
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                feavVar2.d();
                return bool2;
            }
            return obj2;
        } catch (Throwable th3) {
            feav feavVar4 = feavVar;
            th = th3;
            feavVar2 = feavVar4;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cmfo cmfoVar, final fdap fdapVar, fcxy fcxyVar) throws Throwable {
        cbpg cbpgVar;
        fdcx fdcxVar;
        if (fcxyVar instanceof cbpg) {
            cbpgVar = (cbpg) fcxyVar;
            int i = cbpgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbpgVar.c = i - Integer.MIN_VALUE;
            } else {
                cbpgVar = new cbpg(this, fcxyVar);
            }
        }
        Object obj = cbpgVar.a;
        Object obj2 = fcyl.a;
        int i2 = cbpgVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            final fdcx fdcxVar2 = new fdcx();
            fdap fdapVar2 = new fdap() { // from class: cboy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    cbow cbowVar = (cbow) obj3;
                    int i3 = cbph.d;
                    cbowVar.getClass();
                    cbow cbowVar2 = (cbow) fdapVar.invoke(cbowVar);
                    fdcxVar2.d(cbph.a[0], Boolean.valueOf(!fdbq.f(cbowVar2, cbowVar)));
                    return cbowVar2;
                }
            };
            cbpgVar.d = fdcxVar2;
            cbpgVar.c = 1;
            if (cmfoVar.d(fdapVar2, cbpgVar) == obj2) {
                return obj2;
            }
            fdcxVar = fdcxVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdcxVar = cbpgVar.d;
            fctl.b(obj);
        }
        Boolean bool = (Boolean) fdcxVar.c(a[0]);
        bool.booleanValue();
        return bool;
    }
}
