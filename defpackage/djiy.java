package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djiy implements PointerInputEventHandler {
    final /* synthetic */ fdcf a;
    final /* synthetic */ fdcf b;
    final /* synthetic */ hox c;
    final /* synthetic */ hox d;
    final /* synthetic */ hox e;
    final /* synthetic */ fdap f;
    final /* synthetic */ Context g;
    final /* synthetic */ boolean h;
    final /* synthetic */ fdae i;
    final /* synthetic */ iqa j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djiy(fdcf fdcfVar, fdcf fdcfVar2, hox hoxVar, hox hoxVar2, hox hoxVar3, fdap fdapVar, Context context, boolean z, fdae fdaeVar, iqa iqaVar) {
        this.a = fdcfVar;
        this.b = fdcfVar2;
        this.c = hoxVar;
        this.d = hoxVar2;
        this.e = hoxVar3;
        this.f = fdapVar;
        this.g = context;
        this.h = z;
        this.i = fdaeVar;
        this.j = iqaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        final fdcf fdcfVar = this.a;
        final fdcf fdcfVar2 = this.b;
        final hox hoxVar = this.c;
        final hox hoxVar2 = this.d;
        fdap fdapVar = new fdap() { // from class: djiu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fdcfVar.a = 0.0f;
                fdcfVar2.a = 0.0f;
                hoxVar.b(false);
                hoxVar2.b(false);
                return fctx.a;
            }
        };
        fdae fdaeVar = new fdae() { // from class: djiv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        };
        final hox hoxVar3 = this.e;
        final fdap fdapVar2 = this.f;
        final Context context = this.g;
        fdae fdaeVar2 = new fdae() { // from class: djiw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                hoxVar.b(false);
                hoxVar2.b(false);
                hox hoxVar4 = hoxVar3;
                if (((Boolean) hoxVar4.a()).booleanValue()) {
                    fdapVar2.invoke(context);
                    hoxVar4.b(false);
                }
                return fctx.a;
            }
        };
        final boolean z = this.h;
        final fdae fdaeVar3 = this.i;
        final iqa iqaVar = this.j;
        Object objB = dvn.b(isnVar, new dtx(fdapVar, fdaeVar, fdaeVar2, new fdat() { // from class: djix
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
            @Override // defpackage.fdat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a(Object obj, Object obj2) {
                ihs ihsVar = (ihs) obj2;
                ((ise) obj).getClass();
                hox hoxVar4 = hoxVar;
                if (!((Boolean) hoxVar4.a()).booleanValue()) {
                    hox hoxVar5 = hoxVar2;
                    if (!((Boolean) hoxVar5.a()).booleanValue()) {
                        hox hoxVar6 = hoxVar3;
                        if (((Boolean) hoxVar6.a()).booleanValue()) {
                            boolean z2 = z;
                            fdcf fdcfVar3 = fdcfVar2;
                            fdcf fdcfVar4 = fdcfVar;
                            long j = ihsVar.a;
                            float fIntBitsToFloat = fdcfVar4.a + Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = fdcfVar3.a + Float.intBitsToFloat((int) (j & 4294967295L));
                            if (!z2 ? fIntBitsToFloat > 0.0f : fIntBitsToFloat < 0.0f) {
                                boolean z3 = Math.abs(fIntBitsToFloat) >= 250.0f && Math.abs(fIntBitsToFloat2) <= 100.0f;
                                fdae fdaeVar4 = fdaeVar3;
                                hoxVar4.b(Boolean.valueOf(z3));
                                hoxVar5.b(Boolean.valueOf(fIntBitsToFloat2 < 0.0f && Math.abs(fIntBitsToFloat2) >= 150.0f && Math.abs(fIntBitsToFloat) <= 100.0f && fdaeVar4 != null));
                                fdcfVar4.a = fIntBitsToFloat;
                                fdcfVar3.a = fIntBitsToFloat2;
                                if (((Boolean) hoxVar4.a()).booleanValue()) {
                                    iqa iqaVar2 = iqaVar;
                                    fdapVar2.invoke(context);
                                    iqaVar2.a(0);
                                    hoxVar6.b(false);
                                } else if (((Boolean) hoxVar5.a()).booleanValue()) {
                                    if (fdaeVar4 != null) {
                                        fdaeVar4.invoke();
                                    }
                                    hoxVar6.b(false);
                                }
                            }
                        }
                    }
                }
                return fctx.a;
            }
        }, null), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objB != fcylVar) {
            objB = fctx.a;
        }
        return objB == fcylVar ? objB : fctx.a;
    }
}
