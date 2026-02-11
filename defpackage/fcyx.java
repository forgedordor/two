package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fcyx extends fcyt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcyx(fcxy fcxyVar) {
        super(fcxyVar);
        if (fcxyVar != null && fcxyVar.u() != fcyi.a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcxy
    public final fcyh u() {
        return fcyi.a;
    }
}
