package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hik {
    public static final dia a;
    public static final dia b;
    public static final dia c;
    private static final des d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        den denVar = new den(0.4f, 0.0f, 0.6f, 1.0f);
        d = denVar;
        a = new dia(120, dev.a, 2);
        b = new dia(150, denVar, 2);
        c = new dia(120, denVar, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ddp ddpVar, float f, ebj ebjVar, ebj ebjVar2, fcxy fcxyVar) {
        dia diaVar = null;
        if (ebjVar2 != null) {
            if ((ebjVar2 instanceof ebm) || (ebjVar2 instanceof eba) || (ebjVar2 instanceof ebh) || (ebjVar2 instanceof ebc)) {
                diaVar = a;
            }
        } else if (ebjVar != null) {
            if (!(ebjVar instanceof ebm) && !(ebjVar instanceof eba)) {
                if (ebjVar instanceof ebh) {
                    diaVar = c;
                } else if (ebjVar instanceof ebc) {
                    diaVar = b;
                }
            }
        }
        dia diaVar2 = diaVar;
        if (diaVar2 != null) {
            Object objK = ddp.k(ddpVar, new kir(f), diaVar2, null, fcxyVar, 12);
            if (objK == fcyl.a) {
                return objK;
            }
        } else {
            Object objE = ddpVar.e(new kir(f), fcxyVar);
            if (objE == fcyl.a) {
                return objE;
            }
        }
        return fctx.a;
    }
}
