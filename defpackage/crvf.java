package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crvf extends fcyz implements fdat {
    int a;
    final /* synthetic */ crvg b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crvf(fcxy fcxyVar, crvg crvgVar) {
        super(2, fcxyVar);
        this.b = crvgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crvf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0124  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cruu cruuVar;
        ejha ejhaVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            cruuVar = (cruu) obj;
            if (cruuVar != null) {
                crvg crvgVar = this.b;
                cczi ccziVar = crvd.a;
                if (fdbq.f((String) crvd.d.e(), cruuVar.d)) {
                    AtomicReference atomicReference = crvgVar.h;
                    crus crusVar = (crus) atomicReference.get();
                    if (!fdbq.f(crusVar != null ? crusVar.d() : null, cruuVar.d)) {
                        atomicReference.set(new crus(cruuVar));
                    }
                } else {
                    crve.a().r("The new configuration's id doesn't match the target id.");
                }
            }
        } else {
            cczi ccziVar2 = crvd.a;
            String str = (String) crvd.d.e();
            if (str != null && str.length() != 0) {
                crvg crvgVar2 = this.b;
                crus crusVar2 = (crus) crvgVar2.h.get();
                if (!fdbq.f(crusVar2 != null ? crusVar2.d() : null, str)) {
                    this.a = 1;
                    ejly ejlyVar = (ejly) crvgVar2.d.b();
                    cczi ccziVar3 = crvd.c;
                    Object objE = ccziVar3.e();
                    objE.getClass();
                    if (((CharSequence) objE).length() > 0) {
                        ejgz ejgzVar = (ejgz) ejha.a.createBuilder();
                        String str2 = (String) ccziVar3.e();
                        ejgzVar.copyOnWrite();
                        ejha ejhaVar2 = (ejha) ejgzVar.instance;
                        str2.getClass();
                        ejhaVar2.b |= 2;
                        ejhaVar2.d = str2;
                        evsn evsnVarBuild = ejgzVar.build();
                        evsnVarBuild.getClass();
                        ejhaVar = (ejha) evsnVarBuild;
                    } else {
                        ejgz ejgzVar2 = (ejgz) ejha.a.createBuilder();
                        ejhb ejhbVar = (ejhb) ejhc.a.createBuilder();
                        String str3 = (String) crvd.b.e();
                        ejhbVar.copyOnWrite();
                        ejhc ejhcVar = (ejhc) ejhbVar.instance;
                        str3.getClass();
                        ejhcVar.b |= 1;
                        ejhcVar.c = str3;
                        String str4 = (String) crvd.a.e();
                        ejhbVar.copyOnWrite();
                        ejhc ejhcVar2 = (ejhc) ejhbVar.instance;
                        str4.getClass();
                        ejhcVar2.b |= 2;
                        ejhcVar2.d = str4;
                        ejgzVar2.copyOnWrite();
                        ejha ejhaVar3 = (ejha) ejgzVar2.instance;
                        ejhc ejhcVar3 = (ejhc) ejhbVar.build();
                        ejhcVar3.getClass();
                        ejhaVar3.c = ejhcVar3;
                        ejhaVar3.b = 1 | ejhaVar3.b;
                        evsn evsnVarBuild2 = ejgzVar2.build();
                        evsnVarBuild2.getClass();
                        ejhaVar = (ejha) evsnVarBuild2;
                    }
                    eopy eopyVarC = ejlyVar.c(ejhaVar);
                    final fdat fdatVar = new fdat() { // from class: cruz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            InputStream inputStream = (InputStream) obj3;
                            fctc fctcVar = crvg.a;
                            if (inputStream == null) {
                                return null;
                            }
                            return (cruu) evsn.parseFrom(cruu.a, inputStream, evrr.a());
                        }
                    };
                    eoqt eoqtVarG = eopyVarC.e(new eopo() { // from class: crva
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eopo
                        public final Object a(eopt eoptVar, Object obj2) {
                            fctc fctcVar = crvg.a;
                            return fdatVar.a(eoptVar, obj2);
                        }
                    }, (Executor) crvgVar2.g.b()).g();
                    final fdap fdapVar = new fdap() { // from class: crvb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            fctc fctcVar = crvg.a;
                            cqbd cqbdVarE = crve.a().e();
                            cqbdVarE.I("Could not parse input stream");
                            cqbdVarE.s((IOException) obj2);
                            return null;
                        }
                    };
                    obj = fdxs.c(eooh.f(eoqtVarG, IOException.class, new ejvr() { // from class: crvc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            fctc fctcVar = crvg.a;
                            fdapVar.invoke(obj2);
                            return null;
                        }
                    }, (Executor) crvgVar2.f.b()), this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    cruuVar = (cruu) obj;
                    if (cruuVar != null) {
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crvf crvfVar = new crvf(fcxyVar, this.b);
        crvfVar.c = obj;
        return crvfVar;
    }
}
