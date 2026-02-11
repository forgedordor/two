package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agqj {
    public final ejly b;
    public final eosc c;
    public final agqa d;
    private final fcsu f;
    private static final eksp e = eksp.c("BugleSmartsP13n");
    public static final cczi a = cdag.l(cdag.b, "p13n_model_file_spec", "");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agqj(ejly ejlyVar, eosc eoscVar, agqa agqaVar, fcsu fcsuVar) {
        this.b = ejlyVar;
        this.c = eoscVar;
        this.d = agqaVar;
        this.f = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, Exception exc) {
        int i;
        char c;
        ((eksl) ((eksl) ((eksl) e.j()).g(exc)).h("com/google/android/apps/messaging/p13n/PredicatesAggregatorFactory", "logError", 'o', "PredicatesAggregatorFactory.java")).q(str);
        try {
            i = 3;
            switch (str.hashCode()) {
                case -1642953530:
                    if (!str.equals("SENTENCE_PIECE_CONFIG_NOT_FOUND")) {
                        c = 65535;
                        break;
                    } else {
                        c = 3;
                        break;
                    }
                case 433141802:
                    if (str.equals("UNKNOWN")) {
                        c = 0;
                        break;
                    }
                    break;
                case 615976424:
                    if (str.equals("SENTENCE_PIECE_CONFIG_IS_EMPTY")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1875210144:
                    if (str.equals("UNKNOWN_PREDICATES_AGGREGATOR_ERROR")) {
                        c = 1;
                        break;
                    }
                    break;
            }
        } catch (IllegalArgumentException unused) {
        }
        if (c == 0) {
            i = 1;
        } else if (c == 1) {
            i = 2;
        } else if (c != 2) {
            if (c != 3) {
                throw new IllegalArgumentException();
            }
            i = 4;
        }
        aill aillVar = (aill) this.f.b();
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.BUGLE_SMARTS_SILENT_EXCEPTIONS_EVENT;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        enhn enhnVar = (enhn) enhq.a.createBuilder();
        enhnVar.copyOnWrite();
        enhq enhqVar = (enhq) enhnVar.instance;
        enhqVar.c = 1;
        enhqVar.b = 1 | enhqVar.b;
        enhnVar.copyOnWrite();
        enhq enhqVar2 = (enhq) enhnVar.instance;
        enhqVar2.d = i - 1;
        enhqVar2.b |= 2;
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        enhq enhqVar3 = (enhq) enhnVar.build();
        enhqVar3.getClass();
        ellhVar2.bj = enhqVar3;
        ellhVar2.f |= 65536;
        aillVar.j(ellgVar);
    }
}
