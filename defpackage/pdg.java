package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class pdg {
    protected abstract pfa a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(pgz pgzVar) {
        pjk.a(pgzVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        pjk.a(pgzVar, pey.a(a().b));
    }
}
