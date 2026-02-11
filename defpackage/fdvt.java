package defpackage;

import androidx.car.app.model.Alert;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdvt implements fdww {
    public final fcyh a;
    public final int b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdvt(fcyh fcyhVar, int i, int i2) {
        this.a = fcyhVar;
        this.b = i;
        this.c = i2;
        boolean z = fdkb.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object h(fdvt fdvtVar, fdpm fdpmVar, fcxy fcxyVar) {
        Object objA = fdjy.a(new fdvr(fdpmVar, fdvtVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpl
    public Object a(fdpm fdpmVar, fcxy fcxyVar) {
        return h(this, fdpmVar, fcxyVar);
    }

    protected abstract Object b(fdos fdosVar, fcxy fcxyVar);

    protected abstract fdvt c(fcyh fcyhVar, int i, int i2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected String d() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdou e(fdjx fdjxVar) {
        fdjz fdjzVar = fdjz.c;
        fdvs fdvsVar = new fdvs(this, null);
        int i = this.b;
        if (i == -3) {
            i = -2;
        }
        int i2 = this.c;
        return fdor.c(fdjxVar, this.a, i, i2, fdjzVar, fdvsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpl f() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[PHI: r5
      0x0019: PHI (r5v4 int) = (r5v2 int), (r5v2 int), (r5v5 int) binds: [B:7:0x0011, B:11:0x0017, B:14:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fdww
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fdpl hM(fcyh fcyhVar, int i, int i2) {
        boolean z = fdkb.a;
        fcyh fcyhVar2 = this.a;
        fcyh fcyhVarPlus = fcyhVar.plus(fcyhVar2);
        if (i2 == 1) {
            int i3 = this.b;
            if (i3 != -3) {
                if (i != -3) {
                    if (i3 != -2) {
                        i = (i != -2 && (i3 = i3 + i) < 0) ? Alert.DURATION_SHOW_INDEFINITELY : i3;
                    }
                }
            }
            i2 = this.c;
        }
        return (fdbq.f(fcyhVarPlus, fcyhVar2) && i == this.b && i2 == this.c) ? this : c(fcyhVarPlus, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        fcyh fcyhVar = this.a;
        if (fcyhVar != fcyi.a) {
            Objects.toString(fcyhVar);
            arrayList.add("context=".concat(String.valueOf(fcyhVar)));
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add(a.g(i, "capacity="));
        }
        int i2 = this.c;
        if (i2 != 1) {
            Objects.toString(fdnp.a(i2));
            arrayList.add("onBufferOverflow=".concat(fdnp.a(i2)));
        }
        return fdkc.a(this) + "[" + fcva.aF(arrayList, ", ", null, null, null, 62) + "]";
    }
}
