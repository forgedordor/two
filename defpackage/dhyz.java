package defpackage;

import android.os.ParcelFileDescriptor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhyz implements dhyu {
    private final dhzc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhyz(fcsu fcsuVar) {
        Object objB = fcsuVar.b();
        objB.getClass();
        this.a = (dhzc) objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final dhyt d(dhza dhzaVar) {
        Integer num = dhzaVar.a;
        int i = 1;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                i = 2;
            } else if (iIntValue == 2) {
                i = 3;
            }
        }
        return new dhyt(new dhyv(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Object e(defn defnVar, fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        defnVar.s(new dhyy(fdiuVar));
        return fdiuVar.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhyu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, ParcelFileDescriptor parcelFileDescriptor, fcxy fcxyVar) throws Throwable {
        dhyw dhywVar;
        if (fcxyVar instanceof dhyw) {
            dhywVar = (dhyw) fcxyVar;
            int i2 = dhywVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dhywVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dhywVar = new dhyw(this, fcxyVar);
            }
        }
        Object objE = dhywVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dhywVar.c;
        if (i3 == 0) {
            fctl.b(objE);
            defn defnVarA = this.a.a(i, parcelFileDescriptor);
            dhywVar.c = 1;
            objE = e(defnVarA, dhywVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        return d((dhza) objE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhyu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, ParcelFileDescriptor parcelFileDescriptor, int i2, fcxy fcxyVar) throws Throwable {
        dhyx dhyxVar;
        if (fcxyVar instanceof dhyx) {
            dhyxVar = (dhyx) fcxyVar;
            int i3 = dhyxVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dhyxVar.c = i3 - Integer.MIN_VALUE;
            } else {
                dhyxVar = new dhyx(this, fcxyVar);
            }
        }
        Object objE = dhyxVar.a;
        fcyl fcylVar = fcyl.a;
        int i4 = dhyxVar.c;
        if (i4 == 0) {
            fctl.b(objE);
            defn defnVarB = this.a.b(i, parcelFileDescriptor, i2);
            dhyxVar.c = 1;
            objE = e(defnVarB, dhyxVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        return d((dhza) objE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhyu
    public final Object c(int[] iArr, fcxy fcxyVar) {
        Object objE = e(this.a.c(iArr), fcxyVar);
        return objE == fcyl.a ? objE : fctx.a;
    }
}
