package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dwc extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    int d;
    final /* synthetic */ fdcf e;
    final /* synthetic */ fdci f;
    final /* synthetic */ fdci g;
    final /* synthetic */ float h;
    final /* synthetic */ dwj i;
    final /* synthetic */ float j;
    final /* synthetic */ dyk k;
    private /* synthetic */ Object l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwc(fdcf fdcfVar, fdci fdciVar, fdci fdciVar2, float f, dwj dwjVar, float f2, dyk dykVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = fdcfVar;
        this.f = fdciVar;
        this.g = fdciVar2;
        this.h = f;
        this.i = dwjVar;
        this.j = f2;
        this.k = dykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dwc) c((dyh) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:10:0x004d) to fix multi-entry loop: BACK_EDGE: B:10:0x004d -> B:11:0x004e */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0175  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x013d -> B:30:0x0170). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0162 -> B:29:0x0163). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        final dyh dyhVar;
        Object obj2;
        int i;
        Object obj3;
        Object objB;
        final fdce fdceVar;
        dwc dwcVar = this;
        fcyl fcylVar = fcyl.a;
        int i2 = dwcVar.d;
        int i3 = 2;
        int i4 = 1;
        if (i2 == 0) {
            fctl.b(obj);
            dyh dyhVar2 = (dyh) dwcVar.l;
            fdce fdceVar2 = new fdce();
            fdceVar2.a = true;
            dyhVar = dyhVar2;
            obj2 = fdceVar2;
            fdceVar = (fdce) obj2;
            if (!fdceVar.a) {
            }
        } else if (i2 == 1) {
            Object obj4 = dwcVar.b;
            Object obj5 = dwcVar.a;
            dyh dyhVar3 = (dyh) dwcVar.l;
            fctl.b(obj);
            obj2 = obj4;
            dyhVar = dyhVar3;
            objB = obj;
            obj3 = obj5;
            ((fdce) obj2).a = ((Boolean) objB).booleanValue();
            obj2 = obj3;
            fdceVar = (fdce) obj2;
            if (!fdceVar.a) {
            }
        } else if (i2 != 2) {
            Object obj6 = dwcVar.b;
            Object obj7 = dwcVar.a;
            dyh dyhVar4 = (dyh) dwcVar.l;
            fctl.b(obj);
            obj2 = obj6;
            dyhVar = dyhVar4;
            Object objB2 = obj;
            Object obj8 = obj7;
            ((fdce) obj2).a = ((Boolean) objB2).booleanValue();
            obj2 = obj8;
            i3 = 2;
            i4 = 1;
            dwcVar = this;
            fdceVar = (fdce) obj2;
            if (!fdceVar.a) {
                fdceVar.a = false;
                final fdcf fdcfVar = dwcVar.e;
                fdci fdciVar = dwcVar.f;
                float fFloatValue = fdcfVar.a - ((Number) ((deb) fdciVar.a).a()).floatValue();
                final fdci fdciVar2 = dwcVar.g;
                boolean z = ((dvw) fdciVar2.a).c;
                float f = dwcVar.h;
                if (Math.abs(fFloatValue) < f) {
                    dwj dwjVar = dwcVar.i;
                    dwjVar.e(dyhVar, fFloatValue);
                    dyk dykVar = dwcVar.k;
                    dwcVar.l = dyhVar;
                    dwcVar.a = obj2;
                    dwcVar.b = obj2;
                    dwcVar.d = i4;
                    objB = dwj.b(dwjVar, fdciVar2, fdcfVar, dykVar, fdciVar, 50L, dwcVar);
                    if (objB != fcylVar) {
                        obj3 = obj2;
                        ((fdce) obj2).a = ((Boolean) objB).booleanValue();
                        obj2 = obj3;
                        fdceVar = (fdce) obj2;
                        if (!fdceVar.a) {
                            return fctx.a;
                        }
                    }
                } else {
                    float fSignum = Math.signum(fFloatValue) * f;
                    final dwj dwjVar2 = dwcVar.i;
                    dwjVar2.e(dyhVar, fSignum);
                    deb debVar = (deb) fdciVar.a;
                    fdciVar.a = dec.c(debVar, ((Number) debVar.a()).floatValue() + fSignum, 0.0f, 30);
                    int iG = fddu.g(fdcu.b(Math.abs(fdcfVar.a - ((Number) ((deb) fdciVar.a).a()).floatValue()) / dwcVar.j), 100);
                    deb debVar2 = (deb) fdciVar.a;
                    float f2 = fdcfVar.a;
                    final dyk dykVar2 = dwcVar.k;
                    final fdap fdapVar = new fdap() { // from class: dwb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj9) {
                            float fFloatValue2 = ((Float) obj9).floatValue();
                            dwj dwjVar3 = dwjVar2;
                            dvw dvwVarG = dwj.g(dwjVar3.c);
                            if (dvwVarG != null) {
                                fdce fdceVar3 = fdceVar;
                                dyk dykVar3 = dykVar2;
                                fdcf fdcfVar2 = fdcfVar;
                                fdci fdciVar3 = fdciVar2;
                                dwjVar3.d(dvwVarG);
                                fdciVar3.a = ((dvw) fdciVar3.a).a(dvwVarG);
                                fdcfVar2.a = dykVar3.c(dykVar3.e(((dvw) fdciVar3.a).a));
                                fdceVar3.a = !dvt.a(r0 - fFloatValue2);
                            }
                            return Boolean.valueOf(dvwVarG != null);
                        }
                    };
                    dwcVar.l = dyhVar;
                    dwcVar.a = obj2;
                    dwcVar.b = null;
                    dwcVar.c = iG;
                    dwcVar.d = i3;
                    final fdcf fdcfVar2 = new fdcf();
                    fdcfVar2.a = ((Number) debVar2.a()).floatValue();
                    Object objD = dgv.d(debVar2, new Float(f2), dea.c(iG, 0, dev.d, i3), true, new fdap() { // from class: dvv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj9) {
                            ddy ddyVar = (ddy) obj9;
                            float fFloatValue2 = ((Number) ddyVar.a()).floatValue();
                            fdcf fdcfVar3 = fdcfVar2;
                            float f3 = fFloatValue2 - fdcfVar3.a;
                            if (!dvt.a(f3)) {
                                if (!dvt.a(f3 - dwjVar2.e(dyhVar, f3))) {
                                    ddyVar.c();
                                    return fctx.a;
                                }
                                fdcfVar3.a += f3;
                            }
                            if (((Boolean) fdapVar.invoke(Float.valueOf(fdcfVar3.a))).booleanValue()) {
                                ddyVar.c();
                            }
                            return fctx.a;
                        }
                    }, dwcVar);
                    if (objD != fcylVar) {
                        objD = fctx.a;
                    }
                    if (objD != fcylVar) {
                        i = iG;
                        if (!((fdce) obj2).a) {
                            dwcVar.l = dyhVar;
                            dwcVar.a = obj2;
                            dwcVar.b = obj2;
                            dwcVar.d = 3;
                            objB2 = dwj.b(dwcVar.i, dwcVar.g, dwcVar.e, dwcVar.k, dwcVar.f, 50 - i, dwcVar);
                            if (objB2 != fcylVar) {
                                obj8 = obj2;
                                ((fdce) obj2).a = ((Boolean) objB2).booleanValue();
                                obj2 = obj8;
                                i3 = 2;
                                i4 = 1;
                            }
                        }
                        dwcVar = this;
                        fdceVar = (fdce) obj2;
                        if (!fdceVar.a) {
                        }
                    }
                }
                return fcylVar;
            }
        } else {
            i = dwcVar.c;
            Object obj9 = dwcVar.a;
            dyh dyhVar5 = (dyh) dwcVar.l;
            fctl.b(obj);
            obj2 = obj9;
            dyhVar = dyhVar5;
            if (!((fdce) obj2).a) {
            }
            dwcVar = this;
            fdceVar = (fdce) obj2;
            if (!fdceVar.a) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dwc dwcVar = new dwc(this.e, this.f, this.g, this.h, this.i, this.j, this.k, fcxyVar);
        dwcVar.l = obj;
        return dwcVar;
    }
}
