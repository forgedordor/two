package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
@fcsv
/* loaded from: classes.dex */
public final class pfe extends pjp {
    private pdi a;
    private final List c;
    private final pfc d;
    private final String e;
    private final String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pfe(pdi pdiVar, pfc pfcVar) {
        super(24);
        this.c = pdiVar.e;
        this.a = pdiVar;
        this.d = pfcVar;
        this.e = "08b926448d86528e697981ddd30459f7";
        this.f = "149fd8ad55885d3fe3549a37a0163243";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(pjo pjoVar) {
        pjoVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        pjoVar.g(pey.a(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.pjp
    public final void a(pjo pjoVar) throws IOException {
        Cursor cursorB = pjoVar.b("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorB.moveToFirst()) {
                if (cursorB.getInt(0) == 0) {
                    z = true;
                }
            }
            fczl.a(cursorB, null);
            pfc pfcVar = this.d;
            pfcVar.b(pjoVar);
            if (!z) {
                pfd pfdVarA = pfcVar.a(pjoVar);
                if (!pfdVarA.a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: ".concat(String.valueOf(pfdVarA.b)));
                }
            }
            g(pjoVar);
            for (pev pevVar : this.c) {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjp
    public final void b(pjo pjoVar, int i, int i2) throws Exception {
        d(pjoVar, i, i2);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // defpackage.pjp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(pjo pjoVar) throws Exception {
        boolean z;
        Cursor cursorB = pjoVar.b("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            if (cursorB.moveToFirst()) {
                z = cursorB.getInt(0) != 0;
            }
            fczl.a(cursorB, null);
            if (z) {
                Cursor cursorA = pjoVar.a(new pjn("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorA.moveToFirst() ? cursorA.getString(0) : null;
                    fczl.a(cursorA, null);
                    String str = this.e;
                    if (!fdbq.f(str, string) && !fdbq.f(this.f, string)) {
                        throw new IllegalStateException(a.n(string, str, "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", ", found: "));
                    }
                } finally {
                }
            } else {
                pfd pfdVarA = this.d.a(pjoVar);
                if (!pfdVarA.a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: ".concat(String.valueOf(pfdVarA.b)));
                }
                g(pjoVar);
            }
            WorkDatabase_Impl workDatabase_Impl = ((qdz) this.d).a;
            workDatabase_Impl.a = pjoVar;
            pjoVar.g("PRAGMA foreign_keys = ON");
            workDatabase_Impl.u(new pgz(pjoVar));
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((pev) it.next()).a(pjoVar);
            }
            this.a = null;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjp
    public final void d(pjo pjoVar, int i, int i2) throws Exception {
        List listA;
        pdi pdiVar = this.a;
        if (pdiVar != null && (listA = pia.a(pdiVar.d, i, i2)) != null) {
            int i3 = phx.a;
            pho.a(new pgz(pjoVar));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                ((phj) it.next()).b(new pgz(pjoVar));
            }
            pfd pfdVarA = this.d.a(pjoVar);
            if (!pfdVarA.a) {
                throw new IllegalStateException("Migration didn't properly handle: ".concat(String.valueOf(pfdVarA.b)));
            }
            g(pjoVar);
            return;
        }
        pdi pdiVar2 = this.a;
        if (pdiVar2 == null || pia.b(pdiVar2, i, i2)) {
            throw new IllegalStateException(a.z(i2, i, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
        }
        pjoVar.g("DROP TABLE IF EXISTS `Dependency`");
        pjoVar.g("DROP TABLE IF EXISTS `WorkSpec`");
        pjoVar.g("DROP TABLE IF EXISTS `WorkTag`");
        pjoVar.g("DROP TABLE IF EXISTS `SystemIdInfo`");
        pjoVar.g("DROP TABLE IF EXISTS `WorkName`");
        pjoVar.g("DROP TABLE IF EXISTS `WorkProgress`");
        pjoVar.g("DROP TABLE IF EXISTS `Preference`");
        for (pev pevVar : this.c) {
        }
        this.d.b(pjoVar);
    }

    @Override // defpackage.pjp
    public final void e() {
    }
}
