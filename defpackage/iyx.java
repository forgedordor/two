package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iyx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float a(iyk iykVar, boolean z, iyw[] iywVarArr, float f) {
        float f2 = Float.NaN;
        for (iyw iywVar : iywVarArr) {
            float fQ = iykVar.q(iywVar);
            if (Float.isNaN(f2)) {
                f2 = fQ;
            } else if (z == (fQ > f2)) {
            }
        }
        return Float.isNaN(f2) ? f : f2;
    }
}
