package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpxx implements dpxy {
    private static final dnce a = new dnce(0);
    private final dnfb b;
    private final dnga c;
    private dnfa d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpxx(dnfb dnfbVar, dnga dngaVar) {
        dnfbVar.getClass();
        dngaVar.getClass();
        this.b = dnfbVar;
        this.c = dngaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        if (r12 != r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dpxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, int i, fcxy fcxyVar) throws Throwable {
        dpxw dpxwVar;
        int i2;
        dnfa dnfaVar;
        if (fcxyVar instanceof dpxw) {
            dpxwVar = (dpxw) fcxyVar;
            int i3 = dpxwVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dpxwVar.d = i3 - Integer.MIN_VALUE;
            } else {
                dpxwVar = new dpxw(this, fcxyVar);
            }
        }
        dpxw dpxwVar2 = dpxwVar;
        Object objA = dpxwVar2.b;
        fcyl fcylVar = fcyl.a;
        int i4 = dpxwVar2.d;
        if (i4 == 0) {
            fctl.b(objA);
            dnfa dnfaVar2 = this.d;
            if (dnfaVar2 == null) {
                fdbq.c("frecencyProcessor");
                dnfaVar2 = null;
            }
            dnga dngaVar = this.c;
            dpxwVar2.e = dnfaVar2;
            dpxwVar2.a = i;
            dpxwVar2.d = 1;
            Object objG = dngaVar.g(str, dpxwVar2);
            if (objG != fcylVar) {
                dnfa dnfaVar3 = dnfaVar2;
                objA = objG;
                i2 = i;
                dnfaVar = dnfaVar3;
            }
            return fcylVar;
        }
        if (i4 == 1) {
            int i5 = dpxwVar2.a;
            dnfa dnfaVar4 = dpxwVar2.e;
            fctl.b(objA);
            dnfaVar = dnfaVar4;
            i2 = i5;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fdey.g(fdey.j((fdev) objA, new fdap() { // from class: dpxv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        dnes dnesVar = (dnes) obj;
                        dnesVar.getClass();
                        return (String) dnesVar.a;
                    }
                }));
            }
            i2 = dpxwVar2.a;
            dnfaVar = dpxwVar2.e;
            fctl.b(objA);
            int i6 = i2;
            dnfa dnfaVar5 = dnfaVar;
            dnce dnceVar = a;
            dpxwVar2.e = null;
            dpxwVar2.d = 3;
            objA = dnfa.f(dnfaVar5, (Iterable) objA, null, dnceVar, i6, dpxwVar2, 2);
        }
        dpxwVar2.e = dnfaVar;
        dpxwVar2.a = i2;
        dpxwVar2.d = 2;
        objA = fdqb.a((fdpl) objA, new ArrayList(), dpxwVar2);
        if (objA != fcylVar) {
            int i62 = i2;
            dnfa dnfaVar52 = dnfaVar;
            dnce dnceVar2 = a;
            dpxwVar2.e = null;
            dpxwVar2.d = 3;
            objA = dnfa.f(dnfaVar52, (Iterable) objA, null, dnceVar2, i62, dpxwVar2, 2);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxy
    public final void b() {
        if (this.d == null) {
            this.d = this.b.a(new dnfv(31), new fdap() { // from class: dpxu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    String str = ((dnfw) obj).a;
                    str.getClass();
                    return str;
                }
            });
        }
    }
}
