package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class codh implements cnpf {
    static final cczi a;
    static final cczi b;
    static final cczi c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dzzf dzzfVar = cdag.a;
        cdaf cdafVar = new cdaf(cdag.a, "bugle_phenotype__");
        a = cdag.c(cdafVar.a, cdafVar.b.concat("message_count_mismatch_detection_threshold"), 0.05d);
        b = new cdaf(cdag.a, "bugle_phenotype__").a("bugle_db_is_not_empty_threshold", 5);
        c = new cdaf(cdag.a, "bugle_phenotype__").a("telephony_db_considered_empty_threshold", 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public codh(fcsu fcsuVar) {
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    @Override // defpackage.cnpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional a() {
        boolean z;
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("detectWipeout");
        brdrVarD.s();
        int iH = brdrVarD.b().h();
        int iAm = ((cmrp) this.d.b()).am();
        if (iH >= ((Integer) b.e()).intValue() && iAm < ((Integer) c.e()).intValue() && iH > iAm) {
            return Optional.of(true);
        }
        if (iAm > 0) {
            z = ((double) iAm) < ((double) iH) * ((Double) a.e()).doubleValue();
        }
        return Optional.of(Boolean.valueOf(z));
    }
}
