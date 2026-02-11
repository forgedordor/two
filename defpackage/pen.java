package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pen extends pjp {
    final /* synthetic */ pep a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pen(pep pepVar, int i) {
        super(i);
        this.a = pepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.pjp
    public final void a(pjo pjoVar) throws Exception {
        pgz pgzVar = new pgz(pjoVar);
        phi phiVarA = pgzVar.a("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (phiVarA.j()) {
                if (phiVarA.b(0) == 0) {
                    z = true;
                }
            }
            pep pepVar = this.a;
            fdaa.a(phiVarA, null);
            pfa pfaVar = pepVar.b;
            pfaVar.b(pgzVar);
            if (!z) {
                pez pezVarA = pfaVar.a(pgzVar);
                if (!pezVarA.a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: ".concat(String.valueOf(pezVarA.b)));
                }
            }
            pepVar.b(pgzVar);
            pfaVar.f();
            for (pev pevVar : pepVar.c) {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjp
    public final void b(pjo pjoVar, int i, int i2) {
        d(pjoVar, i, i2);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // defpackage.pjp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(pjo pjoVar) throws Exception {
        boolean z;
        Object objA;
        pfa pfaVar;
        pez pezVarA;
        pgz pgzVar = new pgz(pjoVar);
        phi phiVarA = pgzVar.a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            if (phiVarA.j()) {
                z = phiVarA.b(0) != 0;
            }
            pep pepVar = this.a;
            fdaa.a(phiVarA, null);
            if (z) {
                phiVarA = pgzVar.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strD = phiVarA.j() ? phiVarA.d(0) : null;
                    fdaa.a(phiVarA, null);
                    pfa pfaVar2 = pepVar.b;
                    String str = pfaVar2.b;
                    if (!fdbq.f(str, strD) && !fdbq.f(pfaVar2.c, strD)) {
                        throw new IllegalStateException(a.n(strD, str, "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", ", found: "));
                    }
                } finally {
                }
            } else {
                pjk.a(pgzVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    pfaVar = pepVar.b;
                    pezVarA = pfaVar.a(pgzVar);
                } catch (Throwable th) {
                    objA = fctl.a(th);
                }
                if (!pezVarA.a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + pezVarA.b);
                }
                pfaVar.g();
                pepVar.b(pgzVar);
                objA = fctx.a;
                if (fctk.d(objA)) {
                    pjk.a(pgzVar, "END TRANSACTION");
                }
                Throwable thC = fctk.c(objA);
                if (thC != null) {
                    pjk.a(pgzVar, "ROLLBACK TRANSACTION");
                    throw thC;
                }
            }
            pepVar.b.d(pgzVar);
            Iterator it = pepVar.c.iterator();
            while (it.hasNext()) {
                ((pev) it.next()).a(pgzVar.a);
            }
            this.a.d = pjoVar;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjp
    public final void d(pjo pjoVar, int i, int i2) {
        pgz pgzVar = new pgz(pjoVar);
        pep pepVar = this.a;
        pdi pdiVar = pepVar.a;
        List listA = pia.a(pdiVar.d, i, i2);
        if (listA == null) {
            if (pia.b(pdiVar, i, i2)) {
                throw new IllegalStateException(a.z(i2, i, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions."));
            }
            pfa pfaVar = pepVar.b;
            pfaVar.c(pgzVar);
            for (pev pevVar : pepVar.c) {
            }
            pfaVar.b(pgzVar);
            return;
        }
        pfa pfaVar2 = pepVar.b;
        pfaVar2.e(pgzVar);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((phj) it.next()).b(pgzVar);
        }
        pez pezVarA = pfaVar2.a(pgzVar);
        if (!pezVarA.a) {
            throw new IllegalStateException("Migration didn't properly handle: ".concat(String.valueOf(pezVarA.b)));
        }
        pfaVar2.g();
        pepVar.b(pgzVar);
    }
}
