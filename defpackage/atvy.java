package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atvy {
    private final awxo a;
    private final awjh b;
    private final awnf c;
    private final fdjx d;
    private final arph e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atvy(awxo awxoVar, awjh awjhVar, awnf awnfVar, fdjx fdjxVar, arph arphVar) {
        awxoVar.getClass();
        awjhVar.getClass();
        awnfVar.getClass();
        fdjxVar.getClass();
        arphVar.getClass();
        this.a = awxoVar;
        this.b = awjhVar;
        this.c = awnfVar;
        this.d = fdjxVar;
        this.e = arphVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final awjl a(aufh aufhVar) {
        aufhVar.getClass();
        if ((aufhVar.c & 32) == 0) {
            awky awkyVar = aufhVar.e;
            if (awkyVar == null) {
                awkyVar = awky.a;
            }
            awkyVar.getClass();
            return awjj.a(awkyVar);
        }
        awnf awnfVar = this.c;
        awso awsoVar = aufhVar.g;
        if (awsoVar == null) {
            awsoVar = awso.a;
        }
        awsoVar.getClass();
        return awnfVar.a(awou.a(awsoVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(aufh aufhVar) {
        aufhVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new atvx(this, aufhVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (r9 != r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aufh aufhVar, fcxy fcxyVar) {
        atvw atvwVar;
        axcm axcmVarB;
        aubq aubqVar;
        Object objC;
        aufh aufhVar2;
        axcm axcmVar;
        aufj aufjVarA;
        aubq aubqVar2;
        aubp aubpVarB;
        aufj aufjVar;
        aufj aufjVar2;
        if (fcxyVar instanceof atvw) {
            atvwVar = (atvw) fcxyVar;
            int i = atvwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atvwVar.e = i - Integer.MIN_VALUE;
            } else {
                atvwVar = new atvw(this, fcxyVar);
            }
        }
        Object objE = atvwVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = atvwVar.e;
        if (i2 == 0) {
            fctl.b(objE);
            int i3 = aufhVar.c;
            if ((i3 & 1) == 0 || (i3 & 8) == 0) {
                return aufhVar;
            }
            arph arphVar = this.e;
            if (arphVar.a() && (aufhVar.c & 64) == 0) {
                return aufhVar;
            }
            if (!arphVar.a()) {
                axcmVarB = null;
                awjh awjhVar = this.b;
                aubqVar = aufhVar.d;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                aubqVar.getClass();
                atvwVar.a = aufhVar;
                atvwVar.b = axcmVarB;
                atvwVar.e = 2;
                objC = awjhVar.c(aubqVar, atvwVar);
                if (objC != fcylVar) {
                    aufhVar2 = aufhVar;
                    axcmVar = axcmVarB;
                    objE = objC;
                    awjl awjlVar = (awjl) objE;
                    aufjVarA = aufi.a((aufe) aufhVar2.toBuilder());
                    if (axcmVar != null) {
                    }
                    aufjVarA.f(awjj.b(awjlVar));
                    aubqVar2 = aufhVar2.f;
                    if (aubqVar2 == null) {
                    }
                    aubpVarB = aubp.b(aubqVar2.c);
                    if (aubpVarB == null) {
                    }
                    if (aubpVarB == aubp.GROUP) {
                    }
                    return aufjVarA.a();
                }
                return fcylVar;
            }
            awxo awxoVar = this.a;
            aubq aubqVar3 = aufhVar.h;
            if (aubqVar3 == null) {
                aubqVar3 = aubq.a;
            }
            aubqVar3.getClass();
            atvwVar.a = aufhVar;
            atvwVar.e = 1;
            objE = awxoVar.e(aubqVar3, atvwVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aufjVar = (aufj) atvwVar.b;
                    aufjVar2 = (aufj) atvwVar.a;
                    fctl.b(objE);
                    aufjVar.d(awou.b((awpx) objE));
                    aufjVarA = aufjVar2;
                    return aufjVarA.a();
                }
                axcmVar = (axcm) atvwVar.b;
                aufhVar2 = (aufh) atvwVar.a;
                fctl.b(objE);
                awjl awjlVar2 = (awjl) objE;
                aufjVarA = aufi.a((aufe) aufhVar2.toBuilder());
                if (axcmVar != null) {
                    aufjVarA.e(awzn.b(axcmVar));
                }
                aufjVarA.f(awjj.b(awjlVar2));
                aubqVar2 = aufhVar2.f;
                if (aubqVar2 == null) {
                    aubqVar2 = aubq.a;
                }
                aubpVarB = aubp.b(aubqVar2.c);
                if (aubpVarB == null) {
                    aubpVarB = aubp.UNKNOWN_TYPE;
                }
                if (aubpVarB == aubp.GROUP) {
                    if ((aufhVar2.c & 512) == 0) {
                        throw new IllegalStateException("A GROUP IncomingChatMessageRequest must supply the conversation ID (RCS group ID).");
                    }
                    awnf awnfVar = this.c;
                    String str = aufhVar2.k;
                    str.getClass();
                    atvwVar.a = aufjVarA;
                    atvwVar.b = aufjVarA;
                    atvwVar.e = 3;
                    objE = awnfVar.m(str, atvwVar);
                    if (objE != fcylVar) {
                        aufjVar = aufjVarA;
                        aufjVar2 = aufjVar;
                        aufjVar.d(awou.b((awpx) objE));
                        aufjVarA = aufjVar2;
                    }
                    return fcylVar;
                }
                return aufjVarA.a();
            }
            aufhVar = (aufh) atvwVar.a;
            fctl.b(objE);
        }
        axcmVarB = ((awxn) objE).b();
        awjh awjhVar2 = this.b;
        aubqVar = aufhVar.d;
        if (aubqVar == null) {
        }
        aubqVar.getClass();
        atvwVar.a = aufhVar;
        atvwVar.b = axcmVarB;
        atvwVar.e = 2;
        objC = awjhVar2.c(aubqVar, atvwVar);
        if (objC != fcylVar) {
        }
        return fcylVar;
    }
}
