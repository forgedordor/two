package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkjv implements PointerInputEventHandler {
    final /* synthetic */ hox a;
    final /* synthetic */ fdap b;
    final /* synthetic */ fdae c;
    final /* synthetic */ kji d;
    final /* synthetic */ dkkr e;
    final /* synthetic */ boolean f;
    final /* synthetic */ iqa g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkjv(hox hoxVar, fdap fdapVar, fdae fdaeVar, kji kjiVar, dkkr dkkrVar, boolean z, iqa iqaVar) {
        this.a = hoxVar;
        this.b = fdapVar;
        this.c = fdaeVar;
        this.d = kjiVar;
        this.e = dkkrVar;
        this.f = z;
        this.g = iqaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        final fdce fdceVar = new fdce();
        fdap fdapVar = new fdap() { // from class: dkjr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fdceVar.a = false;
                return fctx.a;
            }
        };
        final hox hoxVar = this.a;
        final fdap fdapVar2 = this.b;
        final fdae fdaeVar = this.c;
        fdae fdaeVar2 = new fdae() { // from class: dkjs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                hox hoxVar2 = hoxVar;
                Float fValueOf = Float.valueOf(0.0f);
                hoxVar2.b(fValueOf);
                fdapVar2.invoke(fValueOf);
                fdce fdceVar2 = fdceVar;
                if (fdceVar2.a) {
                    fdaeVar.invoke();
                    fdceVar2.a = false;
                }
                return fctx.a;
            }
        };
        fdae fdaeVar3 = new fdae() { // from class: dkjt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fdceVar.a = false;
                return fctx.a;
            }
        };
        final dkkr dkkrVar = this.e;
        final kji kjiVar = this.d;
        final boolean z = this.f;
        final iqa iqaVar = this.g;
        Object objB = dvn.b(isnVar, new dua(fdapVar, new fdat() { // from class: dkju
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
            @Override // defpackage.fdat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a(Object obj, Object obj2) {
                dkgv dkgvVar;
                ise iseVar = (ise) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                iseVar.getClass();
                if (kjiVar == kji.b) {
                    fFloatValue = -fFloatValue;
                }
                boolean z2 = z;
                dkkr dkkrVar2 = dkkrVar;
                hox hoxVar2 = hoxVar;
                float fFloatValue2 = ((Number) hoxVar2.a()).floatValue() + fFloatValue;
                if (fFloatValue2 > 0.0f || !dkke.o(dkkrVar2)) {
                    dkgvVar = dkkrVar2.y.b;
                    if (((dkgvVar == dkgv.a || fFloatValue2 > 0.0f) && (dkgvVar != dkgv.c || fFloatValue2 < 0.0f)) || (dkke.o(dkkrVar2) && (!dkkrVar2.v.c || !z2))) {
                        fdce fdceVar2 = fdceVar;
                        if (Math.abs(fFloatValue2) <= 250.0f) {
                            fFloatValue2 = ((Number) hoxVar2.a()).floatValue() + (fFloatValue / 3.0f);
                            if (!fdceVar2.a) {
                                iqaVar.a(0);
                            }
                            fdceVar2.a = true;
                        } else if (ita.b(iseVar.i, 1)) {
                            fdceVar2.a = false;
                        }
                        fdap fdapVar3 = fdapVar2;
                        Float fValueOf = Float.valueOf(fFloatValue2);
                        hoxVar2.b(fValueOf);
                        fdapVar3.invoke(fValueOf);
                        return fctx.a;
                    }
                } else if (dkkrVar2.v.c && z2) {
                    z2 = true;
                    dkgvVar = dkkrVar2.y.b;
                    if (dkgvVar == dkgv.a) {
                    }
                    fdce fdceVar22 = fdceVar;
                    if (Math.abs(fFloatValue2) <= 250.0f) {
                    }
                    fdap fdapVar32 = fdapVar2;
                    Float fValueOf2 = Float.valueOf(fFloatValue2);
                    hoxVar2.b(fValueOf2);
                    fdapVar32.invoke(fValueOf2);
                    return fctx.a;
                }
                return fctx.a;
            }
        }, fdaeVar2, fdaeVar3, null), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objB != fcylVar) {
            objB = fctx.a;
        }
        return objB == fcylVar ? objB : fctx.a;
    }
}
