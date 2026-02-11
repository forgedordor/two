package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzvc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(aumq aumqVar) {
        if (!cpyl.a() || !((Boolean) ((cczi) cpyl.z.get()).e()).booleanValue()) {
            return false;
        }
        auml aumlVarB = auml.b(aumqVar.l);
        if (aumlVarB == null) {
            aumlVarB = auml.UNSPECIFIED_STATUS;
        }
        return aumlVarB != auml.ENABLED;
    }
}
