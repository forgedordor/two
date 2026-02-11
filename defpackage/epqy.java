package defpackage;

import android.database.sqlite.SQLiteException;
import android.os.Trace;
import com.google.communication.synapse.security.scytale.SqlTransactionInterface;
import io.grpc.Status;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epqy extends SqlTransactionInterface {
    private static final eksp a = eksp.c("SqlTransaction");
    private boolean b = false;
    private final bwlu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public epqy(bwlu bwluVar) {
        this.c = bwluVar;
        ((eksl) a.n().h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "<init>", 46, "SqlTransaction.java")).q("executing sql: BEGIN TRANSACTION;");
        ((dqsy) bwluVar.a.b()).h().beginTransaction();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073 A[Catch: all -> 0x0076, Exception -> 0x0078, TRY_LEAVE, TryCatch #3 {Exception -> 0x0078, blocks: (B:3:0x000b, B:5:0x0022, B:8:0x0039, B:15:0x006d, B:16:0x0072, B:14:0x0066, B:17:0x0073), top: B:32:0x000b, outer: #2 }] */
    @Override // com.google.communication.synapse.security.scytale.SqlTransactionInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Status commit() {
        Status statusA;
        Trace.beginSection("SqlTransaction.commit");
        try {
            try {
                ((eksl) a.n().h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "commit", 54, "SqlTransaction.java")).q("executing sql: COMMIT;");
                if (!this.b) {
                    bwlu bwluVar = this.c;
                    try {
                        if (bwluVar.b()) {
                            try {
                                ((dqsy) bwluVar.a.b()).h().setTransactionSuccessful();
                                this.c.a();
                                this.b = true;
                                statusA = Status.b;
                            } catch (SQLiteException e) {
                                ((eksl) ((eksl) ((eksl) a.j()).g(e)).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "commit", 59, "SqlTransaction.java")).q("Error with setTransactionSuccessful.");
                                Status statusA2 = epqv.a(e);
                                this.c.a();
                                statusA = statusA2;
                            }
                        } else {
                            statusA = Status.d;
                        }
                    } catch (Throwable th) {
                        this.c.a();
                        throw th;
                    }
                }
            } catch (Exception e2) {
                ((eksl) ((eksl) ((eksl) a.j()).g(e2)).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "commit", 69, "SqlTransaction.java")).q("Error committing transaction.");
                statusA = epqv.a(e2);
            }
            return statusA;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void finalize() {
        if (this.b) {
            return;
        }
        eksp ekspVar = a;
        ((eksl) ((eksl) ekspVar.i()).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "finalize", 99, "SqlTransaction.java")).q("Transaction was not rolled back or committed before dereferencing this object. Rolling it back now");
        Trace.beginSection("SqlTransaction.rollback");
        try {
            ((eksl) ((eksl) ekspVar.h()).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "rollback", 81, "SqlTransaction.java")).q("executing sql: ROLLBACK;");
            if (!this.b) {
                bwlu bwluVar = this.c;
                if (bwluVar.b()) {
                    bwluVar.a();
                    this.b = true;
                    List list = Status.a;
                    return;
                }
            }
            List list2 = Status.a;
        } catch (Exception e) {
            ((eksl) ((eksl) ((eksl) a.j()).g(e)).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "rollback", 89, "SqlTransaction.java")).q("Error rolling back transaction.");
            epqv.a(e);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x005a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x000b */
    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: io.grpc.Status */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: io.grpc.Status */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035 A[Catch: all -> 0x0038, Exception -> 0x003a, TRY_LEAVE, TryCatch #0 {Exception -> 0x003a, blocks: (B:3:0x000b, B:5:0x0024, B:7:0x002c, B:8:0x0035), top: B:19:0x000b, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.google.communication.synapse.security.scytale.SqlTransactionInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Status rollback() {
        Status statusA = "rollback";
        Trace.beginSection("SqlTransaction.rollback");
        try {
            try {
                ((eksl) ((eksl) a.h()).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", "rollback", 81, "SqlTransaction.java")).q("executing sql: ROLLBACK;");
                if (!this.b) {
                    bwlu bwluVar = this.c;
                    if (bwluVar.b()) {
                        bwluVar.a();
                        this.b = true;
                        statusA = Status.b;
                    } else {
                        statusA = Status.d;
                    }
                }
            } catch (Exception e) {
                ((eksl) ((eksl) ((eksl) a.j()).g(e)).h("com/google/communication/synapse/security/scytale/store/SqlTransaction", statusA, 89, "SqlTransaction.java")).q("Error rolling back transaction.");
                statusA = epqv.a(e);
            }
            return statusA;
        } finally {
            Trace.endSection();
        }
    }
}
