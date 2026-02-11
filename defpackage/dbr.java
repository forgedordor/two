package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dbr {
    public final Object a;
    public final hox b = new hpl(null, hsi.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbr(Object obj) {
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dbm a() {
        return (dbm) this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dbm b() {
        dbm dbmVarA = a();
        if (dbmVarA != null) {
            return dbmVarA;
        }
        throw new IllegalArgumentException("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not bee initialized.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        dbl dblVarD;
        dbm dbmVarA = a();
        if (dbmVarA == null || (dblVarD = dbmVarA.d()) == null) {
            return false;
        }
        return dblVarD.j();
    }
}
