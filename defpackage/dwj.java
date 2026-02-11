package defpackage;

import androidx.car.app.model.Alert;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dwj {
    public final dyk a;
    public kio b;
    public boolean d;
    public fdlr e;
    public final dse f;
    private final fdat g;
    public final fdoa c = fdod.a(Alert.DURATION_SHOW_INDEFINITELY, 0, 6);
    private final dwk h = new dwk();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwj(dyk dykVar, dse dseVar, fdat fdatVar, kio kioVar) {
        this.a = dykVar;
        this.f = dseVar;
        this.g = fdatVar;
        this.b = kioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(dwj dwjVar, fdci fdciVar, fdcf fdcfVar, dyk dykVar, fdci fdciVar2, long j, fcxy fcxyVar) throws Throwable {
        dwd dwdVar;
        if (fcxyVar instanceof dwd) {
            dwdVar = (dwd) fcxyVar;
            int i = dwdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwdVar.b = i - Integer.MIN_VALUE;
            } else {
                dwdVar = new dwd(fcxyVar);
            }
        }
        Object objC = dwdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dwdVar.b;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (j < 0) {
                return false;
            }
            dwe dweVar = new dwe(dwjVar, null);
            dwdVar.c = dwjVar;
            dwdVar.d = fdciVar;
            dwdVar.e = fdcfVar;
            dwdVar.f = dykVar;
            dwdVar.g = fdciVar2;
            dwdVar.b = 1;
            objC = fdna.c(j, dweVar, dwdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar2 = dwdVar.g;
            dykVar = dwdVar.f;
            fdcfVar = dwdVar.e;
            fdciVar = dwdVar.d;
            dwjVar = dwdVar.c;
            fctl.b(objC);
        }
        dvw dvwVar = (dvw) objC;
        if (dvwVar != null) {
            boolean z2 = ((dvw) fdciVar.a).c;
            fdciVar.a = new dvw(dvwVar.a, dvwVar.b);
            fdcfVar.a = dykVar.c(dykVar.e(((dvw) fdciVar.a).a));
            fdciVar2.a = dec.b(0.0f, 0.0f, 30);
            dwjVar.d(dvwVar);
            z = !dvt.a(fdcfVar.a);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dvw g(final fdoa fdoaVar) {
        dvw dvwVarA = null;
        Iterator itA = new fdez(new dwg(new fdae() { // from class: dvu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return (dvw) fdog.a(fdoaVar.m());
            }
        }, null)).a();
        while (itA.hasNext()) {
            dvw dvwVar = (dvw) itA.next();
            dvwVarA = dvwVarA == null ? dvwVar : dvwVarA.a(dvwVar);
        }
        return dvwVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010e, code lost:
    
        if (r0.a(r1, r9) != r10) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dyk dykVar, dvw dvwVar, float f, float f2, fcxy fcxyVar) throws Throwable {
        dwa dwaVar;
        fdcf fdcfVar;
        float f3;
        dyk dykVar2;
        long jA;
        if (fcxyVar instanceof dwa) {
            dwaVar = (dwa) fcxyVar;
            int i = dwaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwaVar.d = i - Integer.MIN_VALUE;
            } else {
                dwaVar = new dwa(this, fcxyVar);
            }
        }
        dwa dwaVar2 = dwaVar;
        Object obj = dwaVar2.b;
        Object obj2 = fcyl.a;
        int i2 = dwaVar2.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar = new fdci();
            fdciVar.a = dvwVar;
            d(dvwVar);
            dvw dvwVarG = g(this.c);
            if (dvwVarG != null) {
                d(dvwVarG);
                fdciVar.a = ((dvw) fdciVar.a).a(dvwVarG);
            }
            fdcf fdcfVar2 = new fdcf();
            float fC = dykVar.c(dykVar.e(((dvw) fdciVar.a).a));
            fdcfVar2.a = fC;
            if (!dvt.a(fC)) {
                fdci fdciVar2 = new fdci();
                fdciVar2.a = dec.b(0.0f, 0.0f, 30);
                fdat dwcVar = new dwc(fdcfVar2, fdciVar2, fdciVar, f, this, f2, dykVar, null);
                dwaVar2.e = dykVar;
                dwaVar2.f = fdcfVar2;
                dwaVar2.a = f2;
                dwaVar2.d = 1;
                if (c(dykVar, dwcVar, dwaVar2) != obj2) {
                    fdcfVar = fdcfVar2;
                    f3 = f2;
                    dykVar2 = dykVar;
                    dwk dwkVar = this.h;
                    jA = kjp.a(dwkVar.a.a(Float.MAX_VALUE), dwkVar.b.a(Float.MAX_VALUE));
                    if (kjo.h(jA)) {
                    }
                    fdat fdatVar = this.g;
                    kjo kjoVar = new kjo(jA);
                    dwaVar2.e = null;
                    dwaVar2.f = null;
                    dwaVar2.d = 2;
                }
                return obj2;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        f3 = dwaVar2.a;
        fdcfVar = dwaVar2.f;
        dykVar2 = dwaVar2.e;
        fctl.b(obj);
        dwk dwkVar2 = this.h;
        jA = kjp.a(dwkVar2.a.a(Float.MAX_VALUE), dwkVar2.b.a(Float.MAX_VALUE));
        if (kjo.h(jA)) {
            float fB = dykVar2.b(Math.signum(fdcfVar.a)) * Math.min(Math.abs(fdcfVar.a) / 100.0f, f3) * 1000.0f;
            jA = fB == 0.0f ? 0L : dykVar2.d == dwm.b ? kjp.a(fB, 0.0f) : kjp.a(0.0f, fB);
        }
        fdat fdatVar2 = this.g;
        kjo kjoVar2 = new kjo(jA);
        dwaVar2.e = null;
        dwaVar2.f = null;
        dwaVar2.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dyk dykVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dwh dwhVar;
        if (fcxyVar instanceof dwh) {
            dwhVar = (dwh) fcxyVar;
            int i = dwhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwhVar.c = i - Integer.MIN_VALUE;
            } else {
                dwhVar = new dwh(this, fcxyVar);
            }
        }
        Object obj = dwhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dwhVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            this.d = true;
            dwi dwiVar = new dwi(dykVar, fdatVar, null);
            dwhVar.c = 1;
            if (fdmu.a(dwiVar, dwhVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.d = false;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(dvw dvwVar) {
        long j = dvwVar.a;
        dwk dwkVar = this.h;
        itr itrVar = dwkVar.a;
        long j2 = dvwVar.b;
        itrVar.b(j2, Float.intBitsToFloat((int) (j >> 32)));
        dwkVar.b.b(j2, Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float e(dyh dyhVar, float f) {
        dyk dykVar = this.a;
        return dykVar.c(dykVar.e(dyhVar.b(dykVar.g(dykVar.b(f)))));
    }
}
