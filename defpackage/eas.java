package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eas {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return f2 > 0.0f ? fddu.d(f, f2) : fddu.c(f, f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(final dwy dwyVar, float f, final float f2, deb debVar, ddz ddzVar, final fdap fdapVar, fcxy fcxyVar) {
        ear earVar;
        fdcf fdcfVar;
        deb debVar2;
        float f3;
        if (fcxyVar instanceof ear) {
            earVar = (ear) fcxyVar;
            int i = earVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                earVar.d = i - Integer.MIN_VALUE;
            } else {
                earVar = new ear(fcxyVar);
            }
        }
        ear earVar2 = earVar;
        Object obj = earVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = earVar2.d;
        if (i2 == 0) {
            fctl.b(obj);
            final fdcf fdcfVar2 = new fdcf();
            float fFloatValue = ((Number) debVar.b()).floatValue();
            Float f4 = new Float(f);
            boolean z = ((Number) debVar.b()).floatValue() != 0.0f;
            fdap fdapVar2 = new fdap() { // from class: eap
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    return eas.c(f2, fdcfVar2, dwyVar, fdapVar, (ddy) obj2);
                }
            };
            earVar2.e = debVar;
            earVar2.f = fdcfVar2;
            earVar2.a = f;
            earVar2.b = fFloatValue;
            earVar2.d = 1;
            if (dgv.d(debVar, f4, ddzVar, z, fdapVar2, earVar2) == fcylVar) {
                return fcylVar;
            }
            fdcfVar = fdcfVar2;
            debVar2 = debVar;
            f3 = fFloatValue;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = earVar2.b;
            f = earVar2.a;
            fdcfVar = earVar2.f;
            debVar2 = earVar2.e;
            fctl.b(obj);
        }
        return new dzy(new Float(f - fdcfVar.a), dec.c(debVar2, 0.0f, a(((Number) debVar2.b()).floatValue(), f3), 29));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fctx c(float f, fdcf fdcfVar, dwy dwyVar, fdap fdapVar, ddy ddyVar) {
        float fA;
        float fA2 = a(((Number) ddyVar.a()).floatValue(), f);
        float f2 = fA2 - fdcfVar.a;
        try {
            fA = dwyVar.a(f2);
        } catch (CancellationException unused) {
            ddyVar.c();
            fA = 0.0f;
        }
        fdapVar.invoke(Float.valueOf(fA));
        if (Math.abs(f2 - fA) > 0.5f || fA2 != ((Number) ddyVar.a()).floatValue()) {
            ddyVar.c();
        }
        fdcfVar.a += fA;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(ddy ddyVar, dwy dwyVar, fdap fdapVar, float f) {
        float fA;
        try {
            fA = dwyVar.a(f);
        } catch (CancellationException unused) {
            ddyVar.c();
            fA = 0.0f;
        }
        fdapVar.invoke(Float.valueOf(fA));
        if (Math.abs(f - fA) > 0.5f) {
            ddyVar.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(final dwy dwyVar, final float f, deb debVar, dep depVar, final fdap fdapVar, fcxy fcxyVar) {
        eaq eaqVar;
        fdcf fdcfVar;
        if (fcxyVar instanceof eaq) {
            eaqVar = (eaq) fcxyVar;
            int i = eaqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eaqVar.c = i - Integer.MIN_VALUE;
            } else {
                eaqVar = new eaq(fcxyVar);
            }
        }
        Object obj = eaqVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = eaqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            final fdcf fdcfVar2 = new fdcf();
            boolean z = ((Number) debVar.b()).floatValue() != 0.0f;
            fdap fdapVar2 = new fdap() { // from class: eao
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ddy ddyVar = (ddy) obj2;
                    float fAbs = Math.abs(((Number) ddyVar.a()).floatValue());
                    float f2 = f;
                    float fAbs2 = Math.abs(f2);
                    dwy dwyVar2 = dwyVar;
                    fdcf fdcfVar3 = fdcfVar2;
                    fdap fdapVar3 = fdapVar;
                    if (fAbs >= fAbs2) {
                        float fA = eas.a(((Number) ddyVar.a()).floatValue(), f2);
                        eas.d(ddyVar, dwyVar2, fdapVar3, fA - fdcfVar3.a);
                        ddyVar.c();
                        fdcfVar3.a = fA;
                    } else {
                        eas.d(ddyVar, dwyVar2, fdapVar3, ((Number) ddyVar.a()).floatValue() - fdcfVar3.a);
                        fdcfVar3.a = ((Number) ddyVar.a()).floatValue();
                    }
                    return fctx.a;
                }
            };
            eaqVar.d = debVar;
            eaqVar.e = fdcfVar2;
            eaqVar.a = f;
            eaqVar.c = 1;
            if (dgv.g(debVar, depVar, z, fdapVar2, eaqVar) == fcylVar) {
                return fcylVar;
            }
            fdcfVar = fdcfVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f = eaqVar.a;
            fdcfVar = eaqVar.e;
            debVar = eaqVar.d;
            fctl.b(obj);
        }
        return new dzy(new Float(f - fdcfVar.a), debVar);
    }
}
