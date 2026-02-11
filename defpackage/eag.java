package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eag {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(etv etvVar) {
        return etvVar.x().e == dwm.b ? Float.intBitsToFloat((int) (etvVar.o() >> 32)) : Float.intBitsToFloat((int) (etvVar.o() & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(etv etvVar, float f) {
        etvVar.x();
        return (etvVar.w() ? -f : a(etvVar)) <= 0.0f;
    }
}
