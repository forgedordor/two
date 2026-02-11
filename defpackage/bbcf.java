package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbcf implements ccyz {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbcf(fcsu fcsuVar) {
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(String str) {
        return TextUtils.isEmpty(str) || str.trim().length() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(String str, int i) {
        if (c(str)) {
            throw new IllegalArgumentException(a.n(str, i != 1 ? i != 2 ? "DISPLAY" : "NORMALIZED" : "SEND", "Participant's ", " destination is not valid: "));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccyz
    public final void a() {
        fcsu fcsuVar = ((axjq) this.a.b()).b;
        final boolean zA = axjs.a();
        ((dqsn) fcsuVar.b()).d("ParticipantsColumnSetter#updatePhenotypeColumn", new Runnable() { // from class: axji
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z = zA;
                if (z) {
                    axjq.c();
                }
                bsbs bsbsVarF = ParticipantsTable.f();
                bsbsVarF.ap("updatePhenotypeColumn");
                bsbsVarF.x(z);
                bsbsVarF.b().e();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccyz
    public final boolean gd() {
        return true;
    }
}
